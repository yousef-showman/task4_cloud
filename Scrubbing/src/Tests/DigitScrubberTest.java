package Tests;

import Services.DigitScrubber;
import org.junit.Test;
import static org.junit.Assert.*;

public class DigitScrubberTest {
    DigitScrubber scrubber = new DigitScrubber();

    @Test
    public void testNormalDigits() {
        assertEquals("Call me XXX", scrubber.scrub("Call me 123"));
    }

    @Test
    public void testPriceNotScrubbed() {
        assertEquals("Price 100$", scrubber.scrub("Price 100$"));
    }

    @Test
    public void testMixed() {
        assertEquals("Pay 50$ and call XXX", scrubber.scrub("Pay 50$ and call 123"));
    }

    @Test
    public void testSingleDigit() {
        assertEquals("X", scrubber.scrub("5"));
    }

    @Test(expected = NullPointerException.class)
    public void testNull() {
        scrubber.scrub(null);
    }

    @Test(expected = IllegalArgumentException.class)
    public void testBlank() {
        scrubber.scrub("   ");
    }
}
