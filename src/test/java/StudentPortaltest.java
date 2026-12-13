import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class StudentPortalTest {

    @Test
    public void testStudentDetails() {
        assertEquals("Tharini - 25124064 - Computer Science",
                StudentPortal.getStudentDetails());
    }

    @Test
    public void testStudentDetailsNotEmpty() {
        assertEquals(false,
                StudentPortal.getStudentDetails().isEmpty());
    }
}