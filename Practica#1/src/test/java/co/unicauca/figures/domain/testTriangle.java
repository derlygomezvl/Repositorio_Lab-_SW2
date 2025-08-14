package co.unicauca.figures.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 * @author laura
 */
public class testTriangle {
    
    public testTriangle (){
        
    }
    
    //Prueba 1: Triangulo rectangulo
    @Test
    public void testPerimeterRectangulo(){
        System.out.println("calculate Perimeter");
        Triangle triangle = new Triangle(3, 4, 3, 4, 5);
        double expResult = 3 + 4 + 3;
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaRectangulo(){
        System.out.println("calculate Area");
        Triangle triangle = new Triangle(3, 4, 3, 4, 5);
        double expResult = (4 * 5) / 2;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    
    //Prueba 2: Triangulo equilatero
    @Test
    public void testPerimeterEquilatero(){
        System.out.println("calculate Perimeter");
        Triangle triangle = new Triangle(5, 5, 5, 4.33, 5);
        double expResult = 5 + 5 + 5;
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaEquilatero(){
        System.out.println("calculate Area");
        Triangle triangle = new Triangle(5, 5, 5, 4.33, 5);
        double expResult = (4.33 * 5) / 2;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    
    //Prueba 3: lados, altura y base decimales
    @Test
    public void testPerimeterDecimal(){
        System.out.println("calculate Perimeter");
        Triangle triangle = new Triangle(3.1, 4.2, 3.3, 4.2, 5.1);
        double expResult = 3.1 + 4.2 + 3.3;
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaDecimal(){
        System.out.println("calculate Area");
        Triangle triangle = new Triangle(3.1, 4.2, 3.3, 4.2, 5.1);
        double expResult = (4.2 * 5.1) / 2;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    
    //Prueba 4: Lados, base, altura negativos
    @Test
    public void testPerimeterNegativo(){
        System.out.println("calculate Perimeter");
        Triangle triangle = new Triangle(-3.1, -4.2, 3.3, -4.2, 5.1);
        double expResult = -3.1 - 4.2 + 3.3;
        double result = triangle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaNegativo(){
        System.out.println("calculate Area");
        Triangle triangle = new Triangle(-3.1, -4.2, 3.3, -4.2, 5.1);
        double expResult = (-4.2 * 5.1) / 2;
        double result = triangle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
