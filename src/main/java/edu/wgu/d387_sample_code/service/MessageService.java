package edu.wgu.d387_sample_code.service;

import java.util.Locale;
import java.util.ResourceBundle;

public class MessageService {
    public void displayMessages() {
        // Thread for English
        Thread englishThread = new Thread(() -> {
            ResourceBundle bundle = ResourceBundle.getBundle("translation", Locale.US);
            System.out.println("English: " + bundle.getString("welcome"));
        });

        // Thread for French
        Thread frenchThread = new Thread(() -> {
            Locale frenchLocale = new Locale("fr", "CA"); // French Canadian
            ResourceBundle bundle = ResourceBundle.getBundle("translation", frenchLocale);
            System.out.println("French: " + bundle.getString("welcome"));
        });

        englishThread.start();
        frenchThread.start();
    }
}