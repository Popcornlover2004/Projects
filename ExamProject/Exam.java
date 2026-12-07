// Name: Sierra Hardy
// Assignment: Exam class (inheritance)

public class Exam extends Assessment {
    private int numQuestions;
    private double pointsEach;
    private int numMissed;

    public Exam(int questions, int missed) {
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