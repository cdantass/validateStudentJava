package caua.model;

public class Student {

    private Long id;
    private String name;
    private StatusStudent statusStudent;

    public Student(Long id, String name, StatusStudent statusStudent){
        this.id = id;
        this.name = name;
        this.statusStudent = StatusStudent.UNENROLLED;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public StatusStudent getStatusStudent(){
        return statusStudent;
    }

    public void enroll(){
        if(!statusStudent.canEnroll()){
            throw new IllegalStateException("Student cannot be enrolled from status: "+ statusStudent);
        }
        this.statusStudent = StatusStudent.ENROLLED;
    }

    public void enunroll(){
        if (!statusStudent.canUnenroll()){
            throw new IllegalStateException("Student cannot be unenrolled from status: " + statusStudent);
        }
        this.statusStudent = StatusStudent.UNENROLLED;
    }

    public StatusStudent isEnrolled() {
        return this.statusStudent = StatusStudent.ENROLLED;
    }
}