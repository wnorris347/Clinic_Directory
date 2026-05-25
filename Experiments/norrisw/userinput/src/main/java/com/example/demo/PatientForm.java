package com.example.demo;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public class PatientForm {
    @NotNull
    @Size(min=2, max=40)
    private String name;

    @NotNull
    @Min(0)
    private Integer age;

    @NotNull
    @Min(0)
    private Integer height;

    @NotNull
    @Min(0)
    private float weight;

    public String getName(){
        return this.name;
    }

    public void setName(String name){
        this.name = name;
    }

    public Integer getAge(){
        return this.age;
    }

    public void setAge(int age){
        this.age = age;
    }

    public Integer getHeight(){
        return this.height;
    }

    public void setHeight(int height){
        this.height = height;
    }

    public float getWeight(){
        return this.weight;
    }

    public void setWeight(float weight){
        this.weight = weight;
    }

    public String toString(){
        return "Name: " + this.name + "\t Age: " + this.age + "\n Height: " + getHeight() + "\t Weight: " + this.weight + "lbs";
    }
}