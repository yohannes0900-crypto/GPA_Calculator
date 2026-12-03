
package gpacalc;

import java.util.ArrayList;


public class GPACalculation {
  private ArrayList<Course> courses;
  
  public GPACalculation(){
      courses=new ArrayList<>();
  }
  public void addCourse(Course course){
      courses.add(course);
  }
  public void removeCourse(Course course){
      courses.remove(course);
  }
  public ArrayList<Course> getCourses(){
      return courses;
  }
  public int getTotalCredits(){
      int totalCredits=0;
      for(Course c : courses){
          totalCredits +=c.getCreditHour();
      }
      return totalCredits;
  }
  public double Clacul(){
      int totalCredits=getTotalCredits();
      if(totalCredits==0){
          return 0.0;
      }
      double totalQualityPoints=0.0;
      for(Course c :courses){
          totalQualityPoints +=c.getQualityPOints();
      }
      return totalQualityPoints / totalCredits;
  }
    
}
