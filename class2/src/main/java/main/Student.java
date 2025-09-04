package main;

public class Student {
    private String rollNo;
    private String clazz;
    private float mathScore;
    private float physicsScore;
    private float chemistryScore;
    private float literatureScore;
    private float englishScore;
    private float averageScore;
    private String rating;

    public Student(String rollNo, String clazz, float mathScore, float physicsScore, float chemistryScore, float literatureScore, float englishScore) {
        this.rollNo = rollNo;
        this.clazz = clazz;
        this.mathScore = mathScore;
        this.physicsScore = physicsScore;
        this.chemistryScore = chemistryScore;
        this.literatureScore = literatureScore;
        this.englishScore = englishScore;
        calculateAverageScore();
        determineRating();
    }

    private void calculateAverageScore() {
        this.averageScore = (mathScore + physicsScore + chemistryScore + literatureScore + englishScore) / 5;
    }

    private void determineRating() {
        if (averageScore < 5) {
            this.rating = "YEU";
        } else if (averageScore < 7) {
            this.rating = "TB";
        } else if (averageScore < 9) {
            this.rating = "KHA";
        } else if (averageScore <= 10) {
            this.rating = "GIOI";
        }
    }

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public String getClazz() {
        return clazz;
    }

    public void setClazz(String clazz) {
        this.clazz = clazz;
    }

    public float getMathScore() {
        return mathScore;
    }

    public void setMathScore(float mathScore) {
        this.mathScore = mathScore;
    }

    public float getPhysicsScore() {
        return physicsScore;
    }

    public void setPhysicsScore(float physicsScore) {
        this.physicsScore = physicsScore;
    }

    public float getChemistryScore() {
        return chemistryScore;
    }

    public void setChemistryScore(float chemistryScore) {
        this.chemistryScore = chemistryScore;
    }

    public float getLiteratureScore() {
        return literatureScore;
    }

    public void setLiteratureScore(float literatureScore) {
        this.literatureScore = literatureScore;
    }

    public float getEnglishScore() {
        return englishScore;
    }

    public void setEnglishScore(float englishScore) {
        this.englishScore = englishScore;
    }

    public float getAverageScore() {
        return averageScore;
    }

    public void setAverageScore(float averageScore) {
        this.averageScore = averageScore;
    }

    public String getRating() {
        return rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    @Override
    public String toString() {
        return "Student{" +
                "rollNo='" + rollNo + '\'' +
                ", clazz='" + clazz + '\'' +
                ", mathScore=" + mathScore +
                ", physicsScore=" + physicsScore +
                ", chemistryScore=" + chemistryScore +
                ", literatureScore=" + literatureScore +
                ", englishScore=" + englishScore +
                ", averageScore=" + averageScore +
                ", rating='" + rating + '\'' +
                '}';
    }
}
