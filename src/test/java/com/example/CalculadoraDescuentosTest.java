package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraDescuentosTest {
    
    @Test
    void testPrecioFinalDescuentoCero() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(100.0, calc.calcularPrecioFinal(100.0, 0));
    }
    
    @Test
    void testPrecioFinalDescuentoCien() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(0.0, calc.calcularPrecioFinal(100.0, 100));
    }
    
    @Test
    void testPrecioFinalDescuentoNormal() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(80.0, calc.calcularPrecioFinal(100.0, 20));
    }
    
    @Test
    void testPrecioFinalConDecimales() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertEquals(72.50, calc.calcularPrecioFinal(100.0, 27.5));
    }
    
    @Test
    void testPrecioOriginalInvalido() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertThrows(IllegalArgumentException.class, () -> calc.calcularPrecioFinal(0, 10));
        assertThrows(IllegalArgumentException.class, () -> calc.calcularPrecioFinal(-50, 10));
    }
    
    @Test
    void testPorcentajeDescuentoInvalido() {
        CalculadoraDescuentos calc = new CalculadoraDescuentos();
        assertThrows(IllegalArgumentException.class, () -> calc.calcularPrecioFinal(100, -10));
        assertThrows(IllegalArgumentException.class, () -> calc.calcularPrecioFinal(100, 150));
    }
}