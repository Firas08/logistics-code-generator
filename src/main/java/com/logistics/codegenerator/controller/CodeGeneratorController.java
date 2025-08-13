package com.logistics.codegenerator.controller;


import com.logistics.codegenerator.CodeGeneratorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/codes")
@CrossOrigin

public class CodeGeneratorController {

    private CodeGeneratorService codeGeneratorService;

    @Autowired
    public CodeGeneratorController(CodeGeneratorService codeGeneratorService) {
        this.codeGeneratorService = codeGeneratorService;
    }

    @GetMapping("/generate")
    public ResponseEntity<String> generateLogisticsCode(@RequestParam String type) {
        try {

            // Call the generateCode() method of your CodeGeneratorService to get the code.
            String generatedCode = codeGeneratorService.generateCode(type);
            // Return the generated code with an HTTP 200 OK status.
            return new ResponseEntity<>(generatedCode, HttpStatus.OK);


        } catch (IllegalArgumentException e) {
            // If the CodeGeneratorService throws an IllegalArgumentException,
            // return an HTTP 400 Bad Request status with the exception message.
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        } catch (Exception e) {
            // Handle any other unexpected exceptions, returning an HTTP 500 Internal Server Error status.
            // It is recommended to log these internal server errors for debugging.
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }


    }

    @GetMapping("/hello")
    public String sayHello() {
        return "Hello from Code Generator API!";
    }

}
