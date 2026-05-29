package org.indivaragroup.lambda.exam.method.reference.lazy;

import java.util.function.Supplier;

public class NotLazyExample {
    public static void log(boolean debug, String message) {
        if (debug) {
            System.out.println("DEBUG: " + message);
        }
    }

    static String heavyOperation() {
        System.out.println("(operasi berat dijalankan...)");
        return "hasil operasi berat";
    }

    public static void getNormalNotLazyMethod(String[] args) {

        boolean debugMode = false;

        log(debugMode, heavyOperation());

    }
}
