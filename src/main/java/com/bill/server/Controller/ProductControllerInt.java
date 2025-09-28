package com.bill.server.Controller;


import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.FileNotFoundException;
import java.net.MalformedURLException;

@RequestMapping("/api/pdf/")
@CrossOrigin("*")
public interface ProductControllerInt {
    @GetMapping("/generate")
    ResponseEntity<String> generatePdf() throws FileNotFoundException, MalformedURLException;
}
