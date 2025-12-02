package az.project.onlineshoppingprojectwithjdbc;

import az.project.onlineshoppingprojectwithjdbc.controller.CategoryController;
import az.project.onlineshoppingprojectwithjdbc.controller.OrderController;
import az.project.onlineshoppingprojectwithjdbc.controller.ProductController;
import az.project.onlineshoppingprojectwithjdbc.dao.CategoryDao;
import az.project.onlineshoppingprojectwithjdbc.dao.OrderDao;
import az.project.onlineshoppingprojectwithjdbc.dao.ProductDao;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static spark.Spark.*;

public class Main {

    public static void main(String[] args) {

        port(8080);
        staticFiles.location("/public");


        // ⭐⭐⭐ CORS FIX (ƏN VACİB HİSSƏ — SƏNDƏ YOX İDİ) ⭐⭐⭐
        options("/*", (req, res) -> {
            String reqHeaders = req.headers("Access-Control-Request-Headers");
            if (reqHeaders != null) {
                res.header("Access-Control-Allow-Headers", reqHeaders);
            }

            String reqMethod = req.headers("Access-Control-Request-Method");
            if (reqMethod != null) {
                res.header("Access-Control-Allow-Methods", reqMethod);
            }

            return "OK";
        });

        before((req, res) -> {
            res.header("Access-Control-Allow-Origin", "*");
            res.header("Access-Control-Allow-Headers", "*");
            res.header("Access-Control-Allow-Methods", "GET,POST,PUT,DELETE,OPTIONS");
        });
        // ⭐⭐⭐ CORS FIX END ⭐⭐⭐



        exception(Exception.class, (ex, req, res) -> {
            ex.printStackTrace();
            res.type("application/json");
            res.status(500);
            res.body("{\"error\":\"" + ex.getMessage() + "\"}");
        });

        internalServerError((req, res) -> {
            res.type("application/json");
            return "{\"error\": \"Internal Server Error\"}";
        });

        // CHATGPT – DAOLAR
        ProductDao productDao = new ProductDao();
        CategoryDao categoryDao = new CategoryDao();
        OrderDao orderDao = new OrderDao();

        // CONTROLLERS
        ProductController.init(productDao);
        CategoryController.init(categoryDao);
        OrderController.init(orderDao);

        // Swagger YAML
        get("/swagger.yaml", (req, res) -> {
            res.type("application/yaml");
            try (InputStream in = Main.class.getResourceAsStream("/openapi.yaml")) {
                if (in == null) {
                    res.status(500);
                    return "openapi.yaml not found";
                }
                return new String(in.readAllBytes(), StandardCharsets.UTF_8);
            }
        });
    }
}
