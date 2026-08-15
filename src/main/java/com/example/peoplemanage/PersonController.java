package com.example.peoplemanage;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class PersonController {

    private static final String FILE_PATH = "persons.json";
    private ObjectMapper objectMapper = new ObjectMapper();

    @GetMapping("/")
    public String index(Model model) {
        return "index";
    }

    @PostMapping("/add")
    @ResponseBody
    public String addPerson(@RequestParam String name, @RequestParam int age) {
        List<Person> persons = loadPersons();
        persons.add(new Person(name, age));
        savePersons(persons);
        return "success";
    }

    @GetMapping("/list")
    @ResponseBody
    public List<Person> listPersons() {
        return loadPersons();
    }

    private List<Person> loadPersons() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try {
            return objectMapper.readValue(file, new TypeReference<List<Person>>() {});
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    private void savePersons(List<Person> persons) {
        try {
            objectMapper.writeValue(new File(FILE_PATH), persons);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
