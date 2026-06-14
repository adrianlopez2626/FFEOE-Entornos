package com.jpa.FFEOE.BaseDatos.Service;

import com.jpa.FFEOE.BaseDatos.Entity.Empleado;
import com.jpa.FFEOE.BaseDatos.Repository.EmpleadoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmpleadoServiceTest {

    @Mock
    private EmpleadoRepository empleadoRepository;

    @InjectMocks
    private EmpleadoService empleadoService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    // Prueba 1: Guardar empleado correctamente
    @Test
    void testGuardarEmpleado() {
        Empleado empleadoEntrada = new Empleado(0L, "Ana", "García", 12345678L, "Sistemas");

        Empleado empleadoEsperado = new Empleado(1L, "Ana", "García", 12345678L, "Sistemas");

        when(empleadoRepository.save(any(Empleado.class))).thenReturn(empleadoEsperado);

        Empleado resultado = empleadoService.save(empleadoEntrada);

        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Ana", resultado.getNombre());
        assertEquals("García", resultado.getApellido());

        verify(empleadoRepository, times(1)).save(empleadoEntrada);
    }

    // Prueba 2: Listar todos los empleados
    @Test
    void testListarEmpleados() {
        List<Empleado> empleados = Arrays.asList(
                new Empleado(1L, "Ana", "García", 12345678L, "Sistemas"),
                new Empleado(2L, "Juan", "Pérez", 87654321L, "Ventas")
        );

        when(empleadoRepository.findAll()).thenReturn(empleados);

        List<Empleado> resultado = empleadoService.findAll();

        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Ana", resultado.get(0).getNombre());
        assertEquals("Juan", resultado.get(1).getNombre());

        verify(empleadoRepository, times(1)).findAll();
    }

    // Prueba 3: Eliminar empleado
    @Test
    void testEliminarEmpleado() {
        doNothing().when(empleadoRepository).deleteById(1L);

        empleadoService.deleteById(1L);

        verify(empleadoRepository, times(1)).deleteById(1L);
    }
}