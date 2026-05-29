package org.indivaragroup.lambda.exam.method.reference.lazy;

import java.util.function.Supplier;

public class LazyExample {

    public static void log(boolean debug, Supplier<String> messgingSupplier) {
        if (debug) {
            System.out.println("DEBUG: " + messgingSupplier.get());
        }
    }

    public static String heavyOperation(){
        System.out.println("(operasi berat dijalankan..)");
        return "hasil operasi berat";
    }

    public static void getLazyMethod(String[] args) {
        boolean debugMode = false;
        log(debugMode, () ->heavyOperation());
        boolean debugMode2 = true;
        log(debugMode, () ->heavyOperation());
    }

}
