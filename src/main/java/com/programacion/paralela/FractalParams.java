package com.programacion.paralela;

public class FractalParams {
    public static int max_iteraciones = 10;

    public static final int WIDTH = 1600;
    public static final int HEIGHT = 900;

    public static final double xMin = -1.5;
    public static final double xMax = 1.5;
    public static final double yMin = -1.0;
    public static final double yMax = 1.0;

    public static final double cReal = -0.7;
    public static final double cImag = 0.27015;

    public static final int PALETTE_SIZE = 16;

    public static final int[] colorRamp = {
            (0xFFFFCCFF),
            (0xFFF5B5FF),
            (0xFFEC9DFF),
            (0xFEE187FF),
            (0xFED470FF),
            (0xFEBF5AFF),
            (0xFEAB49FF),
            (0xFD9740FF),
            (0xFD7C37FF),
            (0xFC5B2EFF),
            (0xF43D25FF),
            (0xE6211EFF),
            (0xD41020FF),
            (0xC00225FF),
            (0xA10026FF),
            (0x800026FF)
    };
}
