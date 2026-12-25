package com.mostafa.labelprinter;

import java.util.Arrays;
import java.nio.charset.StandardCharsets;

public final class TsplEncoderTest {
    private static int assertions;
    private static void check(boolean value, String description) {
        assertions++;
        if (!value) throw new AssertionError(description);
    }
    public static void main(String[] args) {
        int white = 0xffffffff, black = 0xff000000;
        int[] pixels = {black, white, black, white, black, white, black, white, black};
        check(Arrays.equals(TsplEncoder.pack(pixels, 9, 1, true), new byte[] {0x55, 0x7f}), "PT-260: white padding");
        check(Arrays.equals(TsplEncoder.pack(pixels, 9, 1, false), new byte[] {(byte)0xaa, (byte)0x80}), "alternate polarity: white padding");
        check(Arrays.equals(TsplEncoder.pack(new int[]{white, black, black, white}, 2, 2, true), new byte[]{(byte)0xbf, 0x7f}), "row alignment and padding");
        check(TsplEncoder.mmToPixels(99, 203) == 791, "width conversion");
        check(TsplEncoder.validSettings(203, 99, 50, 2), "existing defaults");
        check(!TsplEncoder.validSettings(0, 99, 50, 2), "zero DPI");
        check(!TsplEncoder.validSettings(203, -1, 50, 2), "negative width");
        check(!TsplEncoder.validSettings(600, 150, 200, 30), "pixel allocation cap");
        check(!TsplEncoder.validSettings(203, 99, 50, 31), "gap limit");
        check(new String(TsplEncoder.sizeHeader(50,99,2), StandardCharsets.US_ASCII)
            .equals("SIZE 50 mm,99 mm\r\nGAP 2 mm,0 mm\r\nDIRECTION 0\r\n"), "rotated batch header");
        byte[] command = TsplEncoder.bitmapCommand(new int[]{black}, 1, 1, true);
        byte[] expected = "CLS\r\nBITMAP 0,0,1,1,0,\u007f\r\nPRINT 1\r\n".getBytes(StandardCharsets.US_ASCII);
        check(Arrays.equals(command, expected), "binary frame and print command");
        boolean invalid = false;
        try { TsplEncoder.pack(new int[0], 1, 1, true); } catch (IllegalArgumentException ex) { invalid = true; }
        check(invalid, "malformed raster rejected");
        System.out.println("PASS: " + assertions + " encoder assertions");
    }
}
