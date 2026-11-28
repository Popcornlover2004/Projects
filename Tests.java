// Name: Sierra Hardy
// Assignment: Tests

public class Tests {
    public static void main(String[] args) {
        double score1 = 95.1;
        double score2 = 83.4;
        double score3 = 88.6;

        double average = (score1 + score2 + score3) / 3;

        System.out.println("Test score 1:  " + score1);
        System.out.println("Test score 2:  " + score2);
        System.out.println("Test score 3:  " + score3);
        System.out.printf("The average of 3 test scores is:  %.2f%n", average);
    }
}