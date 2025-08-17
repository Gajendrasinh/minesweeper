package org.gic;

import org.gic.io.Cli;

public final class App {
    public static void main(String[] args) {
        new Cli(System.in, System.out).run();
    }
}
