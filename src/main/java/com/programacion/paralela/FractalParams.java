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
            0xFF000020, // azul muy oscuro
            0xFF000040,
            0xFF000060,
            0xFF000080,
            0xFF0000A0,
            0xFF0000C0,
            0xFF0000FF, // azul puro
            0xFF2020FF,
            0xFF4040FF,
            0xFF6060FF,
            0xFF8080FF,
            0xFFA0A0FF,
            0xFFC0C0FF,
            0xFFE0E0FF,
            0xFFF0F0FF,
            0xFFFFFFFF  // blanco
    };
    public static final int[] colorRamp2 = {
            0xFF202000, // amarillo muy oscuro
            0xFF404000,
            0xFF606000,
            0xFF808000,
            0xFFA0A000,
            0xFFC0C000,
            0xFFFFFF00, // amarillo puro
            0xFFFFFF20,
            0xFFFFFF40,
            0xFFFFFF60,
            0xFFFFFF80,
            0xFFFFFFA0,
            0xFFFFFFC0,
            0xFFFFFFE0,
            0xFFFFFFF0,
            0xFFFFFFFF  // blanco
    };

//    public static final int[] colorRamp = {
//            (0xFFFFCCFF),
//            (0xFFF5B5FF),
//            (0xFFEC9DFF),
//            (0xFEE187FF),
//            (0xFED470FF),
//            (0xFEBF5AFF),
//            (0xFEAB49FF),
//            (0xFD9740FF),
//            (0xFD7C37FF),
//            (0xFC5B2EFF),
//            (0xF43D25FF),
//            (0xE6211EFF),
//            (0xD41020FF),
//            (0xC00225FF),
//            (0xA10026FF),
//            (0x800026FF)
//    };
}
