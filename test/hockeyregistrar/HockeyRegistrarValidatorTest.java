package hockeyregistrar;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author patel
 */
public class HockeyRegistrarValidatorTest {
    
    public HockeyRegistrarValidatorTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    @Test
    public void testValidateBirthYearGood() {
        System.out.println("validateBirthYear Good");
        int playerBirthYear = 2012;
        HockeyRegistrarValidator instance = new HockeyRegistrarValidator();
        boolean expResult = true;
        boolean result = instance.validateBirthYear(playerBirthYear);
        assertEquals(expResult, result);
    }

    @Test
    public void testValidateBirthYearBad() {
        System.out.println("validateBirthYear Bad");
        int playerBirthYear = 2008;
        HockeyRegistrarValidator instance = new HockeyRegistrarValidator();
        boolean expResult = false;
        boolean result = instance.validateBirthYear(playerBirthYear);
        assertEquals(expResult, result);
    }

    @Test
    public void testValidateBirthYearBoundary() {
        System.out.println("validateBirthYear Boundary");
        int playerBirthYear = 2009;
        HockeyRegistrarValidator instance = new HockeyRegistrarValidator();
        boolean expResult = true;
        boolean result = instance.validateBirthYear(playerBirthYear);
        assertEquals(expResult, result);
    }
}                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       