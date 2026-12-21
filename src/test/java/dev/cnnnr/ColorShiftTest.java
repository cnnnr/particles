package dev.cnnnr;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

/**
 * A global particle colour shift rotates every preset's hue around the
 * colour wheel while preserving saturation, brightness, and alpha, so
 * effects keep their designed look in a different colour.
 */
public class ColorShiftTest
{
	@Test
	public void zeroShiftIsIdentity()
	{
		int argb = 0x96FF981F;
		assertEquals(argb, ColorShift.shiftHue(argb, 0));
	}

	@Test
	public void fullTurnIsIdentity()
	{
		int argb = 0xFF3366CC;
		assertEquals(argb, ColorShift.shiftHue(argb, 360));
		assertEquals(argb, ColorShift.shiftHue(argb, -360));
	}

	@Test
	public void redShiftedBy120BecomesGreen()
	{
		assertEquals(0xFF00FF00, ColorShift.shiftHue(0xFFFF0000, 120));
	}

	@Test
	public void redShiftedBy180BecomesCyan()
	{
		assertEquals(0xFF00FFFF, ColorShift.shiftHue(0xFFFF0000, 180));
	}

	@Test
	public void alphaIsPreserved()
	{
		int shifted = ColorShift.shiftHue(0x96FF981F, 90);
		assertEquals(0x96, (shifted >>> 24) & 0xFF);
	}

	@Test
	public void greyIsUnchangedByAnyShift()
	{
		int grey = 0xFF808080;
		assertEquals(grey, ColorShift.shiftHue(grey, 137));
	}
}
