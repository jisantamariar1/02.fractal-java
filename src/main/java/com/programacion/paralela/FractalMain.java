package com.programacion.paralela;
import org.lwjgl.*;
import org.lwjgl.glfw.*;
import org.lwjgl.opengl.*;
import org.lwjgl.system.*;

import java.nio.*;

import static org.lwjgl.glfw.Callbacks.*;
import static org.lwjgl.glfw.GLFW.*;
import static org.lwjgl.opengl.GL11.*;
import static org.lwjgl.system.MemoryStack.*;
import static org.lwjgl.system.MemoryUtil.*;

public class FractalMain {
    //window
    private long window;
    private int textureID;

    FractalCpu fractalCpu = new FractalCpu();

    public FractalMain() {
        fractalCpu = new FractalCpu();
    }



    public void run() {
        System.out.println("Fractal Julia " + Version.getVersion());

        init();
        loop();

        glfwFreeCallbacks(window);
        glfwDestroyWindow(window);

        // Terminate GLFW and free the error callback
        glfwTerminate();
        glfwSetErrorCallback(null).free();
    }

    private void init() {

        GLFWErrorCallback.createPrint(System.err).set();

        if ( !glfwInit() )
            throw new IllegalStateException("Unable to initialize GLFW");

        glfwDefaultWindowHints();
        glfwWindowHint(GLFW_VISIBLE, GLFW_FALSE);
        glfwWindowHint(GLFW_RESIZABLE, GLFW_TRUE);

        // Create the window
        window = glfwCreateWindow(FractalParams.WIDTH, FractalParams.HEIGHT,
                "Julia Set", NULL, NULL);

        if ( window == NULL )
            throw new RuntimeException("Failed to create the GLFW window");


        glfwSetKeyCallback(window, (window, key, scancode, action, mods) -> {
            if ( key == GLFW_KEY_ESCAPE && action == GLFW_RELEASE )
                glfwSetWindowShouldClose(window, true);

            if(key==GLFW_KEY_UP && action==GLFW_RELEASE){
                FractalParams.max_iteraciones += 10;
            }

            if(key==GLFW_KEY_DOWN && action==GLFW_RELEASE){
                FractalParams.max_iteraciones -= 10;
                if(FractalParams.max_iteraciones<=0) FractalParams.max_iteraciones = 10;
            }

        });

        GLFWVidMode vidmode = glfwGetVideoMode(glfwGetPrimaryMonitor());
        glfwSetWindowPos(window,
                (vidmode.width()-FractalParams.WIDTH)/2,
                (vidmode.height()-FractalParams.HEIGHT)/2);


        glfwMakeContextCurrent(window);

        GL.createCapabilities();
        GL.createCapabilitiesWGL();

        //--version OpenGl
        String version = GL11.glGetString(GL11.GL_VERSION);
        String vendor = GL11.glGetString(GL11.GL_VENDOR);
        String renderer = GL11.glGetString(GL11.GL_RENDERER);

        System.out.println("OpenGL version: " + version);
        System.out.println("OpenGL vendor: " + vendor);
        System.out.println("OpenGL renderer: " + renderer);

        //
        GL11.glMatrixMode(GL11.GL_PROJECTION);
        GL11.glLoadIdentity();
        GL11.glOrtho(-1, 1, -1, 1, -1, 1);

        glMatrixMode(GL11.GL_MODELVIEW);
        glEnable(GL11.GL_TEXTURE_2D);
        glLoadIdentity();



        glfwSwapInterval(1);
        //glfwMakeContextCurrent(window);//?lo comento?
        glfwShowWindow(window);

        setupTexture();



        // Make the window visible
    }
    private void setupTexture() {
        textureID = glGenTextures();
        glBindTexture(GL_TEXTURE_2D, textureID);

        glTexImage2D(
                GL_TEXTURE_2D, 0, GL_RGB8,
                FractalParams.WIDTH, FractalParams.HEIGHT, 0,
                GL_RGBA,
                GL_UNSIGNED_BYTE,
                NULL
        );

        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MIN_FILTER, GL_NEAREST);
        glTexParameteri(GL_TEXTURE_2D, GL_TEXTURE_MAG_FILTER, GL_NEAREST);

    }

    private void loop() {

        GL.createCapabilities();


        glClearColor(0.0f, 0.0f, 0.0f, 0.0f);


        while ( !glfwWindowShouldClose(window) ) {
            glClear(GL_COLOR_BUFFER_BIT | GL_DEPTH_BUFFER_BIT);

            paint();


            glfwSwapBuffers(window);


            glfwPollEvents();
        }

    }

    private void paint() {
        System.out.println(fractalCpu.fpsCounter.update());
        fractalCpu.julia_serial_2(FractalParams.xMin, FractalParams.yMin, FractalParams.xMax, FractalParams.yMax, FractalParams.WIDTH, FractalParams.HEIGHT);

        glEnable(GL_TEXTURE_2D);
        glBindTexture(GL_TEXTURE_2D, textureID);
        glTexImage2D(GL_TEXTURE_2D, 0,
                GL_RGB8,
                FractalParams.WIDTH, FractalParams.HEIGHT, 0,
                GL_RGBA,
                GL_UNSIGNED_BYTE,
                fractalCpu.pixelBuffer
        );

        glBegin(GL_QUADS);
        {
            glTexCoord2d(0, 0);
            glVertex2d(-1, -1);

            glTexCoord2d(0, 1);
            glVertex2d(-1, 1);

            glTexCoord2d(1, 1);
            glVertex2d(1, 1);

            glTexCoord2d(1, 0);
            glVertex2d(1, -1);

        }
        glEnd();

    }

    public static void main(String[] args) {
        new FractalMain().run();
    }

}
