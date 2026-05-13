package com.example.demo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doto")
public class DotoController {

      @Autowired
      private DotoService dotoservice;
      @GetMapping("/")
      String getTodo()
      {
           dotoservice.printTodos();
           return "todo";
      }

      @GetMapping("/{id}")
      String getTodoById(@PathVariable long id)
      {
           return "doto with Id"+id;
      }
    @GetMapping("")
    String getTodoByIdParam(@RequestParam("todoId") long id)
    {
        return "doto with Id"+id;
    }

    @PostMapping("/create")
    String createUser(@RequestBody String body)
    {
        return body;
    }
}
