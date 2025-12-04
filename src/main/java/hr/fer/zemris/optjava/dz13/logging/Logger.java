package hr.fer.zemris.optjava.dz13.logging;

import java.io.PrintStream;

public class Logger {
    public static boolean ENABLED = true;
    public static boolean DEBUG = true;
    public static boolean TRACE = false;

    public static PrintStream OUT = System.out;

    public static void info(String msg) {
        if (ENABLED) OUT.println("[INFO] " + msg);
    }

    public static void debug(String msg) {
        if (DEBUG) OUT.println("[DEBUG] " + msg);
    }

    public static void trace(String msg) {
        if (TRACE) OUT.println("[TRACE] " + msg);
    }
}

