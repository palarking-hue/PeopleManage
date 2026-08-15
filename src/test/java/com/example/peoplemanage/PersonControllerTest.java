package com.example.peoplemanage;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import java.io.File;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
public class PersonControllerTest {

    private static final String FILE_PATH = "persons.json";

    private MockMvc mockMvc;

    @Autowired
    private WebApplicationContext wac;

    @org.junit.jupiter.api.BeforeEach
    public void setupMockMvc() {
        this.mockMvc = org.springframework.test.web.servlet.setup.MockMvcBuilders.webAppContextSetup(this.wac).build();
    }

    @BeforeEach
    public void beforeEach() {
        cleanupFile();
    }

    @AfterEach
    public void afterEach() {
        cleanupFile();
    }

    private void cleanupFile() {
        File f = new File(FILE_PATH);
        if (f.exists()) {
            f.delete();
        }
    }

    @Test
    public void addAndListPerson() throws Exception {
        // Add a person
        mockMvc.perform(post("/add")
                        .contentType("application/x-www-form-urlencoded")
                        .content("name=测试&age=30"))
                .andExpect(status().isOk())
                .andExpect(content().string("success"));

        // List persons and expect JSON array containing the added person
        mockMvc.perform(get("/list"))
                .andExpect(status().isOk())
                .andExpect(content().contentType("application/json"))
                .andExpect(content().json("[{\"name\":\"测试\",\"age\":30}]"));
    }
}

