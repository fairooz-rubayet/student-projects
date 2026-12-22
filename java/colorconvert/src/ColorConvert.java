/** Color conversions: RGB <-> hex <-> HSL, plus WCAG luminance/contrast. */
public class ColorConvert {

    public record Rgb(int r, int g, int b) {
        public Rgb {
            if (r < 0 || r > 255 || g < 0 || g > 255 || b < 0 || b > 255) {
                throw new IllegalArgumentException("channels must be in 0..255");
            }
        }
    }

    public record Hsl(double hue, double saturation, double lightness) {
        public Hsl {
            if (hue < 0 || hue >= 360 || saturation < 0 || saturation > 1 || lightness < 0 || lightness > 1) {
                throw new IllegalArgumentException("HSL out of range (h 0..360, s/l 0..1)");
            }
        }
    }

    public static Rgb fromHex(String hex) {
        if (hex == null) throw new IllegalArgumentException("hex required");
        String h = hex.startsWith("#") ? hex.substring(1) : hex;
        if (h.length() == 3) {
            h = "" + h.charAt(0) + h.charAt(0) + h.charAt(1) + h.charAt(1) + h.charAt(2) + h.charAt(2);
        }
        if (h.length() != 6) throw new IllegalArgumentException("expected #RRGGBB or #RGB: " + hex);
        try {
            return new Rgb(Integer.parseInt(h.substring(0, 2), 16),
                           Integer.parseInt(h.substring(2, 4), 16),
                           Integer.parseInt(h.substring(4, 6), 16));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("invalid hex color: " + hex);
        }
    }

    public static String toHex(Rgb c) {
        return String.format("#%02X%02X%02X", c.r(), c.g(), c.b());
    }

    public static Hsl rgbToHsl(Rgb c) {
        double r = c.r() / 255.0, g = c.g() / 255.0, b = c.b() / 255.0;
        double max = Math.max(r, Math.max(g, b)), min = Math.min(r, Math.min(g, b));
        double l = (max + min) / 2;
        if (max == min) return new Hsl(0, 0, l);
        double d = max - min;
        double s = l > 0.5 ? d / (2 - max - min) : d / (max + min);
        double h;
        if (max == r) h = ((g - b) / d + (g < b ? 6 : 0)) * 60;
        else if (max == g) h = ((b - r) / d + 2) * 60;
        else h = ((r - g) / d + 4) * 60;
        return new Hsl(h, s, l);
    }

    public static Rgb hslToRgb(Hsl hsl) {
        double c = (1 - Math.abs(2 * hsl.lightness() - 1)) * hsl.saturation();
        double x = c * (1 - Math.abs(hsl.hue() / 60.0 % 2 - 1));
        double m = hsl.lightness() - c / 2;
        double r, g, b;
        switch ((int) (hsl.hue() / 60)) {
            case 0 -> { r = c; g = x; b = 0; }
            case 1 -> { r = x; g = c; b = 0; }
            case 2 -> { r = 0; g = c; b = x; }
            case 3 -> { r = 0; g = x; b = c; }
            case 4 -> { r = x; g = 0; b = c; }
            default -> { r = c; g = 0; b = x; }
        }
        return new Rgb(round(r + m), round(g + m), round(b + m));
    }

    private static int round(double v) { return (int) Math.round(v * 255.0); }

    /** WCAG 2.x relative luminance. */
    public static double relativeLuminance(Rgb c) {
        return 0.2126 * linear(c.r()) + 0.7152 * linear(c.g()) + 0.0722 * linear(c.b());
    }

    private static double linear(int channel) {
        double v = channel / 255.0;
        return v <= 0.04045 ? v / 12.92 : Math.pow((v + 0.055) / 1.055, 2.4);
    }

    public static double contrastRatio(Rgb a, Rgb b) {
        double l1 = relativeLuminance(a), l2 = relativeLuminance(b);
        double lighter = Math.max(l1, l2), darker = Math.min(l1, l2);
        return (lighter + 0.05) / (darker + 0.05);
    }

    public static void main(String[] args) {
        Rgb red = fromHex("#FF0000");
        Hsl hsl = rgbToHsl(red);
        System.out.printf("#FF0000 -> HSL(%.0f, %.2f, %.2f) -> %s%n", hsl.hue(), hsl.saturation(), hsl.lightness(), toHex(hslToRgb(hsl)));
        System.out.printf("black/white contrast = %.2f%n",
                contrastRatio(fromHex("#000000"), fromHex("#FFFFFF")));
    }
}
