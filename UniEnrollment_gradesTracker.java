public class UniEnrollment_gradesTracker {
    public static void main(String[] args) {
        String[] studentNames = {"Jeonghan", "Hoshi", "Joshua", "Dk", "Mingyu"};

        double[][] grades = {
            {85, 90, 78}, 
            {88, 76, 92}, 
            {65, 70, 72}, 
            {95, 89, 91}, 
            {78, 85, 88}  
        };

        System.out.println("Student Grades and Averages:");
        System.out.println("------------------------------");

        for (int i = 0; i < studentNames.length; i++) {
            double sum = 0;

            for (int j = 0; j < grades[i].length; j++) {
                sum += grades[i][j];
            }

            double average = sum / grades[i].length;

            System.out.printf("%s: Average Grade = %.2f%n", studentNames[i], average);
        }
    }
}

//University Course Enrollment and Grades Tracker
//Objective: Manage student enrollment, track grades for multiple subjects, and calculate average grades for each student.

//Scenario: You are tasked with creating a system that tracks students' enrollment and their grades for different subjects in a university course. You need to:
//Track student names using a one-dimensional array.
//Store grades for each student across multiple subjects using a two-dimensional array.
//Calculate each student’s average grade and display their name along with their average grade.
//Task Breakdown:
//Create a one-dimensional array to store the names of 5 students.
//Create a two-dimensional array to store the grades of each student in 3 subjects.
//Calculate the average grade for each student.
//Display each student’s name along with their average grade.