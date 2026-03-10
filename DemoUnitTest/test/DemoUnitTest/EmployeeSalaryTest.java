/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package DemoUnitTest;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author doanh
 */
public class EmployeeSalaryTest {
    EmployeeSalary sal;
    public EmployeeSalaryTest() {
    }

    @Test(expected = IllegalArgumentException.class)
    public void testCalculateSalary() {
        sal = new EmployeeSalary();
        double result= sal.calculateSalary(0, 0,0); 
    }
    
}
