/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gpacalc;


public class Course {
   private String CourseName;
    private int CreditHour;
    private String LetterGrade;
  public Course(String CourseName, int CreditHour, String LetterGrade){
      this.CourseName=CourseName;
      this.CreditHour=CreditHour;
      this.LetterGrade=LetterGrade;
  }
  public String getCourseName(){
      return CourseName;
  }
  public int getCreditHour(){
      return CreditHour;
  }
  public String getLetterGrade(){
      return LetterGrade;
  }
  public double getGradePoint(){
      switch(LetterGrade){
          case "A+":
          case "A":
              return 4.0;
          case "A-":
              return 3.75;
          case "B+":
              return 3.5;
          case "B":
              return 3.0;
          case "B-":
              return 2.75;
          case "C+":
              return 2.5;
          case "C":
              return 2.0;
          case "C-":
              return 1.75;
          case "D":
              return 1.0;
          default:
              return 0.0;
             
      }
      
  }
  public double getQualityPOints(){
      return CreditHour * getGradePoint();
  }
  @Override
  public String toString(){
      return CourseName +"(" +CreditHour +" cr) -" +LetterGrade;
  }   
}
