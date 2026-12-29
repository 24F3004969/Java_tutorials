package org.java_tutorials.tuition.function;

import org.java_tutorials.tuition.monitor.FunSide;

public class App extends FunSide {
    @Override
    protected boolean isWanted() {
        if (wanted.equals("wanted")) {
            return true;
        }
        return false;
    }
}
