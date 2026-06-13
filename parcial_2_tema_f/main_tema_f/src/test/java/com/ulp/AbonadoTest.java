/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import java.util.concurrent.TimeUnit;

public class AbonadoTest {

    static Abonado ciu;
    static int contador = 1;

    @BeforeAll
    static void antesDeTodo() {
        ciu = new Abonado("Anonimus", 1212);
        System.out.println("INGRESO de abonado del bien");
    }

    @AfterAll
    static void despuesDeTodo() {
        System.out.println(
            LocalDate.now().minusDays(1)
            + " Modem rotos reparados, Abonados Felices"
        );
    }

    @BeforeEach
    void antes() {
        System.out.println("----------------");
        System.out.println("Test " + contador++);
    }

    @AfterEach
    void despues() {
        System.out.println("----------------");
    }

    @Test
    void testValidarPsw() {

        boolean resultado = ciu.validarIngreso(123456);

        assertTrue(resultado);
    }

    @Test
    void testValidarEmail() {

        String email = "test@gmail.com";

        boolean valido =
                email.contains("@")
             && email.contains(".")
             && email.length() < 20;

        assertTrue(valido);
    }

    @Test
    void testCambioPass() {

        String newPass = "1234";

        ciu.cambioPassword(newPass);

        assertEquals(1234, ciu.getPassword());

        System.out.println("Cambio realizado");
    }

    @Test
    @Timeout(value = 30, unit = TimeUnit.MILLISECONDS)
    void testDelay() {

        ciu.delay(45);

    }
    
    @Test
    void testAbonadosDiferentes() {

        Abonado c1 = new Abonado("Juan", 1111);
        Abonado c2 = new Abonado("Pedro", 2222);

        assertNotSame(c1, c2);
    }
}
