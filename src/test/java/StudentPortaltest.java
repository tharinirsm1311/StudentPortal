
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class StudentPortalTest {

    @Test
    public void testStudentDetails() {
        assertDoesNotThrow(() -> StudentPortal.getStudentDetails());
    }
}