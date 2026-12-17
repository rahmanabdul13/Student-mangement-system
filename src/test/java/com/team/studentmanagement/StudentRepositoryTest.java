package com.team.studentmanagement;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    void shouldSaveAndFindStudent() {
        Student student = new Student("Asha Kumar", "asha@example.com", "AIML");

        Student saved = studentRepository.save(student);

        assertThat(saved.getId()).isNotNull();
        assertThat(studentRepository.findById(saved.getId())).isPresent();
        assertThat(studentRepository.findById(saved.getId()).get().getName())
                .isEqualTo("Asha Kumar");
    }

    @Test
    void shouldFindStudentByEmail() {
        studentRepository.save(new Student("Rahul", "rahul@example.com", "CSE"));

        assertThat(studentRepository.existsByEmail("rahul@example.com")).isTrue();
    }
}
