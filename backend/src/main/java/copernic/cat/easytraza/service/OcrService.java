/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import java.io.File;
import org.springframework.stereotype.Service;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Servicio encargado de realizar reconocimiento óptico de caracteres (OCR)
 * sobre imágenes utilizando la librería Tesseract.
 *
 * <p>
 * Convierte una imagen en texto plano mediante el motor OCR, configurado para
 * idioma español.</p>
 *
 * <p>
 * Este servicio se utiliza principalmente para extraer información de
 * documentos como albaranes, facturas o imágenes escaneadas.</p>
 *
 * @author angel
 */
@Service
public class OcrService {
 private static final Logger log 
         = LoggerFactory.getLogger(OcrService.class);
    /**
     * Extrae texto de una imagen utilizando Tesseract OCR.
     *
     * <p>
     * El método configura el motor OCR con:
     * <ul>
     * <li>Ruta local de datos de Tesseract</li>
     * <li>Idioma español (spa)</li>
     * </ul>
     *
     * @param imageFile archivo de imagen del cual se desea extraer texto
     * @return texto reconocido en la imagen
     * @throws RuntimeException si ocurre un error durante el proceso OCR
     */

    public String extraerTexto(File imageFile) {
  log.info("Iniciando proceso OCR -> archivo={}", imageFile.getName());

        ITesseract tesseract = new Tesseract();

        //ruta de instalación
        tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");

        // idioma español
        tesseract.setLanguage("spa");

        try {
            return tesseract.doOCR(imageFile);
        } catch (Exception e) {
            throw new RuntimeException("Error OCR", e);
        }
    }
}
