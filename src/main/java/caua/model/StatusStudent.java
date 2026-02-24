package caua.model;

public enum StatusStudent {
    ENROLLED,
    UNENROLLED,
    SUSPENDED;

    public boolean canEnroll(){
        return this == UNENROLLED;
    }

    public boolean canUnenroll(){
        return this == ENROLLED;
    }
}
