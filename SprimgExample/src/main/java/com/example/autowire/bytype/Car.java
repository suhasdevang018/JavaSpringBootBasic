package com.example.autowire.bytype;

public class Car {
    Specification specification;


    public void setSpecification1(Specification specification) {
        this.specification = specification;
    }

    public void getDetails(){
        System.out.println(specification.toString());
    }
}
