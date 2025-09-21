package edu.ccrm.domain;

public final class CourseCode {
    private final String code;

    public CourseCode(String code) {
        if (code == null || code.isBlank()) throw new IllegalArgumentException("Invalid course code");
        this.code = code.trim().toUpperCase();
    }

    public String get() { return code; }
    @Override public String toString() { return code; }
    @Override public boolean equals(Object o) {
        return (o instanceof CourseCode) && ((CourseCode)o).code.equals(code);
    }
    @Override public int hashCode() { return code.hashCode(); }
}
