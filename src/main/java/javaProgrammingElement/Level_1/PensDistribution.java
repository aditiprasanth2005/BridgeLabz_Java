package javaProgrammingElement.Level_1;
/* Question 5 - Divide 14 pens equally among 3 students.
Find how many pens each student receives and how many pens remain undistributed.
- Input: None
- Output: The Pen Per Student is ___ and the remaining pens not distributed are ___
 * Hint: perStudentPens = totalPens / noOfStudents
         remainingPens = totalPens % noOfStudents
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
public class PensDistribution {
    public static void main (String[] args){
        //declare and initialize total pens
        int totalPens = 14;
        //declare and initialize no of students
        int noOfStudents = 3;
        // calculate pen per student
        int perStudentPens = totalPens / noOfStudents;
        // calculate remaining pens
        int remainingPens = totalPens % noOfStudents;
        // display results
        System.out.println("The Pen Per Student is " + perStudentPens + " and the remaining pens not distributed are " + remainingPens);
    }
}
