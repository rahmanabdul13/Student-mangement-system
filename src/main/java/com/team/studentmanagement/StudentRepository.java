
package com.team.studentmanagement;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    boolean existsByEmail(String email);

    // Search students by name (case-insensitive)
    List<Student> findByNameContainingIgnoreCase(String name);
}
