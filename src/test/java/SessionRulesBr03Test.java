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
    @Test
    void totalOf300Minutes_isAccepted() {
        SessionRules rules = new SessionRules();

        assertDoesNotThrow(
            () -> rules.checkWeeklyLimit(240, 60));
    }

    @Test
    void negativeBookedMinutes_isRejected() {
        SessionRules rules = new SessionRules();

        assertThrows(IllegalArgumentException.class,
            () -> rules.checkWeeklyLimit(-1, 60));
    }

    @Test
    void negativeNewMinutes_isRejected() {
        SessionRules rules = new SessionRules();

        assertThrows(IllegalArgumentException.class,
            () -> rules.checkWeeklyLimit(60, -1));
    }

    @Test
    void zeroBookedMinutes_isAccepted() {
        SessionRules rules = new SessionRules();

        assertDoesNotThrow(
            () -> rules.checkWeeklyLimit(0, 60));
    }

    @Test
    void zeroNewMinutes_isAccepted() {
        SessionRules rules = new SessionRules();

        assertDoesNotThrow(
            () -> rules.checkWeeklyLimit(60, 0));
    }
}