import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class StudentPortalTest {

    @Test
    public void testStudentDetails() {
        assertDoesNotThrow(() -> StudentPortal.getStudentDetails());
    }
}