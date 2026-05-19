package com.example.demo;

import com.example.demo.models.Doto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class  DotoService {

    @Autowired
    private DotoRepository dotorepository;

    public Doto createTodo(Doto doto)
    {

        return dotorepository.save(doto);
    }

    public Doto getDotoById(Long id)
    {
        return dotorepository.findById(id).orElseThrow(() -> new RuntimeException("Todo not found"));
    }
    public List<Doto> getDotos()
    {
        return  dotorepository.findAll();
    }
    public  Doto updateDoto(Doto doto)
    {
        return dotorepository.save(doto);
    }
    public void deleteTodobyId(Long id)
    {
         dotorepository.delete(getDotoById(id));
    }
    public void deleteTodo(Doto doto)
    {
        dotorepository.delete(doto);
    }



}
