/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DemoUnitTest;

/**
 *
 * @author doanh
 */
public class EmployeeSalary {
   public double calculateSalary(int yearOfService, double basicSalary, double performanceRating){
       if(yearOfService<0 || basicSalary<=0 || performanceRating <=0|| performanceRating >5)
       {
           throw new IllegalArgumentException("Invalid input value");
       }
       double bonus=0.0;
       double deduction = 0.0;
       if(yearOfService>10){
           bonus = 0.1*basicSalary;
           } else if(yearOfService>=5){
               bonus=0.05*basicSalary;
           }
       if(performanceRating<3){
           deduction = 0.05*basicSalary;
       }
       return basicSalary+bonus-deduction;
   } 
}
