public class Subject {
    String name , difficulty ;
    int   priority , count, lectures , examDays;  // difficult 1 easy / 2 medium / 3 hard
    boolean hasExam , Done;

    public Subject (String name , int lectures , String difficulty , boolean hasExam , int examDays){
        this.name = name;
        this.lectures = lectures;
        this.difficulty = difficulty;
        this.hasExam = hasExam;
        this.examDays= examDays;
        this.Done = false;

        calculateScore();
    }
    private void calculateScore() {
        if (difficulty=="hard"){
            count = 5 ;
        }
        else if (difficulty== "mediem"){
            count = 3 ;
        }
        else{
            count = 1;
        }
        priority = lectures + (count);
        if (hasExam) {
            priority += (8-examDays);
        }

    }

    public void markAsCompleted() {
        Done = true;
    }
    public String toString() {
        return name + " | Priority: " + priority +
                " | Completed: " + (Done ? "Yes" : "No");
    }
}
