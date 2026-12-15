import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class SessionRulesBr03Test {

    @Test
    void totalOf301Minutes_isRejected() {

        // Arrange
        SessionRules rules = new SessionRules();

        // Act
        RuleViolationException error =
            assertThrows(RuleViolationException.class,
                () -> rules.checkWeeklyLimit(181, 120));

        // Assert
        assertEquals("WEEKLY_LIMIT_EXCEEDED", error.getCode());
    }
}