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
	
}
