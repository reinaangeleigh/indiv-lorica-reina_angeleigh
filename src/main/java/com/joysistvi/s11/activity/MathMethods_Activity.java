package com.joysistvi.s11.activity;

public class MathMethods_Activity {

        public static void main(String[] args) {
            // 1. Math.abs() - Temperature drop
            // Returns the positive difference regardless of direction.
            // Example: A temperature change of -12°C has an absolute change of 12°C.
            System.out.println("Math.abs(): " + Math.abs(-12));

            // 2. Math.max() - Comparing two game high scores
            // Returns the larger of two numbers.
            // Example: Compares Player 1's score (1450) and Player 2's score (1890), returning 1890.
            System.out.println("Math.max(): " + Math.max(1450, 1890));

            // 3. Math.min() - Finding the cheaper item while shopping
            // Returns the smaller of two numbers.
            // Example: Compares two prices (₱250 and ₱199), returning the lower price of 199.
            System.out.println("Math.min(): " + Math.min(250, 199));

            // 4. Math.pow() - Calculating the area of a square room
            // Raises a base number to an exponent (side^2).
            // Example: A square bedroom with 4-meter walls has an area of 4^2 = 16.0 sq. meters.
            System.out.println("Math.pow(): " + Math.pow(4, 2));

            // 5. Math.sqrt() - Finding the side length of a square garden
            // Returns the square root of a number.
            // Example: A square garden with an area of 49 sq. meters has sides of 7.0 meters each.
            System.out.println("Math.sqrt(): " + Math.sqrt(49));

            // 6. Math.round() - Rounding a restaurant bill to the nearest peso
            // Rounds a decimal to the nearest whole integer.
            // Example: A bill of ₱348.75 rounds to the nearest peso, returning 349.
            System.out.println("Math.round(): " + Math.round(348.75));

            // 7. Math.ceil() - Buying packs of drinks for a party
            // Always rounds UP so you don't run short.
            // Example: Needing 4.2 packs of juice means buying 5.0 packs.
            System.out.println("Math.ceil(): " + Math.ceil(4.2));

            // 8. Math.floor() - Counting full hours worked
            // Always rounds DOWN to count only completed whole units.
            // Example: Working 6.8 hours counts as 6.0 completed hours.
            System.out.println("Math.floor(): " + Math.floor(6.8));

            // 9. Math.random() - Drawing a random Bingo number (1 to 75)
            // Generates a random decimal from 0.0 (inclusive) up to 1.0 (exclusive).
            // Example: Displays the raw random value (0.0 to <1.0) and uses it to draw a Bingo ball (1-75).
            double rawRandom = Math.random();
            int bingoNumber = (int)(rawRandom * 75) + 1;
            System.out.println("Math.random(): " + rawRandom + " (Bingo Ball Drawn: " + bingoNumber + ")");

            // 10. Math.exp() - Bacterial growth or compound growth model
            // Calculates Euler's number e (~2.71828) raised to a given power (e^x).
            // Example: Models continuous growth over 3 time units (e^3), returning ~20.0855.
            System.out.println("Math.exp(): " + Math.exp(3));
        }


}
