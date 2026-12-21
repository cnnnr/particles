package dev.cnnnr;

import java.awt.Color;

/**
 * Hue rotation helpers: rotating a colour's hue preserves its saturation,
 * brightness, and alpha. Used when a user colour override lands on a
 * colour-over-life effect, so the fade's end colour follows the start
 * colour's new hue and the designed relationship survives the recolour.
 */
final class ColorShift
{
	private ColorShift()
	{
	}

	/**
	 * @param argb colour as ARGB
	 * @return the hue in degrees, 0-359 (0 for greys, which have no hue)
	 */
	static int hueDegrees(int argb)
	{
		int r = (argb >>> 16) & 0xFF;
		int g = (argb >>> 8) & 0xFF;
		int b = argb & 0xFF;
		return Math.round(Color.RGBtoHSB(r, g, b, null)[0] * 360f) % 360;
	}

	/**
	 * @param argb    colour as ARGB (alpha is the peak opacity)
	 * @param degrees hue rotation in degrees; any value, wraps at 360
	 * @return the shifted colour as ARGB, unchanged for whole turns
	 */
	static int shiftHue(int argb, int degrees)
	{
		int normalized = ((degrees % 360) + 360) % 360;
		if (normalized == 0)
		{
			return argb;
		}
		int alpha = (argb >>> 24) & 0xFF;
		int r = (argb >>> 16) & 0xFF;
		int g = (argb >>> 8) & 0xFF;
		int b = argb & 0xFF;
		float[] hsb = Color.RGBtoHSB(r, g, b, null);
		hsb[0] = (hsb[0] * 360f + normalized) % 360f / 360f;
		int rgb = Color.HSBtoRGB(hsb[0], hsb[1], hsb[2]);
		return (alpha << 24) | (rgb & 0x00FFFFFF);
	}
}
