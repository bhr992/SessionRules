


	import org.junit.jupiter.api.Test;
	import java.time.LocalDateTime;
	import static org.junit.jupiter.api.Assertions.*;
	class sessionRulesBr04Test {
	   @Test
	   void noticeOf1h59m_isTooLate() {
	       
	       SessionRules rules = new SessionRules();
	       LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	       LocalDateTime now = start.minusMinutes(119);
	       
	       RuleViolationException error = assertThrows(RuleViolationException.class,
	               () -> rules.checkNotice(now, start));
	       assertEquals("TOO_LATE", error.getCode());
	   }
	       @Test
	       void noticeOfExactly2h_isAccepted() {
	           
	           SessionRules rules = new SessionRules();
	           LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	           LocalDateTime now = start.minusHours(2);
	          
	           assertDoesNotThrow(() -> rules.checkNotice(now, start));
	       }
	       @Test
	       void noticeOf3h_isAccepted() {
	           
	           SessionRules rules = new SessionRules();
	           LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	           LocalDateTime now = start.minusHours(3);
	           
	           assertDoesNotThrow(() -> rules.checkNotice(now, start));
	       }
	       @Test
	       void startInThePast_isTooLate() {
	           
	           SessionRules rules = new SessionRules();
	           LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	           LocalDateTime now = start.plusMinutes(15);
	         
	           RuleViolationException error = assertThrows(RuleViolationException.class,
	                   () -> rules.checkNotice(now, start));
	           assertEquals("TOO_LATE", error.getCode());
	       }	       
	       
	       
	       
	       
	       
	       
	   }
		
	
	
	
	

