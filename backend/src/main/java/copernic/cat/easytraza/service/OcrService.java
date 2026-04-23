/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package copernic.cat.easytraza.service;

import java.io.File;
import org.springframework.stereotype.Service;
import net.sourceforge.tess4j.ITesseract;
import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;

/**
 *
 * @author angel
 */
@Service
public class OcrService {

    public String extraerTexto(File imageFile) {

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