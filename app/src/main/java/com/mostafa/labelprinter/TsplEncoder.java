package com.mostafa.labelprinter;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;

/** Hardware-independent TSPL raster encoding. */
public final class TsplEncoder {
    private TsplEncoder() {}
    public static boolean validSettings(int dpi, int width, int height, int gap) {
        return dpi >= 100 && dpi <= 600 && width >= 10 && width <= 150
            && height >= 10 && height <= 200 && gap >= 0 && gap <= 30
            && (long) mmToPixels(width, dpi) * mmToPixels(height, dpi) <= 8_000_000;
    }
    public static int mmToPixels(int mm, int dpi) {
        return Math.round(mm / 25.4f * dpi);
    }
    public static byte[] sizeHeader(int width, int height, int gap) {
        return ("SIZE " + width + " mm," + height + " mm\r\nGAP " + gap
            + " mm,0 mm\r\nDIRECTION 0\r\n").getBytes(StandardCharsets.US_ASCII);
    }
    /** Pads incomplete rows with white rather than printing stray black dots. */
    public static byte[] pack(int[] argb, int width, int height, boolean lightBitOne) {
        if (width <= 0 || height <= 0 || (long) width * height != argb.length)
            throw new IllegalArgumentException("Invalid raster dimensions");
        int stride = (width + 7) / 8;
        byte[] raster = new byte[stride * height];
        for (int y = 0; y < height; y++) {
            for (int xb = 0; xb < stride; xb++) {
                int value = 0;
                for (int bit = 0; bit < 8; bit++) {
                    int x = xb * 8 + bit;
                    boolean light = true;
                    if (x < width) {
                        int p = argb[y * width + x];
                        light = (((p >>> 16) & 255) + ((p >>> 8) & 255) + (p & 255)) / 3 >= 128;
                    }
                    if (light == lightBitOne) value |= 1 << (7 - bit);
                }
                raster[y * stride + xb] = (byte) value;
            }
        }
        return raster;
    }
    public static byte[] bitmapCommand(int[] argb, int width, int height, boolean lightBitOne) {
        byte[] raster = pack(argb, width, height, lightBitOne);
        byte[] header = ("CLS\r\nBITMAP 0,0," + ((width + 7) / 8) + "," + height + ",0,")
            .getBytes(StandardCharsets.US_ASCII);
        byte[] footer = "\r\nPRINT 1\r\n".getBytes(StandardCharsets.US_ASCII);
        ByteArrayOutputStream out = new ByteArrayOutputStream(header.length + raster.length + footer.length);
        out.write(header, 0, header.length);
        out.write(raster, 0, raster.length);
        out.write(footer, 0, footer.length);
        return out.toByteArray();
    }
}
