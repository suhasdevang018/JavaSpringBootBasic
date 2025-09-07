package com.loose.coupling;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class LooseCouplingExample {
    public static void main(String[] args) {
        //without using IOC
        UserDataProvider userDataProviderByMYSQL = new UserDatabase();
        UserManager userManager = new UserManager(userDataProviderByMYSQL);
        System.out.println(userManager.getUserInfo());

        //getting data/details by web services
        UserDataProvider userDataProviderByWebservice = new UserWebService();
        userManager = new UserManager(userDataProviderByWebservice);
        System.out.println(userManager.getUserInfo());
    }
}
