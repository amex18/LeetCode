package src;

import src.problems.Problem002;

public class LeetCode {
       public static void main(String[] args) {
        System.out.println("Welcome to your LeetCode compilation!");
        long startTime = System.nanoTime();
        Problem002.run();
        long endTime = System.nanoTime();
        System.out.printf("Total time: %.3f ms%n", (endTime - startTime) / 1_000_000.0);
    }
}
