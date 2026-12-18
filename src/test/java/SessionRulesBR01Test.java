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
	@Test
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
	@Test
	void endBeforeStart_throwsIllegalArgument() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    LocalDateTime newStart = end.plusHours(2);
	    LocalDateTime newEnd = end.plusHours(1);

	    assertThrows(IllegalArgumentException.class,
	        () -> rules.checkNoOverlap(confirmed,
	            newStart, newEnd));
	}
	@Test
	void sessionStartingExactlyAtExistingEnd_isAccepted() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    assertDoesNotThrow(() ->
	        rules.checkNoOverlap(confirmed,
	            end, end.plusHours(1)));
	}
	
	@Test
	void sessionEndingJustAfterExistingStart_isRejected() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    RuleViolationException error =
	        assertThrows(RuleViolationException.class,
	            () -> rules.checkNoOverlap(confirmed,
	                start.minusHours(1), start.plusMinutes(1)));

	    assertEquals("SESSION_CONFLICT", error.getCode());
	}
	
	
	@Test
	void sessionStartingJustBeforeExistingEnd_isRejected() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    RuleViolationException error =
	        assertThrows(RuleViolationException.class,
	            () -> rules.checkNoOverlap(confirmed,
	                end.minusMinutes(1), end.plusHours(1)));

	    assertEquals("SESSION_CONFLICT", error.getCode());
	}
	
	
	@Test
	void endEqualsStart_throwsIllegalArgument() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    LocalDateTime newStart = end.plusHours(1);
	    LocalDateTime newEnd = newStart;

	    assertThrows(IllegalArgumentException.class,
	        () -> rules.checkNoOverlap(confirmed,
	            newStart, newEnd));
	}
	
	@Test
	void validSessionWithoutOverlap_isAccepted() {
	    SessionRules rules = new SessionRules();

	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 10, 0);
	    LocalDateTime end = start.plusHours(1);

	    List<SessionRules.Slot> confirmed =
	        Arrays.asList(new SessionRules.Slot(start, end));

	    assertDoesNotThrow(() ->
	        rules.checkNoOverlap(confirmed,
	            end.plusHours(1), end.plusHours(2)));
	}
}
