package com.example.demo;


import com.example.demo.models.Doto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doto")
public class DotoController {

      @Autowired
      private DotoService dotoservice;


      @GetMapping("/{id}")
      ResponseEntity<Doto> getTodoById(@PathVariable long id)
      {
          try {
              Doto createddoto = dotoservice.getDotoById(id);

              return new ResponseEntity<>(createddoto, HttpStatus.OK);
          } catch (RuntimeException exception) {
              return new ResponseEntity<>(null, HttpStatus.NOT_FOUND);
          }
      }

    @PostMapping("/create")
    ResponseEntity<Doto> createUser(@RequestBody Doto doto) {

            Doto createddoto = dotoservice.createTodo(doto);

            return new ResponseEntity<>(dotoservice.createTodo(doto), HttpStatus.CREATED);

    }

    @GetMapping
    ResponseEntity<List<Doto>> getTodos()
    {
        return new ResponseEntity<List<Doto>>(dotoservice.getDotos(),HttpStatus.OK);
    }

    @PutMapping()
    ResponseEntity<Doto> updateDotoById(@RequestBody Doto doto)
    {
        return new ResponseEntity<>(dotoservice.updateDoto(doto),HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    void deleteDotobyId(@PathVariable long id)
    {
        dotoservice.deleteTodobyId(id);
    }



    }
