package com.example.autowire.byconstructor;

public class Car {
    Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }
//used setters in previous code
//    public void setSpecification1(Specification specification) {
//        this.specification = specification;
//    }

    public void getDetails(){
        System.out.println(specification.toString());
    }
}
