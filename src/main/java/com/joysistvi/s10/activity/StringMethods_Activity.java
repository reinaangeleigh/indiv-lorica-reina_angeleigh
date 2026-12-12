package com.joysistvi.s10.activity;

import java.util.Arrays;


    public class StringMethods_Activity {
        public static void main(String[] args) {

            // contains() - checks if the color list contains "Yellow"
            String colors = "Pink, Yellow, Sky Blue, Mint";
            boolean hasYellow = colors.contains("Yellow");
            System.out.println("contains(): " + hasYellow);

            // endsWith() - dhecks if a chess move notation ends with '#' (checkmate)
            String chessMove = "Qh7#";
            boolean isCheckmate = chessMove.endsWith("#");
            System.out.println("endsWith(): " + isCheckmate);

            // startsWith() - checks if a Rubik's cube scramble starts with "R'"
            String cubeScramble = "R' U2 F D' L2 B";
            boolean startsWithRPrime = cubeScramble.startsWith("R'");
            System.out.println("startsWith(): " + startsWithRPrime);

            // indexOf() - finds the starting index of "Circuits" in a subject list
            //                 (M=0, a=1, t=2, h=3, ,=4, space=5, C=6)
            String subjects = "Math, Circuits, Programming";
            int subjectIndex = subjects.indexOf("Circuits");
            System.out.println("indexOf(): " + subjectIndex);

            // trim() - removes extra leading and trailing spaces from a messy chess opening name
            String messyOpening = "             Sicilian Defense   ";
            String cleanOpening = messyOpening.trim();
            System.out.println("trim(): " + cleanOpening);

            // replace() - replaces "3x3" with "4x4" in a Rubik's cube category label
            String cubeEvent = "3x3 Speedsolve";
            String nextEvent = cubeEvent.replace("3x3", "4x4");
            System.out.println("replace(): " + nextEvent);

            // toCharArray() - breaks a short Rubik's cube trigger ("RUR'U'") into individual characters
            String sexyMove = "RUR'U'";
            char[] moveChars = sexyMove.toCharArray();
            System.out.println("toCharArray(): " + Arrays.toString(moveChars));

            // string.valueOf() - converts a chess Elo rating (1450) into a String
            int chessRating = 1450;
            String ratingText = String.valueOf(chessRating);
            System.out.println("valueOf(): Rating " + ratingText);
        }


}
