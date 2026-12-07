// Name: Sierra Hardy
// Assignment: Tests class

import java.util.Scanner;

public class Tests {
    private double ave;
    private int count;
    private int score;

    public Tests() {
        ave = 0;
        count = 0;
        setScore(0);
    }

    public double getAve() {
        return ave;
    }

    public int getCount() {
        return count;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int newScore) {
        score = newScore;
    }

    public void getAverage() {
        Scanner input = new Scanner(System.in);
        double sum = 0;
        int numScores = 0;

        System.out.println("Enter a test score (-1 to quit):");
        setScore(input.nextInt());

        while (getScore() != -1) {
            sum += getScore();
            numScores++;
            System.out.println("Enter a test score (-1 to quit):");
            setScore(input.nextInt());
        }

        count = numScores;
        ave = sum / numScores;
    }

    public String toString() {
        return "The average of the " + count + " scores entered is " + String.format("%.2f", ave) + ".";
    }
}