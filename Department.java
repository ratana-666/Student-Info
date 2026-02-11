public class Department {
  private String departmentName;
  private String phoneNumber;
  private String address;

  public Department(String departmentName, String phoneNumber, String address){
    this.departmentName = departmentName;
    this.phoneNumber = phoneNumber;
    this.address =  address;
  }

  public String getAddress() {
    return address;
  }

  public String getDepartmentName() {
    return departmentName;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

}
