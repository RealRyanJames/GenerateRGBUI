import  com.win.Window.org.Window;

import javax.swing.*;
import java.awt.*;

@FunctionalInterface
public interface IFunctions {
    void newWindow();
}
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