package Tests;

import Services.EmailScrubber;
import org.junit.Test;
import static org.junit.Assert.*;

public class EmailScrubberTest {
    EmailScrubber scrubber = new EmailScrubber();

    @Test
    public void testSingleEmail() {
        String input = "My email is test@gmail.com";
        String expected = "My email is [EMAIL_HIDDEN]";
        assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testMultipleEmails() {
        String input = "a@gmail.com and b@yahoo.com";
        String expected = "[EMAIL_HIDDEN] and [EMAIL_HIDDEN]";
        assertEquals(expected, scrubber.scrub(input));
    }

    @Test
    public void testNoEmail() {
        String input = "Hello world";
        assertEquals(input, scrubber.scrub(input));
    }

    @Test(expected = NullPointerException.class)
    public void testNull() {
        scrubber.scrub(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBlank() {
        scrubber.scrub(" ");
    }
}