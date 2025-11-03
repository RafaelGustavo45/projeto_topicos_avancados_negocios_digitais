package repository;

import com.livraria.api.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repositório para operações CRUD na entidade Student.
 * Herda JpaRepository, fornecendo métodos CRUD básicos prontos.
 */
@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
    // A interface herda métodos CRUD como save(), findById(), findAll(), deleteById(), etc.
}