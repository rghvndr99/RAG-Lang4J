package com.example.rag;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;

public class PDFLoader {

    public static String load(String path)
            throws Exception {

        try (PDDocument document =
                     Loader.loadPDF(
                             new File(path))) {

            PDFTextStripper stripper =
                    new PDFTextStripper();

            return stripper.getText(document);
        }
    }
}