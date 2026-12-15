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
private static final Duration MIN_NOTICE = Duration.ofHours(2);
private static final int LATE_CANCELLATION_LIMIT_MINUTES = 240;


<<<<<<< HEAD
    /** BR-06 (whole team, Day 2): true if the start is less than 4 hours away. */
    public boolean isLateCancellation(LocalDateTime now, LocalDateTime start) {
    	if (Duration.between(now, start).toMinutes()
    	        < LATE_CANCELLATION_LIMIT_MINUTES) {
   return true;
}
return false;
=======
  public boolean isLateCancellation(LocalDateTime now, LocalDateTime start) {

    if (Duration.between(now, start).toMinutes() < 240) {
        return true;
>>>>>>> main
    }

    return false;
}
 

    /** BR-05: a session lasts 30 to 120 minutes, both ends allowed. Error: INVALID_DURATION. */
    
    private static final int MINiMUM_DURATION = 30;
    private static final int MAXIMUM_DURATION = 120;
    
    public void validateDuration(int minutes) {

        if (minutes<MINiMUM_DURATION){
        	
            throw new RuleViolationException("INVALID_DURATION", "The session must be between 30 and 120 minutes");
          }

        if (minutes>MAXIMUM_DURATION){
            throw new RuleViolationException("INVALID_DURATION", "The session must be between 30 and 120 minutes");
       
         }
   }
    

    /** BR-04: the start must be at least 2 hours after now. Error: TOO_LATE. */
    public void checkNotice(LocalDateTime now, LocalDateTime start) {

    Duration notice = Duration.between(now, start);
   if (notice.compareTo(MIN_NOTICE) < 0) {
       throw new RuleViolationException("TOO_LATE", "Session must be booked at least 2 hours in advance.");
   }
        
    }

    
    private static final int MAX_WEEKLY_MINUTES = 300;

    /** BR-03: booked + new must be 300 minutes or less. */
    public void checkWeeklyLimit(int bookedMinutes, int newMinutes) {

        if (bookedMinutes < 0 || newMinutes < 0) {
            throw new IllegalArgumentException(
                "Minutes cannot be negative"
            );
        }

        if (bookedMinutes + newMinutes > MAX_WEEKLY_MINUTES) {
            throw new RuleViolationException(
                "WEEKLY_LIMIT_EXCEEDED",
                "Weekly limit exceeded"
            );
        }
    }
    /** BR-02: the subject must be in the tutor's verified subjects (case ignored). Error: TUTOR_NOT_VERIFIED. */
    public void checkTutorVerified(Set<String> verifiedSubjects, String subject) {
        // stub
    }

    /** BR-01: the new session must not overlap a confirmed session. Error: SESSION_CONFLICT. */
    public void checkNoOverlap(List<Slot> confirmed, LocalDateTime newStart, LocalDateTime newEnd) {
        // stub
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
