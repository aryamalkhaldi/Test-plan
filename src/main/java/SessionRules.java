import java.time.Duration;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.time.Duration;
/**
 * A5 Session Rules. Every method is an empty stub.
 * Do not write code here until a failing test asks for it (red, green, refactor).
 * Only the owner of a rule changes that rule's method.
 */
public class SessionRules {

    private static final Duration LATE_CANCEL_WINDOW = Duration.ofHours(4);
    
    /** BR-06 (whole team, Day 2): true if the start is less than 4 hours away. */
   public boolean isLateCancellation(LocalDateTime now, LocalDateTime start) {
    return Duration.between(now, start)
            .compareTo(LATE_CANCEL_WINDOW) < 0;
}
        
}

    /** BR-05: a session lasts 30 to 120 minutes, both ends allowed. Error: INVALID_DURATION. */
    public void validateDuration(int minutes) {
        // stub
    }

   
    private static final int min_minutes=30; 
    private static final int max_minutes=120; 
        /** BR-05: a session lasts 30 to 120 minutes, both ends allowed. Error: INVALID_DURATION. */
        public void validateDuration(int minutes) {
        	if(minutes<min_minutes||minutes>max_minutes) {
        	throw new RuleViolationException("INVALID_DURATION","must be 30 to 120 minutes");
        	}
        }
    /** BR-04: the start must be at least 2 hours after now. Error: TOO_LATE. */
    public void checkNotice(LocalDateTime now, LocalDateTime start) {
    	    if (Duration.between(now, start).compareTo(Duration.ofHours(2)) < 0) {
    	        throw new RuleViolationException("TOO_LATE", "Notice is too short");
    	    }
    	} 
    

    /** BR-03: booked + new must be 300 minutes or less. Error: WEEKLY_LIMIT_EXCEEDED. */
    public void checkWeeklyLimit(int bookedMinutes, int newMinutes) {

        int total = bookedMinutes+newMinutes;
        if (total > 300){
            throw new RuleViolationException("WEEKLY_LIMIT_EXCEEDED", "Weekly Limit Exceeded");
        }
    }

    /** BR-02: the subject must be in the tutor's verified subjects (case ignored). Error: TUTOR_NOT_VERIFIED. */
    public void checkTutorVerified(Set<String> verifiedSubjects, String subject) {
    if (subject.isEmpty()) {
        throw new IllegalArgumentException("Subject cannot be empty.");
    }
    for (String verifiedSubject : verifiedSubjects) {
        if (verifiedSubject.equalsIgnoreCase(subject)) {
            return;
        }
    }
    throw new RuleViolationException("TUTOR_NOT_VERIFIED", "Tutor is not verified for this subject.");
}
    

    /** BR-01: the new session must not overlap a confirmed session. Error: SESSION_CONFLICT. */
    public void checkNoOverlap(List<Slot> confirmed, LocalDateTime newStart, LocalDateTime newEnd) {
        
        if (!newEnd.isAfter(newStart)) {
            throw new IllegalArgumentException(
                "End time must be after start time.");
        }

        for (Slot slot : confirmed) {
            if (newStart.isBefore(slot.end()) &&
                newEnd.isAfter(slot.start())) {

                throw new RuleViolationException(
                    "SESSION_CONFLICT",
                    "The new session overlaps a confirmed session.");
            }
        }

    }
    

    /** A confirmed session's time slot (used by BR-01). Already finished: do not change. */
    public static final class Slot {
        private final LocalDateTime start;
        private final LocalDateTime end;

        public Slot(LocalDateTime start, LocalDateTime end) {
            this.start = start;
            this.end = end;
        }

        public LocalDateTime start() {
            return start;
        }

        public LocalDateTime end() {
            return end;
        }
    }
}
