package com.programacion.paralela;

public class FractalCpu {
    public int pixelBuffer[];
    FPSCounter fpsCounter;

    public FractalCpu() {
        pixelBuffer = new int[FractalParams.WIDTH * FractalParams.HEIGHT];
        fpsCounter = new FPSCounter();




    }
    int acotado_2(double x, double y) {
        int iter = 1;
        double zr = x; // Parte real de z.
        double zi = y; // Parte imaginaria de z.

        // OPTIMIZACIÓN: (zr*zr + zi*zi) < 4.0 es equivalente a abs(z) < 2.0.
        // Se usa 4.0 porque así evitamos calcular la raíz cuadrada interna de abs().
        while (iter < FractalParams.max_iteraciones && (zr * zr + zi * zi) < 4.0) {

            // Aplicamos binomio al cuadrado: (a + bi)^2 = (a^2 - b^2) + (2ab)i.
            double dr = zr * zr - zi * zi + FractalParams.cReal; // Nueva parte real.
            double di = 2.0 * zr * zi + FractalParams.cImag;     // Nueva parte imaginaria.

            zr = dr; // Actualizamos para la siguiente iteración.
            zi = di;
            iter++;
        }

        if(iter < FractalParams.max_iteraciones){
            int index = iter % FractalParams.PALETTE_SIZE; // Usamos el contador de iteraciones para elegir un color de la paleta.
            return FractalParams.colorRamp[index]; // Devolvemos el color correspondiente de la paleta.
            //return 0xFF0000FF; // Rojo si escapa.
        }
        return 0xFF000000; // Negro si no escapa.
    }

    // Función principal para la versión 2.
    void julia_serial_2(double x_min, double y_min, double x_max, double y_max, int width, int height) {

        double dx = (x_max - x_min) / width;
        double dy = (y_max - y_min) / height;

        for(int i = 0; i < width; i++) {
            for(int j = 0; j < height; j++) {

                double x = x_min + i * dx;
                double y = y_min + j * dy;

                // Llamamos a la versión optimizada que recibe doubles directamente.
                var color = acotado_2(x, y);

                pixelBuffer[j * width + i] = color;
            }
        }
    }
}
