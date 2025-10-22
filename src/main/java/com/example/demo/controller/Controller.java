package com.example.demo.controller;

import com.example.demo.Endereco;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {


    @PostMapping("/endereco")
    public String novoEndereco(@RequestBody @Valid Endereco endereco) {
        return endereco.toString();
    }
}
