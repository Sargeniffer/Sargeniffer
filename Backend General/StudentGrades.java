package backend;

public class StudentGrades {
        int mathematics;
        int history;
        int geography;
        int total;
        double percentage;

// Constructor - this initialises the students scores and calculates the total and percentage
       public StudentGrades(int mathematics, int history, int geography) {
           this.mathematics = mathematics;
           this.history = history;
           this.geography = geography;
           this.total = mathematics + history + geography;
           this.percentage = calculatePercentage();
        }

//Method to display maths score
       public void displayMathsScore() {
                System.out.println("Mathematics Score: " + mathematics + "/150");
        }

//Method to display history score
       public void displayHistoryScore(){
                System.out.println("History Score: " + history + "/150");
        }

//Method to display geography score
       public void displayGeographyScore(){
                System.out.println("Geography Score; " + geography + "/150");
        }

//Method to calculate percentage
       private double calculatePercentage() {
           return (total / 450.0) * 100;
        }

//Method to display total and percentage
       public void displayTotalAndPercentage(){
           System.out.println("Total Score; " + total + "/450");
           System.out.println("Overall Percentage: " + String.format("%.2f", percentage) + "%");
           System.out.println("Result: " + checkPassFail());
        }
//Method to show whether the overall score is a pass or a fail based on the percentage being above 50%
       private String checkPassFail(){
        if (percentage >= 50 && !failsAnySubject()) {
            return "Pass";
        }else{
            return "Fail\n" + getFailedSubjectsMessage();
        }
    }

//Method to show which subjects have failed
    private String getFailedSubjectsMessage() {
           StringBuilder message = new StringBuilder("Failed subjects: ");
           int passMark = 75;
           if (mathematics < passMark){
               message.append("Maths ");
           }
           if (history < passMark){
               message.append("History ");
           }
           if (geography < passMark){
               message.append("Geography ");
           }
           if (message.toString().equals("Failed subjects: ")){
               message.append("None");
           }
           return message.toString();
    }

//Method to show if the student fails any subject
    private boolean failsAnySubject() {
           int passMark = 75; //half of 150 for the pass mark
        return mathematics < passMark || history < passMark || geography < passMark;
    }



//Instance calling the methods to display the scores and percentages
        public static void main(String[] args) {
            StudentGrades student = new StudentGrades(10, 130, 110);
            student.displayMathsScore();
            student.displayHistoryScore();
            student.displayGeographyScore();
            student.displayTotalAndPercentage();

    }


}