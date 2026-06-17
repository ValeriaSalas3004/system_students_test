package ucr.ac.cr.system_students.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ucr.ac.cr.system_students.model.entity.Student;
import ucr.ac.cr.system_students.repository.StudentRepository;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // Activa Mockito en la clase de prueba
class StudentServiceTest {

    @Mock
    private StudentRepository studentRepository; // Simulación del repositorio

    @Mock
    private CourseService courseService; // Simulación del servicio de cursos

    @InjectMocks
    private StudentService studentService; // Clase que estamos probando

    private Student student; // Objeto de prueba

    @BeforeEach
    void setUp() {
        // Se ejecuta antes de cada prueba
        student = new Student("A123", "Vale", 20);
    }

    // Caso exitoso: el estudiante sí existe
    @Test
    void testFindByCarnetSuccess() {

        // Simulación: cuando se busque el carnet, devuelve el estudiante
        when(studentRepository.findByCarnet("A123"))
                .thenReturn(Optional.of(student));

        // Ejecutar el método que estamos probando
        var result = studentService.findByCarnet("A123");

        // Verificar que el nombre sea correcto
        assertEquals("Vale", result.getName());

        // Verificar que el repositorio fue llamado correctamente
        verify(studentRepository).findByCarnet("A123");
    }

    // Caso de error: el estudiante NO existe
    @Test
    void testFindByCarnetNotFound() {

        // Simulación: no se encuentra el estudiante
        when(studentRepository.findByCarnet("A123"))
                .thenReturn(Optional.empty());

        // Verificar que se lance una excepción
        assertThrows(RuntimeException.class, () -> {
            studentService.findByCarnet("A123");
        });

        // Verificar que el repositorio fue llamado
        verify(studentRepository).findByCarnet("A123");
    }
}
