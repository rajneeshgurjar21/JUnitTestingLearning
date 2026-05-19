package com.example.springboottest.pojo;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class EmployeeTest {

    Employee employee;


    //parameterized constructor test
    @Test
    void TestForPrameterizedConstructorCheck(){
        employee=new Employee(1l,"ram",10.0);
        assertEquals(1L,employee.getId());
        assertEquals("ram",employee.getName());
        assertEquals(10.0,employee.getSalary());
    }

    //Getter Setter Testing
    @Test
    void TestForNameGetterSetter(){
        employee=new Employee();
        employee.setName("ram");
        assertEquals("ram",employee.getName());
    }


}
