public class Main {
  public static void main(String[] args) {
    UniversityManager manager = new UniversityManager();

    Department CS = new Department("Computer Scince", "012345678", "street 201 phnhom penh");
    Major SE = new Major("Software Engineer", "234567890", "202", CS);

    // Department TN = new Department("Telecom and Networking", "987654321", "street 202 Phnom Penh");
    // Major TE = new Major ("Telecom" , "14785269" , "201" , TN );

    Staff staff1 = new Staff("DontKnow", "Hi@123");
 

    Student s1 = new Student("Alice", 20, "012345678", SE );
    Student s2 = new Student("Panha", 23, "012345679", SE );


    staff1.enrollStudent(manager, s1, "Hi@123");
    staff1.enrollStudent(manager, s2, "Hi@123");

    System.err.println("Total students : " + Student.getIdCount());

    staff1.viewStudent(s2, "Hi@123");
  }
}
