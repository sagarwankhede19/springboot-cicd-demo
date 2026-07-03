package com.sagar.springboot_cicd_demo.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CalculatorTest {

    Calculator calculator = new Calculator();

    @Test
    void testAddition() {

        assertEquals(5, calculator.add(2, 3));

    }

}