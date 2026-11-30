package model;

public class Student {
    private String rollNo;
    private String fullName;
    private String branch;
    private int semester;

    public Student(String rollNo, String fullName, String branch, int semester) {
        this.rollNo = rollNo;
        this.fullName = fullName;
        this.branch = branch;
        this.semester = semester;
    }

    public String getRollNo() { return rollNo; }
    public void setRollNo(String rollNo) { this.rollNo = rollNo; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    @Override
    public String toString() {
        return String.format("Roll No: %s | Name: %s | Branch: %s | Sem: %d",
                rollNo, fullName, branch, semester);
    }
}