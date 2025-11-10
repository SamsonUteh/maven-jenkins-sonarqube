package quickstart;

import org.junit.Test;
import junit.framework.TestSuite;

/**
 * Unit test for simple App.
 */
public class AppTest
{
    // Method 1: Prints a greeting
    @Test
    public void printGreeting() {
        System.out.println("Hello, welcome to Java!");
    }

    // Method 2: Prints a motivational quote
    @Test
    public void printMotivation() {
        System.out.println("Keep pushing forward, success is near!");
    }

    // Method 3: Prints a farewell message
    @Test
    public void printFarewell() {
        System.out.println("Goodbye! Have a great day!");
    }

}
