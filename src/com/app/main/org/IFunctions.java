package com.app.main.org;

import com.win.Window.org.Window;

@FunctionalInterface
public interface IFunctions {
    void newWindow();
}

class Main {

    void main() {

        if (callable()) {
            IFunctions win = Window::new;
            win.newWindow();
        }
    }

    record Win(boolean isShown) {
    }

    boolean callable() {

        Win win = new Win(true);
        return win.isShown();
    }
}