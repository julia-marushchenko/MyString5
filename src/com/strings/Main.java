/**
 *  Java program to use print initials of a name.
 */

package com.strings;

/**
 *  Main class.
 */
public class Main {

    // Main class to run java program.
    public static void main(String[] args) {

        // Creating strings.
        String firstName = "Julia";
        String lastName = "Marushchenko";

        // Printing initials
        System.out.println("" + firstName.charAt(0) + lastName.charAt(0)); // Output: JM

    }
}