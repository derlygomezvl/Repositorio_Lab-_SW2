package co.unicauca.figures.domain;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;


public class testSquare {
    
    public testSquare() {
        
    }
    
    //Prueba 1: Lados enteros
    @Test
    public void testPerimeter(){
        System.out.println("calculate Perimeter");
        Square square = new Square(5);
        double expResult = 4 * 5;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testArea(){
        System.out.println("calculate Area");
        Square square = new Square(5);
        double expResult = 5 * 5;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    
    //Prueba 2: Lados decimales
    @Test
    public void testPerimeterDecimal(){
        System.out.println("calculate Perimeter");
        Square square = new Square(3.5);
        double expResult = 4 * 3.5;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaDecimal(){
        System.out.println("calculate Area");
        Square square = new Square(3.5);
        double expResult = 3.5 * 3.5;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    
    //Prueba 3: Lados negativos
    @Test
    public void testPerimeterNegativo(){
        System.out.println("calculate Perimeter");
        Square square = new Square(-7);
        double expResult = 4 * -7;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaNegativo(){
        System.out.println("calculate Area");
        Square square = new Square(-7);
        double expResult = -7 * -7;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
    
    
    //Prueba 3: Lados grandes
    @Test
    public void testPerimeterGrande(){
        System.out.println("calculate Perimeter");
        Square square = new Square(12000);
        double expResult = 4 * 12000;
        double result = square.calculatePerimeter();
        assertEquals(expResult, result, 0.01);
    }
    
    @Test
    public void testAreaGrande(){
        System.out.println("calculate Area");
        Square square = new Square(12000);
        double expResult = 12000 * 12000;
        double result = square.calculateArea();
        assertEquals(expResult, result, 0.01);
    }
}
