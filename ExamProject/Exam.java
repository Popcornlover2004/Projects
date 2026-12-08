// Name: Sierra Hardy
// Assignment: Exam class (inheritance and exception handling)

public class Exam extends Assessment {
    private int numQuestions;
    private double pointsEach;
    private int numMissed;

    public Exam(int questions, int missed) {
        if (questions == 0) {
            throw new ArithmeticException("An exam cannot have 0 questions.");
        }
        numQuestions = questions;
        numMissed = missed;
        pointsEach = 100.0 / questions;
        double numericScore = 100.0 - (missed * pointsEach);
        setScore((int) numericScore);
    }

    public double getPointsEach() {
        return pointsEach;
    }

    public int getNumMissed() {
        return numMissed;
    }
}