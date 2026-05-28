/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.controller;

import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

/**
 * Manejador global de excepciones para la API REST.
 *
 * <p>
 * Intercepta las excepciones lanzadas en los controladores y las convierte en
 * respuestas HTTP estructuradas y controladas.</p>
 *
 * <p>
 * En este caso gestiona específicamente las excepciones de tipo
 * {@link ResponseStatusException}, devolviendo el código HTTP correspondiente
 * junto con un mensaje de error en formato JSON.</p>
 *
 * <p>
 * Esto permite estandarizar las respuestas de error de la API.</p>
 *
 * @author angel
 */
@RestControllerAdvice
public class GlobalExceptionHandler {
     private static final Logger logger =
            LoggerFactory.getLogger(GlobalExceptionHandler.class);


    /**
     * Maneja excepciones de tipo ResponseStatusException.
     *
     * @param ex excepción capturada
     * @return respuesta HTTP con código de estado y mensaje de error
     */
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handle(ResponseStatusException ex) {
         logger.error(
                "Excepción ResponseStatusException capturada: {}",
                ex.getReason()
        );
        return ResponseEntity
                .status(ex.getStatusCode())
                .body(Map.of(
                        "message", ex.getReason()
                ));
    }
}
