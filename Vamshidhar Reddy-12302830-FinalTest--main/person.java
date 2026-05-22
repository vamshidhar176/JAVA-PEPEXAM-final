protected int id;
protected String fullName;
protected String contactNo;

public Person(int id, String fullName, String contactNo) {
    this.id = id;
    this.fullName = fullName;
    this.contactNo = contactNo;
}

public abstract void displayDetails();

public void showBasicInfo() {
    System.out.println("ID : " + id);
    System.out.println("Name : " + fullName);
    System.out.println("Phone : " + contactNo);
}