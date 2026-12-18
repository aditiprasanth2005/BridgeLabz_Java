package javaProgrammingElement.Level_1;
/* Question 7 - Write a program to calculate the volume of Earth
 in cubic kilometres (km^3) and cubic miles (miles^3).
- Input: None
- Output:
  - The volume of earth in cubic kilometers is ____
  - The volume of earth in cubic miles is ____
 * Hint: volumeKm = (3/4) * radiusOfEarthKm * (Math.pow(pi, 3))
         volumeMiles = volumeKm / Math.pow(1.6, 3)
 * Author: Aditi Prasanth
 * Date: 18/12/2026
 */
public class VolumeOfEarth {
    public static void main(String[] args) {
        //declare and initialize radius of Earth in km
        double radiusOfEarthKm = 6378;
        //declare and initialize value of pi
        double pi = 3.14159 ;
        // calculate volume in km
        double volumeKm = (4.0/3.0) * pi * (Math.pow(radiusOfEarthKm , 3));
        // Convert volume from cubic kilometres to cubic miles
        double volumeMiles = volumeKm / Math.pow(1.6, 3);
        //display results
        System.out.println("The volume of earth in cubic kilometers is " + volumeKm);
        System.out.println("The volume of earth in cubic miles is " + volumeMiles);
    }
}
