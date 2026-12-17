package com.team.studentmanagement;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private StudentRepository studentRepository;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
    }

    @Test
    void shouldAddStudent() throws Exception {
        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "Asha Kumar",
                        "email": "asha@example.com",
                        "course": "AIML"
                    }
                    """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Asha Kumar"))
                .andExpect(jsonPath("$.email").value("asha@example.com"));
    }

    @Test
    void shouldViewAllStudents() throws Exception {
        studentRepository.save(
                new Student("Rahul", "rahul@example.com", "CSE"));

        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Rahul"));
    }

    @Test
    void shouldViewStudentById() throws Exception {
        Student student = studentRepository.save(
                new Student("Priya", "priya@example.com", "ECE"));

        mockMvc.perform(get("/api/students/" + student.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Priya"));
    }

    @Test
    void shouldReturnNotFoundForMissingStudent() throws Exception {
        mockMvc.perform(get("/api/students/99999"))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldDeleteStudent() throws Exception {
        Student student = studentRepository.save(
                new Student("Arun", "arun@example.com", "CSE"));

        mockMvc.perform(delete("/api/students/" + student.getId()))
                .andExpect(status().isNoContent());

        mockMvc.perform(get("/api/students/" + student.getId()))
                .andExpect(status().isNotFound());
    }

    @Test
    void shouldRejectStudentWithMissingDetails() throws Exception {
        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "",
                        "email": "test@example.com",
                        "course": "CSE"
                    }
                    """))
                .andExpect(status().isBadRequest());
    }

    @Test
    void shouldRejectDuplicateEmail() throws Exception {
        studentRepository.save(
                new Student("First Student", "same@example.com", "CSE"));

        mockMvc.perform(post("/api/students")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {
                        "name": "Second Student",
                        "email": "same@example.com",
                        "course": "ECE"
                    }
                    """))
                .andExpect(status().isConflict());
    }
}
