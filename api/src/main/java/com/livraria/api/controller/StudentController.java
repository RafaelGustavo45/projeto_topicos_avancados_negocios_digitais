
package com.livraria.api.controller;

import com.livraria.api.model.Student;
import com.livraria.api.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

/**
 * Controlador REST para gerenciar operações CRUD de Alunos.
 * Mapeado para o caminho base "/api/students".
 */
@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // 1. CREATE: Cria um novo aluno (POST /api/students)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student createStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // 2. READ ALL: Retorna todos os alunos (GET /api/students)
    @GetMapping
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // 3. READ ONE: Retorna um aluno por ID (GET /api/students/{id})
    @GetMapping("/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable Integer id) {
        Optional<Student> student = studentRepository.findById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get()); // 200 OK com o aluno
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

    // 4. UPDATE: Atualiza um aluno existente (PUT /api/students/{id})
    @PutMapping("/{id}")
    public ResponseEntity<Student> updateStudent(@PathVariable Integer id, @RequestBody Student studentDetails) {
        Optional<Student> student = studentRepository.findById(id);

        if (student.isPresent()) {
            Student existingStudent = student.get();
            // Atualiza os campos
            existingStudent.setNome(studentDetails.getNome());
            existingStudent.setMatricula(studentDetails.getMatricula());

            // Salva e retorna o aluno atualizado
            return ResponseEntity.ok(studentRepository.save(existingStudent));
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }

    // 5. DELETE: Remove um aluno por ID (DELETE /api/students/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Integer id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return ResponseEntity.noContent().build(); // 204 No Content
        } else {
            return ResponseEntity.notFound().build(); // 404 Not Found
        }
    }
}