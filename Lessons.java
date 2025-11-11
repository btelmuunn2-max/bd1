package BD1;


public class Lessons {
    public Subject learned;
    public int score;

    public Lessons(Subject learned, int score) {
        this.learned = learned;
        this.score = score;
    }

    public float getGPA() {
        if (score >= 96 && score <= 100) return 4.0f;
        else if (score >= 91) return 3.7f;
        else if (score >= 88) return 3.4f;
        else if (score >= 84) return 3.0f;
        else if (score >= 81) return 2.7f;
        else if (score >= 78) return 2.4f;
        else if (score >= 74) return 2.0f;
        else if (score >= 71) return 1.7f;
        else if (score >= 68) return 1.3f;
        else if (score >= 64) return 1.0f;
        else if (score >= 61) return 0.7f;
        else return 0.0f;
    }


    public String getGrade() {
        if (score >= 96 && score <= 100) return "A";
        else if (score >= 91) return "A-";
        else if (score >= 88) return "B+";
        else if (score >= 84) return "B";
        else if (score >= 81) return "B-";
        else if (score >= 78) return "C+";
        else if (score >= 74) return "C";
        else if (score >= 71) return "C-";
        else if (score >= 68) return "D+";
        else if (score >= 64) return "D";
        else if (score >= 61) return "D-";
        else return "F";
    }


    @Override
    public String toString() {
        return learned.code + " - " + learned.name + ": " + score + " (" + getGrade() + ")";
    }
}
