package com.example.demo;

import jakarta.validation.Valid;

import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.config.annotation.ViewControllerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Controller
public class WebController implements WebMvcConfigurer{

    public void addViewControllers(ViewControllerRegistry registry){
        registry.addViewController("/results").setViewName("results");
    }

    @GetMapping("/")
    public String showForm(PatientForm patientForm){
        return "form";
    }

    @PostMapping("/")
    public String checkPersonInfo(@Valid PatientForm patientForm, BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return "form";
        }

        return "redirect:/results";
    }
}