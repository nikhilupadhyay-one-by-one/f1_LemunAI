import java.util.*;
import java.io.*;
import java.awt.*;
import javax.swing.*;
// package f1_LemunAI.main_version;

class CheckAuth{
    // CHECKS AUTH - FROM BEFORE - TO AVOID TAMPERING
}
class Userinterface{
    // AFTER AUTH SUCCESSFUL - THE GUI LAUNCHES - please change the awt to something else - something with a industry grade instead of this
    static void GUI(){
        Frame frame = new Frame("LemunAI");
        Label label = new Label("Let's Brainstorm");
        Button Text = new Button("Text");
        Button Images = new Button("Images");
        frame.setLayout(new FlowLayout());
        frame.add(Text);
        frame.add(Images);
        frame.add(label);
        frame.setSize(500,500);
        frame.setVisible(true);
    }
}

public class Main {
    public static void main(String[] args){
        CheckAuth.check();
        Userinterface.GUI();
    }
}
