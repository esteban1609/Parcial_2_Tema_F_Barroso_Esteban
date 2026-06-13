/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.ulp;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class ParameterABOTest {

    public static boolean validarMail(String email) {

        Pattern pattern = Pattern.compile(
            "^[_A-Za-z0-9-\\+]+(\\.[_A-Za-z0-9-]+)*@" +
            "[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
        );

        Matcher matcher = pattern.matcher(email);

        return matcher.find();
    }


    @ParameterizedTest
    @CsvSource({
        "juan@gmail.com,true",
        "ana@yahoo.com,true",
        "correoInvalido,false",
        "otro@correo,false"
    })
    void testValidarEmail(String email, boolean esperado) {

        assertEquals(esperado, validarMail(email)
        );
    }
}