package com.easybites.app;

import com.easybites.model.Person;
import com.easybites.service.Vehicle;
import com.easybites.utility.MyConstants;
import static com.easybites.utility.MyConstants.*;

public class Mainapp {
    public static void main(String[] args) {
        Vehicle v = new Vehicle();
        Person person = new Person();
        System.out.println(MyConstants.TAX);
        System.out.println(MyConstants.SHIPPING);
        // we can directly write static variable name and method name as we are using static import statment
        System.out.println(TAX);
        System.out.println(SHIPPING);
        System.out.println(add(6,7));
    }
}
