package car.example.constructor.njection;

public class Car {
    Specification specification;

    public Car(Specification specification) {
        this.specification = specification;
    }

    public void getDetails(){
        System.out.println(specification.toString());
    }
}
