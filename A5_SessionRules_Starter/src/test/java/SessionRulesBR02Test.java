import java.util.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class SessionRulesBR02Test {
	@Test
	void unverifiedSubject_isRejected() {
	    SessionRules rules = new SessionRules();
	    Set<String> verified = new HashSet<>(Arrays.asList("Java"));

	    RuleViolationException error = assertThrows(
	        RuleViolationException.class,
	        () -> rules.checkTutorVerified(verified, "Discrete")
	    );

	    assertEquals("TUTOR_NOT_VERIFIED", error.getCode());
	}
	@Test
	void verifiedSubject_isAccepted() {
	    SessionRules rules = new SessionRules();
	    Set<String> verified = new HashSet<>(Arrays.asList("Java"));


        rules.checkTutorVerified(verified, "Java");
	}
	@Test
	void subjectMatch_ignoresCase() {
	    SessionRules rules = new SessionRules();
	    Set<String> verified = new HashSet<>(Arrays.asList("Discrete"));

	    rules.checkTutorVerified(verified, "DISCRETE");
	}
	
	@Test
	void emptySubject_throwsIllegalArgument() {
	    SessionRules rules = new SessionRules();
	    Set<String> verified = new HashSet<>(Arrays.asList("Calculus"));

	    try {
	        rules.checkTutorVerified(verified, "");
	        fail("An empty subject should throw IllegalArgumentException");
	    } catch (IllegalArgumentException expected) {
	    }
	}
}
