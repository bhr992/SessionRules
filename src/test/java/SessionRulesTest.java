import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class SessionRulesTest {

    @Test
    void cancelThreeHoursBeforeStart_isLate() {
        // Arrange
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusHours(3);

        // Act
        boolean result = rules.isLateCancellation(now, start);

        // Assert
        assertTrue(result, "Cancelling 3 hours before start should be late");
    }

    @Test
    void cancelFiveHoursBeforeStart_isNotLate() {
        // Arrange
        SessionRules rules = new SessionRules();
        LocalDateTime start = LocalDateTime.of(2026, 12, 16, 16, 0);
        LocalDateTime now = start.minusHours(5);

        // Act
        boolean result = rules.isLateCancellation(now, start);

        // Assert
        assertFalse(result);
    }
}
