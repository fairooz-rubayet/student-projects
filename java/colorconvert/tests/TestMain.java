public class TestMain {
    private static int passed = 0;

    static void check(boolean cond, String name) {
        if (!cond) throw new AssertionError("FAILED: " + name);
        passed++;
        System.out.println("ok - " + name);
    }

    static boolean close(double a, double b, double eps) { return Math.abs(a - b) <= eps; }

    public static void main(String[] args) {
        ColorConvert.Rgb red = ColorConvert.fromHex("#FF0000");
        check(red.r() == 255 && red.g() == 0 && red.b() == 0, "hex parse");
        check(ColorConvert.toHex(red).equals("#FF0000"), "hex format");
        check(ColorConvert.fromHex("#f00").equals(red), "short hex expands");

        ColorConvert.Hsl hsl = ColorConvert.rgbToHsl(red);
        check(close(hsl.hue(), 0, 1e-9) && close(hsl.saturation(), 1, 1e-9) && close(hsl.lightness(), 0.5, 1e-9),
              "red in HSL is (0,1,0.5)");
        check(ColorConvert.hslToRgb(hsl).equals(red), "HSL roundtrip red");

        ColorConvert.Rgb c = ColorConvert.fromHex("#3A7BD5");
        check(ColorConvert.hslToRgb(ColorConvert.rgbToHsl(c)).equals(c), "HSL roundtrip arbitrary color");

        double ratio = ColorConvert.contrastRatio(
                ColorConvert.fromHex("#000000"), ColorConvert.fromHex("#FFFFFF"));
        check(close(ratio, 21.0, 0.01), "black/white contrast is 21:1, got " + ratio);
        check(close(ColorConvert.relativeLuminance(ColorConvert.fromHex("#FFFFFF")), 1.0, 1e-9),
              "white luminance 1.0");

        boolean threw = false;
        try { ColorConvert.fromHex("#GGGGGG"); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "invalid hex rejected");
        threw = false;
        try { new ColorConvert.Rgb(256, 0, 0); } catch (IllegalArgumentException e) { threw = true; }
        check(threw, "channel >255 rejected");
        System.out.println("ALL " + passed + " CHECKS PASSED");
    }
}
