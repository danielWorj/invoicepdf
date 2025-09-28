package com.bill.server.Controller;

import com.bill.server.GeneratePDF;
import com.bill.server.Product.Product;
import com.bill.server.Product.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;

import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import java.util.List;

@Controller
public class ProductControllerImp implements ProductControllerInt{
    @Autowired
    private ProductRepository productRepository;

    @Override
    public ResponseEntity<String> generatePdf() throws MalformedURLException, FileNotFoundException {
        List<Product> products = this.productRepository.findAll();
        GeneratePDF generatePDF = new GeneratePDF();
        generatePDF.generate(products);

        return ResponseEntity.ok("PDF genere avec succes");
    }
}
