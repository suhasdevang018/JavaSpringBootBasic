package com.ioc.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LooseCouplingExample {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationGettingUserInfoContext.xml");

        //using IOC
        UserManager userManager = (UserManager) context.getBean("userManagerWithUserDatabase");
        System.out.println(userManager.getUserInfo());

        UserManager userManagerforwebservice = (UserManager) context.getBean("userManagerWithUserWebService");
        System.out.println(userManagerforwebservice.getUserInfo());
    }
}
