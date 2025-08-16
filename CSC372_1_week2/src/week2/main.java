package week2;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class main {

    public static void main(String[] args) {
        JFrame myframe = new JFrame();
        final int F_WIDTH = 550;
        final int F_HEIGHT = 200;
        myframe.setSize(F_WIDTH, F_HEIGHT);
        myframe.setTitle("Age Calculator");
        myframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 1, 5, 5));

        //MM/DD/YYYY
        JTextField dateField = new JTextField();
        JLabel prompt = new JLabel("Enter your birth date (MM/dd/yyyy):");
        panel.add(prompt);
        panel.add(dateField);

        JLabel resultLabel = new JLabel("Your age will appear here.");
        panel.add(resultLabel);


        JButton calcAgeButton = new JButton("Calculate Age");
        panel.add(calcAgeButton);

        calcAgeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String input = dateField.getText();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
                try {
                    LocalDate birthDate = LocalDate.parse(input, formatter);
                    LocalDate today = LocalDate.now();

                    if (birthDate.isAfter(today)) {
                        resultLabel.setText("Birth date cannot be in the future.");
                        return;
                    }

                    int age = Period.between(birthDate, today).getYears();
                    resultLabel.setText("You are " + age + " years old.");
                } catch (DateTimeParseException ex) {
                    resultLabel.setText("Invalid format. Use MM/dd/yyyy.");
                }
            }
        });

        myframe.add(panel);
        myframe.setVisible(true);
    }
}
