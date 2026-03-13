package model;

public class Issue {

    private String isbn;
    private String studentId;

    public Issue(String isbn,String studentId){

        this.isbn = isbn;
        this.studentId = studentId;
    }

    public String getIsbn(){
        return isbn;
    }

    public String getStudentId(){
        return studentId;
    }
}