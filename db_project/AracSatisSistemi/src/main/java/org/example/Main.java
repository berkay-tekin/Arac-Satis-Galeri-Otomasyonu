package org.example;

import org.example.gui.LoginEkrani;

import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(LoginEkrani::new);
    }
}
