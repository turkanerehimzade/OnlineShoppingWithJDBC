package az.project.onlineshoppingprojectwithjdbc.controller;

import az.project.onlineshoppingprojectwithjdbc.dao.ProductDao;
import az.project.onlineshoppingprojectwithjdbc.model.Product;
import com.google.gson.Gson;

import static spark.Spark.*;

public class ProductController {

    public static void init(ProductDao productDao) {

        Gson gson = new Gson();

        path("/products", () -> {

            get("", "application/json", (req, res) -> {
                res.type("application/json");
                return productDao.findAll();
            }, gson::toJson);

            post("", "application/json", (req, res) -> {
                Product p = gson.fromJson(req.body(), Product.class);

                productDao.save(p);
                res.status(201);
                return "Created";
            });

            get("/:id", "application/json", (req, res) -> {
                Long id = Long.parseLong(req.params("id"));
                Product p = productDao.findById(id);

                if (p == null) {
                    res.status(404);
                    return "Not found";
                }

                return p;
            }, gson::toJson);

            put("/:id", "application/json", (req, res) -> {
                Long id = Long.parseLong(req.params("id"));
                Product p = gson.fromJson(req.body(), Product.class);
                p.setId(id);

                productDao.update(p);
                return "Updated";
            });

            delete("/:id", "application/json", (req, res) -> {
                Long id = Long.parseLong(req.params("id"));
                productDao.delete(id);
                return "Deleted";
            });
        });
    }
}


