public class UniversityManager {
  private Student[] studentList;
  private static int studentCount;

  public UniversityManager(){
    this.studentList = new Student[10];
    studentCount = 0;
  }

  public boolean addStudent(Student s) {
    if (studentCount < studentList.length) {
      studentList[studentCount] = s;
      studentCount++;
      return true;
    }
    return false;
  }

  public Student getStudentAtIndex(int index){
    if(index >=0 && index < studentCount){
      return studentList[index];
    }
    return null;
  }

  

  public Student findStudentByName(String Fullname){
    for(int i = 0 ; i < studentCount ; i++){
      if(studentList[i].getStudentFullname().equals(Fullname)){
        return studentList[i];
      }
    }
    return null;
  }

}
