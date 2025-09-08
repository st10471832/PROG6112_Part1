/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.series;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author RC_Student_lab
 */
public class SeriesIT {
    
    public SeriesIT() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getSeriesId method, of class Series.
     */
    @Test
    public void testGetSeriesId() {
        System.out.println("getSeriesId");
        Series instance = null;
        int expResult = 0;
        int result = instance.getSeriesId();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getSeriesName method, of class Series.
     */
    @Test
    public void testGetSeriesName() {
        System.out.println("getSeriesName");
        Series instance = null;
        String expResult = "";
        String result = instance.getSeriesName();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setSeriesName method, of class Series.
     */
    @Test
    public void testSetSeriesName() {
        System.out.println("setSeriesName");
        String seriesName = "";
        Series instance = null;
        instance.setSeriesName(seriesName);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAgeRestriction method, of class Series.
     */
    @Test
    public void testGetAgeRestriction() {
        System.out.println("getAgeRestriction");
        Series instance = null;
        int expResult = 0;
        int result = instance.getAgeRestriction();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setAgeRestriction method, of class Series.
     */
    @Test
    public void testSetAgeRestriction() {
        System.out.println("setAgeRestriction");
        int ageRestriction = 0;
        Series instance = null;
        instance.setAgeRestriction(ageRestriction);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNumberOfEpisodes method, of class Series.
     */
    @Test
    public void testGetNumberOfEpisodes() {
        System.out.println("getNumberOfEpisodes");
        Series instance = null;
        int expResult = 0;
        int result = instance.getNumberOfEpisodes();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setNumberOfEpisodes method, of class Series.
     */
    @Test
    public void testSetNumberOfEpisodes() {
        System.out.println("setNumberOfEpisodes");
        int numberOfEpisodes = 0;
        Series instance = null;
        instance.setNumberOfEpisodes(numberOfEpisodes);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toString method, of class Series.
     */
    @Test
    public void testToString() {
        System.out.println("toString");
        Series instance = null;
        String expResult = "";
        String result = instance.toString();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
