public class Major { 
  private String majorName;
  private String phoneNumber;
  private String officeRoom;
  private Department department;

  public Major(String majorName, String phoneNumber, String officeRoom ,Department department){
    this.majorName = majorName;
    this.phoneNumber = phoneNumber;
    this.officeRoom = officeRoom;
    this.department = department;
  }

  public Department getDepartment() {
    return department;
  }

  public String getMajorName() {
    return majorName;
  }

  public String getOfficeRoom() {
    return officeRoom;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

}
