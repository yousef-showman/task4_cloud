package Tests;

import Services.MainScrubber;
import Services.DigitScrubber;
import Services.EmailScrubber;
import Models.ScrubMode;
import org.junit.Test;
import static org.junit.Assert.*;

public class MainScrubberTest {
    MainScrubber scrubber = new MainScrubber(new DigitScrubber(), new EmailScrubber());

    @Test
    public void testOnlyDigits() {
        assertEquals("Call me XXX", scrubber.scrub("Call me 123", ScrubMode.ONLY_DIGITS));
    }

    @Test
    public void testOnlyEmails() {
        assertEquals("My email is [EMAIL_HIDDEN]", scrubber.scrub("My email is test@gmail.com", ScrubMode.ONLY_EMAILS));
    }

    @Test
    public void testFullScrubbing() {
        assertEquals("Call XXX and email [EMAIL_HIDDEN]", scrubber.scrub("Call 123 and email test@gmail.com", ScrubMode.FULL_SCRUBBING));
    }

    @Test
    public void testNullReturnsNull() {
        assertNull(scrubber.scrub(null, ScrubMode.ONLY_DIGITS));
    }

    @Test
    public void testBlankReturnsNull() {
        assertNull(scrubber.scrub("   ", ScrubMode.ONLY_DIGITS));
    }

    @Test
    public void testOnlyDigitsKeepsPrice() {
        assertEquals("Price 100$", scrubber.scrub("Price 100$", ScrubMode.ONLY_DIGITS));
    }

    @Test
    public void testFullScrubbingNoMatch() {
        assertEquals("Hello world", scrubber.scrub("Hello world", ScrubMode.FULL_SCRUBBING));
    }
}