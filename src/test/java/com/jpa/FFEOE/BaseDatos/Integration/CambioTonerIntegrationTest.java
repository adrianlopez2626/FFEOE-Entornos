package com.jpa.FFEOE.BaseDatos.Integration;

import com.jpa.FFEOE.BaseDatos.Entity.CambioToner;
import com.jpa.FFEOE.BaseDatos.Entity.Empleado;
import com.jpa.FFEOE.BaseDatos.Entity.Impresora;
import com.jpa.FFEOE.BaseDatos.Entity.Toner;
import com.jpa.FFEOE.BaseDatos.Repository.CambioTonerRepository;
import com.jpa.FFEOE.BaseDatos.Repository.EmpleadoRepository;
import com.jpa.FFEOE.BaseDatos.Repository.ImpresoraRepository;
import com.jpa.FFEOE.BaseDatos.Repository.TonerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CambioTonerIntegrationTest {

    @Autowired
    private EmpleadoRepository empleadoRepository;

    @Autowired
    private ImpresoraRepository impresoraRepository;

    @Autowired
    private TonerRepository tonerRepository;

    @Autowired
    private CambioTonerRepository cambioTonerRepository;

    @Test
    void testCrearCambioTonerCompleto() {
        // 1. Crear Empleado
        Empleado empleado = new Empleado();
        empleado.setNombre("Prueba");
        empleado.setApellido("Integración");
        empleado.setDNI(99999999L);
        empleado.setDepartamento("Test");
        empleado = empleadoRepository.save(empleado);

        // 2. Crear Impresora
        Impresora impresora = new Impresora();
        impresora.setModelo("Impresora Test");
        impresora.setEstado("Operativa");
        impresora.setUbicacion("Laboratorio");
        impresora = impresoraRepository.save(impresora);

        // 3. Crear Toner
        Toner toner = new Toner();
        toner.setModelo("Toner Test");
        toner.setColor("Negro");
        toner.setStock(10);
        toner = tonerRepository.save(toner);

        // 4. Crear CambioToner
        CambioToner cambioToner = new CambioToner();
        cambioToner.setTipo("Cambio prueba integración");
        cambioToner.setFecha(LocalDate.now());
        cambioToner.setEmpleado(empleado);
        cambioToner.setImpresora(impresora);
        cambioToner.setToner(toner);
        cambioToner = cambioTonerRepository.save(cambioToner);

        // 5. Verificaciones
        assertNotNull(cambioToner.getId());
        assertTrue(cambioToner.getId() > 0);
        assertEquals(empleado.getId(), cambioToner.getEmpleado().getId());
        assertEquals(impresora.getId(), cambioToner.getImpresora().getId());
        assertEquals(toner.getId(), cambioToner.getToner().getId());

        // 6. Limpiar datos creados (opcional)
        cambioTonerRepository.deleteById(cambioToner.getId());
        empleadoRepository.deleteById(empleado.getId());
        impresoraRepository.deleteById(impresora.getId());
        tonerRepository.deleteById(toner.getId());
    }
}