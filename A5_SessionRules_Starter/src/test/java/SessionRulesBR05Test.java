import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class SessionRulesBR05Test {

	@Test
	void duration29Minutes_isRejected() {
	SessionRules rules = new SessionRules();
	RuleViolationException error = assertThrows(RuleViolationException.class,
	() -> rules.validateDuration(29));
	
	assertEquals("INVALID_DURATION", error.getCode());
	
	}
	@Test

	void duration30Minutes_isAccepted() {

	    SessionRules rules = new SessionRules();

	    assertDoesNotThrow(() -> rules.validateDuration(30));

	}

	@Test

	void duration120Minutes_isAccepted() {

	    SessionRules rules = new SessionRules();

	    assertDoesNotThrow(() -> rules.validateDuration(120));

	}

	@Test
	void duration121Minutes_isRejected() {
	SessionRules rules = new SessionRules();
	RuleViolationException error = assertThrows(RuleViolationException.class,
	() -> rules.validateDuration(121));
	
	assertEquals("INVALID_DURATION", error.getCode());
	
	}
	
	 
	
}
