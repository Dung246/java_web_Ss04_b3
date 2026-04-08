package com.example.java_web_ss04_b3.controller;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bai3/orders")
public class OrderController {

    @GetMapping("/{id}")
    @ResponseBody
    public String getOrderById(@PathVariable Long id) {
        return "Chi tiet don hang so " + id;
    }
}
//Trong Cách A (/bai3/orders/5), số 5 nằm trong URI Path (đường dẫn).
//Trong Cách B (/bai3/orders?id=5), số 5 nằm trong Query String (chuỗi truy vấn).
//Theo RESTful API, khi cần truy xuất một tài nguyên cụ thể theo ID, nên sử dụng URI Path vì nó rõ ràng và mang tính định danh tài nguyên.
//        Do đó, em chọn Cách A với @PathVariable vì đây là cách thiết kế chuẩn và dễ hiểu hơn.