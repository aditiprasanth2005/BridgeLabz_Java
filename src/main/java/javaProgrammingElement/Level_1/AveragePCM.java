package javaProgrammingElement.Level_1;
/* Question 2 - Sam's marks in Maths are 94, Physics are 95 and Chemistry are 96, each out of 100.
Find his average percentage mark in PCM.
- Input: None
- Output: Sam's average mark in PCM is ___
 * Hint: avg = (maths+physics+chemistry)/3;
 * Author: Aditi Prasanth
 * Date: 18/12/2026
*/
public class AveragePCM {
    public static void main (String[] args){
        //store Sam's math marks
        int maths = 94;
        //store Sam's physics marks
        int physics = 95;
        //store Sam's chemistry marks
        int chemistry = 96;
        //calculate Sam's average marks
        double avg = (maths+physics+chemistry)/3;
        //display the average marks
        System.out.print("Sam's average mark in PCM is " + avg);
    }
}
