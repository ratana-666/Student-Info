public class Staff {
  private String Stafffullname;
  private int id;
  private String password;

  private static int staffIdCount = 0;

  public Staff (String Fullname, String password){
    this.Stafffullname = Fullname;
    this.password = password;
    id = staffIdCount++;
  }

  private boolean anthenticate(String inputPassword){
    return password.equals(inputPassword);
  }

  public void enrollStudent(UniversityManager manager, Student student, String password){
    if(!anthenticate(password)){
      System.err.println("anthentication failed!!");
      return;
    }

    if(manager.addStudent(student)){
      System.err.println(Stafffullname + " Enroll student name " + student.getStudentFullname());
    }else{
      System.err.println("Enrollment failed");
    }
  }

  public void viewStudent(Student student, String password){
    if(!anthenticate(password)){
      System.err.println("anthentication failed");
      return;
    }

    System.out.println("ID: " + student.getStudentId());
    System.out.println("Name: " + student.getStudentFullname());
    System.out.println("Age: " + student.getAge());
    System.out.println("Major: " + student.getMajor().getMajorName());

  }

  public String getStafffullname() {
    return Stafffullname;
  }

  public int getId() {
    return id;
  }

}
