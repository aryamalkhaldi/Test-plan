//import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

//import org.junit.Test;

public class SessionRuleBR04Aryam {

	@Test
	public void test() {
		
	}
	@Test
	public void noticeOf1h59m_isTooLate() {
	    SessionRules rules = new SessionRules();
	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.minusMinutes(119);
	    RuleViolationException error = assertThrows(RuleViolationException.class,
	            () -> rules.checkNotice(now, start));
	    assertEquals("TOO_LATE", error.getCode());
	}
	@Test
	public void noticeOfExactly2h_isAccepted() {
	    SessionRules rules = new SessionRules();
	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.minusMinutes(120);

	    assertDoesNotThrow(() -> rules.checkNotice(now, start));
	}
	@Test
	public void noticeOf3h_isAccepted() {
	    SessionRules rules = new SessionRules();
	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.minusHours(3);
	    assertDoesNotThrow(() -> rules.checkNotice(now, start));

	}
	@Test
	public void startInThePast_isTooLate() {
	    SessionRules rules = new SessionRules();
	    LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	    LocalDateTime now = start.plusMinutes(30);
	    RuleViolationException error = assertThrows(RuleViolationException.class, ()-> rules.checkNotice(now, start));
	    assertEquals("TOO_LATE", error.getCode());
	}
	
}
