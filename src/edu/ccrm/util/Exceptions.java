package edu.ccrm.util;

public class Exceptions {
    public static class DuplicateEnrollmentException extends RuntimeException { public DuplicateEnrollmentException(String m){ super(m);} }
    public static class MaxCreditLimitExceededException extends Exception { public MaxCreditLimitExceededException(String m){ super(m);} }
}
