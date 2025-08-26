package com.nt.test;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.FileSystemXmlApplicationContext;
import com.nt.beans.WishMessageGenerator;

public class SetterInjectionTest {
    public static void main(String[] args) {
        // Load Spring config file
        ApplicationContext factory = 
            new FileSystemXmlApplicationContext("src/main/java/com/nt/cfgs/applicationContext.xml");

        // get bean
        WishMessageGenerator generator = (WishMessageGenerator) factory.getBean("wmg");

        // call method
        String result = generator.generateMessage("raja");
        System.out.println("Wish message is: " + result);
    }
}