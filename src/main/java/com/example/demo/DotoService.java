package com.example.demo;

import com.example.demo.models.Doto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DotoService {

    @Autowired
    private DotoRepository dotorepository;

    public Doto createTodo(Doto doto)
    {
        return dotorepository.save(doto);
    }
}
