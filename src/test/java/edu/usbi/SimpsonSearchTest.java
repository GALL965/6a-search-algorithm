package edu.usbi;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class SimpsonSearchTest {

    @Test
    public void testSearchCase1() {
        // p = 0.20, dof = 6, esperado x = 0.55338
        SimpsonSearch search = new SimpsonSearch(0.20, 6, 0.00001);
        double resultX = search.computeX();
        assertEquals(0.55338, resultX, 0.0001);
    }

    @Test
    public void testSearchCase2() {
        // p = 0.45, dof = 15, esperado x = 1.75305
        SimpsonSearch search = new SimpsonSearch(0.45, 15, 0.00001);
        double resultX = search.computeX();
        assertEquals(1.75305, resultX, 0.0001);
    }

    @Test
    public void testSearchCase3() {
        // p = 0.495, dof = 4, esperado x = 4.60409
        SimpsonSearch search = new SimpsonSearch(0.495, 4, 0.00001);
        double resultX = search.computeX();
        assertEquals(4.60409, resultX, 0.0001);
    }
}
