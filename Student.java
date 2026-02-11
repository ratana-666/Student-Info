public class Student {
  private String studentFullname;
  private int studentId;
  private int age;
  private String phoneNumber;
  private Major major;

  private static int idCount = 0;

  public Student(String studentFullname, int age , String phonenumber, Major major){
    this.studentId = idCount++;
    this.studentFullname = studentFullname;
    this.age =  age;
    this.phoneNumber = phonenumber;
    this.major = major;
  }
  
  public void setStudentName(String studentFullname){
    if(!studentFullname.equals(studentFullname)){
      this.studentFullname = studentFullname;
    }
  }

  public int getAge() {
    return age;
  }

  public int getStudentId() {
    return studentId;
  }

  public String getStudentFullname() {
    return studentFullname;
  }

  public static int getIdCount() {
    return idCount;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public Major getMajor() {
    return major;
  }

}

