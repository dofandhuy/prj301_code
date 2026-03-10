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
public class QuadraticEquationTest {
    QuadraticEquation qua;
    public QuadraticEquationTest() {
        qua= new QuadraticEquation();
    }

   @Test
    public void testTwoSolutions() {
        double[] result = qua.solve(1, -3, 2); // x^2 - 3x + 2 = 0 → x=1,2
        assertEquals(2, result.length);
        // kiểm tra xem kết quả có chứa 1 và 2 không (theo bất kỳ thứ tự nào)
        boolean has1 = (result[0] == 1 || result[1] == 1);
        boolean has2 = (result[0] == 2 || result[1] == 2);
        assertTrue(has1 && has2);
    }

    @Test
    public void testOneSolution() {
        double[] result = qua.solve(1, 2, 1); // x^2 + 2x + 1 = 0 → x=-1
        assertEquals(1, result.length);
        assertEquals(-1, result[0], 0.0001); // cho phép sai số nhỏ
    }

    @Test
    public void testNoSolution() {
        double[] result = qua.solve(1, 0, 1); // x^2 + 1 = 0 → vô nghiệm
        assertEquals(0, result.length);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testInvalidA() {
        qua.solve(0, 2, 1); // a=0 → ngoại lệ IllegalArgumentException
    }
}

