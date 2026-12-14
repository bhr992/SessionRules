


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
	           // Arrange
	           SessionRules rules = new SessionRules();
	           LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	           LocalDateTime now = start.minusHours(2);
	           // Act & Assert
	           assertDoesNotThrow(() -> rules.checkNotice(now, start));
	       }
	       @Test
	       void noticeOf3h_isAccepted() {
	           // Arrange
	           SessionRules rules = new SessionRules();
	           LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	           LocalDateTime now = start.minusHours(3);
	           // Act & Assert
	           assertDoesNotThrow(() -> rules.checkNotice(now, start));
	       }
	       @Test
	       void startInThePast_isTooLate() {
	           // Arrange
	           SessionRules rules = new SessionRules();
	           LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
	           LocalDateTime now = start.plusMinutes(15);
	           // Act & Assert
	           RuleViolationException error = assertThrows(RuleViolationException.class,
	                   () -> rules.checkNotice(now, start));
	           assertEquals("TOO_LATE", error.getCode());
	       }	       
	       
	       
	       
	       
	       
	       
	   }
		
	
	
	
	

