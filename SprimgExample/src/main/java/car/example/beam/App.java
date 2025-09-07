package car.example.beam;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationBeamContext.xml");

        MyBeam myBeam = (MyBeam) context.getBean("myBeam");
        MyBeam carObject = (MyBeam) context.getBean("carObject");
        System.out.println(carObject.toString());
    }
}
