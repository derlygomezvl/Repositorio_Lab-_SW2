package co.unicauca.figures.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 *
 * @author brada
 */
public class testCircle {
    
    public testCircle() {
    }
    
    //Prueba 1: Radio entero
    @Test
    public void testPerimeter(){
        System.out.println("calculate Perimeter");
        Circle circle = new Circle(2);
        double expResult = 2 * Math.PI * 2;
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea(){
        System.out.println("calculate Area");
        Circle circle = new Circle(2);
        double expResult = Math.PI * 2 * 2;
        double result = circle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    //Prueba 2: Radio cero
    @Test
    public void testPerimeterCero(){
        System.out.println("calculate Perimeter");
        Circle circle = new Circle(0);
        double result = circle.calculatePerimeter();
        assertEquals(0, result, 0.01);
    }
    
    @Test
    public void testAreaCero(){
        System.out.println("calculate Area");
        Circle circle = new Circle(0);
        double result = circle.calculateArea();
        assertEquals(0, result, 0.01);
    }
    
    //Prueba 3: Radio decimal
    @Test
    public void testPerimeterDecimal(){
        System.out.println("calculate Perimeter");
        Circle circle = new Circle(2.5);
        double expResult = 2 * Math.PI * 2.5;
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaDecimal(){
        System.out.println("calculate Area");
        Circle circle = new Circle(2.5);
        double expResult = Math.PI * (2.5 * 2.5);
        double result = circle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    //Prueba 4: Radio negativo
    @Test
    public void testPerimeterNegativo(){
        System.out.println("calculate Perimeter");
        Circle circle = new Circle(-2);
        double expResult = 2 * Math.PI * (-2);
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaNegativo(){
        System.out.println("calculate Area");
        Circle circle = new Circle(-2);
        double expResult = Math.PI * (-2) * (-2);
        double result = circle.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    //Prueba 5: Radio grande
    @Test
    public void testPerimeterGrande(){
        System.out.println("calculate Perimeter");
        Circle circle = new Circle(1200000);
        double expResult = 2 * Math.PI * 1200000;
        double result = circle.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaGrande(){
        System.out.println("calculate Area");
        Circle circle = new Circle(120000);
        double result = circle.calculateArea();
        double expResult = Math.PI * (120000d * 120000d);
        assertEquals(expResult, result, 0.001);
    }
}
