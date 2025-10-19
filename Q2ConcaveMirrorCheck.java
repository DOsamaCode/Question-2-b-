/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.groupf.q2concavemirrorcheck;

/**
 *
 * @author osama
 */
    import java.util.Scanner;
public class Q2ConcaveMirrorCheck {

    public static void main(String[] args) {
    

        Scanner input = new Scanner(System.in);

        double u, v, f;  // u = object distance, v = image distance, f = focal length

        // Step 1: Accept input
        System.out.print("Enter the object distance u (in cm, use negative for concave mirror): ");
        u = input.nextDouble();

        System.out.print("Enter the image distance v (in cm): ");
        v = input.nextDouble();

        // Step 2: Calculate focal length using mirror formula
        f = (u * v) / (u + v);

        // Step 3: Display results
        System.out.println("\nCalculated focal length (f): " + f + " cm");

        // Step 4: Check if focal length is within acceptable range
        if (f >= 21.0 && f <= 25.0) {
            System.out.println("The mirror is ACCEPTABLE (focal length is within range).");
        } else {
            System.out.println("The mirror is NOT acceptable (focal length is out of range).");
        }
    }
}
        
   
    

