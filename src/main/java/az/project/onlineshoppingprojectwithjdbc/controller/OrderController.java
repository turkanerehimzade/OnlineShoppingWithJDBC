package az.project.onlineshoppingprojectwithjdbc.controller;

import az.project.onlineshoppingprojectwithjdbc.adapter.LocalDateTimeAdapter;
import az.project.onlineshoppingprojectwithjdbc.dao.OrderDao;
import az.project.onlineshoppingprojectwithjdbc.request.CreateOrderRequest;
import az.project.onlineshoppingprojectwithjdbc.response.OrderDetails;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import static spark.Spark.*;

import java.time.LocalDateTime;
import java.util.Map;

public class OrderController {

    public static void init(OrderDao orderDao) {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(LocalDateTime.class, new LocalDateTimeAdapter())
                .create();


        post("/orders", "application/json", (req, res) -> {
            try {
                CreateOrderRequest body = gson.fromJson(req.body(), CreateOrderRequest.class);

                Long orderId = orderDao.placeOrder(
                        body.getUserId(),
                        body.getAddressId(),
                        body.getPaymentMethod()
                );

                res.status(201);
                res.type("application/json");
                return gson.toJson(Map.of(
                        "orderId", orderId,
                        "message", "Order created successfully"
                ));

            } catch (Exception e) {
                res.status(500);
                return gson.toJson(Map.of(
                        "error", e.getMessage()
                ));
            }
        });

        get("/orders/:id", (req, res) -> {
            Long id = Long.parseLong(req.params(":id"));

            OrderDetails order = orderDao.getOrderById(id);

            if (order == null) {
                res.status(404);
                return gson.toJson(Map.of("message", "Order not found"));
            }

            return gson.toJson(order);
        });
    }
}
