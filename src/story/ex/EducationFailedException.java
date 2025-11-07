package story.ex;

public class EducationFailedException extends Exception {
    @Override public String getMessage() {
        return "Education does not work on wild vetrogons";
    }
}
