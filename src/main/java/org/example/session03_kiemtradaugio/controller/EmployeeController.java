package org.example.session03_kiemtradaugio.controller;

import org.example.session03_kiemtradaugio.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @GetMapping
    public String showEmployee(Model model){
        List<Employee> list = new ArrayList<>();
        list.add(new Employee(1, "thanh binh dang", "IT", 9000));
        list.add(new Employee(2, "dang thanh binh", "HR", 20000));
        list.add(new Employee(3, "binh badboy", "Marketing", 30000));

        model.addAttribute("list", list);
        return "employee-list";
    }
}
