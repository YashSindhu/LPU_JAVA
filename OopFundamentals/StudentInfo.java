package OopFundamentals;

public class StudentInfo {
    private String name;
    private int rollNumber;
    
    public StudentInfo(String name, int rollNumber) {
        this.name = name;
        this.rollNumber = rollNumber;
    }
    
    public String getName() {
        return name;
    }
    
    public int getRollNumber() {
        return rollNumber;
    }
}