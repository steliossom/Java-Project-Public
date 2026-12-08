import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GraderTest {

    private final Grader grader = new Grader();

    @Test
    void testDetermineLetterGrade_ValidGrades() {
        assertEquals('F', grader.determineLetterGrade(59), "Grade should be 'F' for 59");
        assertEquals('D', grader.determineLetterGrade(60), "Grade should be 'D' for 60");
        assertEquals('D', grader.determineLetterGrade(69), "Grade should be 'D' for 69");
        assertEquals('C', grader.determineLetterGrade(70), "Grade should be 'C' for 70");
        assertEquals('C', grader.determineLetterGrade(79), "Grade should be 'C' for 79");
        assertEquals('B', grader.determineLetterGrade(80), "Grade should be 'B' for 80");
        assertEquals('B', grader.determineLetterGrade(89), "Grade should be 'B' for 89");
        assertEquals('A', grader.determineLetterGrade(90), "Grade should be 'A' for 90");
        assertEquals('A', grader.determineLetterGrade(100), "Grade should be 'A' for 100");
    }

    @Test
    void testDetermineLetterGrade_NegativeGrade() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            grader.determineLetterGrade(-1);
        });
        assertEquals("Number grade cannot be negative", exception.getMessage());
    }

    @Test
    void testDetermineLetterGrade_OverOneHundred() {
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            grader.determineLetterGrade(101);
        });
        assertEquals("Number grade cannot be over one hundred", exception.getMessage());
    }

    //test
    @Test
    void testDetermineLetterGrade_BoundaryConditions() {
        assertEquals('F', grader.determineLetterGrade(0), "Grade should be 'F' for 0");
        assertEquals('F', grader.determineLetterGrade(59), "Grade should be 'F' for 59");
        assertEquals('D', grader.determineLetterGrade(60), "Grade should be 'D' for 60");
        assertEquals('C', grader.determineLetterGrade(70), "Grade should be 'C' for 70");
        assertEquals('B', grader.determineLetterGrade(80), "Grade should be 'B' for 80");
        assertEquals('A', grader.determineLetterGrade(100), "Grade should be 'A' for 100");
    }
}
