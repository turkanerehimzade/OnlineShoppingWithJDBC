package az.project.onlineshoppingprojectwithjdbc.controller;

import az.project.onlineshoppingprojectwithjdbc.dao.CategoryDao;
import az.project.onlineshoppingprojectwithjdbc.model.Category;
import com.google.gson.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

import static spark.Spark.*;

public class CategoryController {

    public static void init(CategoryDao categoryDao) {

        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>)
                        (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
                .registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>)
                        (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
                .create();

        path("/categories", () -> {

            post("", "application/json", (req, res) -> {
                Category c = gson.fromJson(req.body(), Category.class);
                categoryDao.save(c);
                res.status(201);
                return "Category created";
            });

            get("", "application/json", (req, res) -> {
                res.type("application/json");
                return categoryDao.findAll();
            }, gson::toJson);

            get("/:id", "application/json", (req, res) -> {
                Long id = Long.valueOf(req.params("id"));
                Category c = categoryDao.findById(id);
                if (c == null) {
                    res.status(404);
                    return "Category not found";
                }
                res.type("application/json");
                return c;
            }, gson::toJson);

            put("/:id", "application/json", (req, res) -> {
                Long id = Long.valueOf(req.params("id"));
                Category c = gson.fromJson(req.body(), Category.class);
                c.setId(id);
                categoryDao.update(c);
                return "Category updated";
            });

            delete("/:id", "application/json", (req, res) -> {
                Long id = Long.parseLong(req.params("id"));
                categoryDao.delete(id);
                return "Deleted";
            });
        });
    }
}
