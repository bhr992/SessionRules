import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

public class SessionRulesTestBR05 {

	@Test
	void duration29Minutes_isRejected() {
	    SessionRules rules = new SessionRules();
	    RuleViolationException error = assertThrows(RuleViolationException.class,
	            () -> rules.validateDuration(29));
	    assertEquals("INVALID_DURATION", error.getCode());
	}
	
	@Test
	void duration121Minutes_isRejected() {
	    SessionRules rules = new SessionRules();
	    RuleViolationException error = assertThrows(RuleViolationException.class,
	            () -> rules.validateDuration(121));
	    assertEquals("INVALID_DURATION", error.getCode());
	}
}
