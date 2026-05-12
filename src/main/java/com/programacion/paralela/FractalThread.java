package com.programacion.paralela;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FractalThread {
    public int[] pixelBuffer;
    private final ExecutorService executor;
    private final int numCores;

    public FractalThread() {
        pixelBuffer = new int[FractalParams.WIDTH * FractalParams.HEIGHT];

        // 1. Detectamos los hilos lógicos disponibles en tu CPU
        numCores = Runtime.getRuntime().availableProcessors();

        // 2. Creamos un "Pool" con esa cantidad exacta de hilos
        executor = Executors.newFixedThreadPool(numCores);
        System.out.println("FractalCpuMT inicializado con " + numCores + " hilos.");
    }

    int acotado_2(double x, double y) {
        int iter = 1;
        double zr = x;
        double zi = y;

        while (iter < FractalParams.max_iteraciones && (zr * zr + zi * zi) < 4.0) {
            double dr = zr * zr - zi * zi + FractalParams.cReal;
            double di = 2.0 * zr * zi + FractalParams.cImag;
            zr = dr;
            zi = di;
            iter++;
        }

        if(iter < FractalParams.max_iteraciones){
            int index = iter % FractalParams.PALETTE_SIZE;
            return FractalParams.colorRamp2[index];
        }
        return 0xFF000000;
    }

    // Función principal paralelizada
    void julia_threads(double x_min, double y_min, double x_max, double y_max, int width, int height) {
        double dx = (x_max - x_min) / width;
        double dy = (y_max - y_min) / height;

        // Calculamos cuántas filas le tocan a cada hilo
        int filasPorHilo = height / numCores;
        List<Callable<Void>> tareas = new ArrayList<>();

        for (int i = 0; i < numCores; i++) {
            final int hiloId = i;

            // Creamos una tarea (Callable) para cada hilo
            tareas.add(() -> {
                int inicioY = hiloId * filasPorHilo;
                // El último hilo se asegura de llegar hasta el final exacto (por si la división no es exacta)
                int finY = (hiloId == numCores - 1) ? height : (hiloId + 1) * filasPorHilo;
                // Bucle de Filas (Vertical)
                for (int j = inicioY; j < finY; j++) {
                    // Bucle de Columnas (Horizontal)
                    for (int iCol = 0; iCol < width; iCol++) {
                        double x = x_min + iCol * dx;
                        double y = y_min + j * dy;
                        pixelBuffer[j * width + iCol] = acotado_2(x, y);
                    }
                }
                return null;
            });
        }

        try {
            // Ejecutamos todas las tareas y ESPERAMOS a que TODAS terminen
            executor.invokeAll(tareas);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Es importante apagar el pool de hilos al salir del programa
    public void shutdown() {
        executor.shutdown();
    }
}