import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.*;

public class SessionRulesBR01Test {
	@Test
	void sessionInsideExistingSession_isRejected() {
	SessionRules rules = new SessionRules();
	LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	LocalDateTime end = start.plusHours(1);
	List<SessionRules.Slot> confirmed = Arrays.asList(new SessionRules.Slot(start, end));
	RuleViolationException error = assertThrows(RuleViolationException.class,
	() -> rules.checkNoOverlap(confirmed,
	start.plusMinutes(10), end.minusMinutes(10)));
	assertEquals("SESSION_CONFLICT", error.getCode());
	}
	
	void sessionEndingExactlyAtExistingStart_isAccepted() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    assertDoesNotThrow(() ->
	        rules.checkNoOverlap(confirmed,
	            start.minusHours(1), start));
	}
}
