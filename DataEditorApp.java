import javax.swing.*;
import java.awt.*;
import java.io.*;

public class DataEditorApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> showMainMenu());
    }

    // Displays the main menu with options to create or edit data
    private static void showMainMenu() {
        JFrame frame = new JFrame("Data Editor");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 150);
        frame.setLayout(new FlowLayout());

        JButton createButton = new JButton("Create New Data");
        JButton editButton = new JButton("Edit Existing Data");

        // Button to create new data
        createButton.addActionListener(e -> {
            frame.dispose();
            File file = chooseFile(true); // true = create mode
            if (file != null) showCreateForm(file);
        });

        // Button to edit existing data
        editButton.addActionListener(e -> {
            frame.dispose();
            File file = chooseFile(false); // false = open mode
            if (file != null) showEditForm(file);
        });

        frame.add(createButton);
        frame.add(editButton);
        frame.setVisible(true);
    }

    // Prompts the user to choose a file for saving or opening
    private static File chooseFile(boolean isSaveMode) {
        JFileChooser fileChooser = new JFileChooser();
        int result = isSaveMode ? fileChooser.showSaveDialog(null) : fileChooser.showOpenDialog(null);
        if (result == JFileChooser.APPROVE_OPTION) {
            return fileChooser.getSelectedFile();
        }
        return null;
    }

    // Displays the form to create new data
    private static void showCreateForm(File file) {
        JFrame frame = new JFrame("Create New Data");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(6, 2));

        // Input fields
        JTextField nameField = new JTextField();
        JTextField ageField = new JTextField();
        JTextField emailField = new JTextField();

        // Option buttons
        JRadioButton optionA = new JRadioButton("Option A");
        JRadioButton optionB = new JRadioButton("Option B");
        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);

        JButton saveButton = new JButton("Save");

        // Save data to the selected file
        saveButton.addActionListener(e -> {
            String selectedOption = optionA.isSelected() ? "Option A" : optionB.isSelected() ? "Option B" : "None";
            String data = selectedOption + "\n" +
                          nameField.getText() + "\n" +
                          ageField.getText() + "\n" +
                          emailField.getText();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(data);
                JOptionPane.showMessageDialog(frame, "Data saved to " + file.getName());
                frame.dispose();
                showMainMenu();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error saving file.");
                ex.printStackTrace();
            }
        });

        // Add components to the frame
        frame.add(new JLabel("Select an option:"));
        frame.add(new JPanel() {{
            add(optionA);
            add(optionB);
        }});
        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Age:"));
        frame.add(ageField);
        frame.add(new JLabel("Email:"));
        frame.add(emailField);
        frame.add(new JLabel(""));
        frame.add(saveButton);

        frame.setVisible(true);
    }

    // Displays the form to edit existing data
    private static void showEditForm(File file) {
        String[] data = new String[4];

        // Read existing data from the file
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            for (int i = 0; i < 4; i++) {
                data[i] = reader.readLine();
            }
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(null, "Unable to read file.");
            showMainMenu();
            return;
        }

        JFrame frame = new JFrame("Edit Data");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new GridLayout(6, 2));

        // Pre-fill fields with existing data
        JTextField nameField = new JTextField(data[1]);
        JTextField ageField = new JTextField(data[2]);
        JTextField emailField = new JTextField(data[3]);

        JRadioButton optionA = new JRadioButton("Option A");
        JRadioButton optionB = new JRadioButton("Option B");
        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        if ("Option A".equals(data[0])) optionA.setSelected(true);
        else if ("Option B".equals(data[0])) optionB.setSelected(true);

        JButton saveButton = new JButton("Update");

        // Save updated data to the file
        saveButton.addActionListener(e -> {
            String selectedOption = optionA.isSelected() ? "Option A" : optionB.isSelected() ? "Option B" : "None";
            String updatedData = selectedOption + "\n" +
                                 nameField.getText() + "\n" +
                                 ageField.getText() + "\n" +
                                 emailField.getText();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
                writer.write(updatedData);
                JOptionPane.showMessageDialog(frame, "Data updated in " + file.getName());
                frame.dispose();
                showMainMenu();
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error updating file.");
                ex.printStackTrace();
            }
        });

        // Add components to the frame
        frame.add(new JLabel("Select an option:"));
        frame.add(new JPanel() {{
            add(optionA);
            add(optionB);
        }});
        frame.add(new JLabel("Name:"));
        frame.add(nameField);
        frame.add(new JLabel("Age:"));
        frame.add(ageField);
        frame.add(new JLabel("Email:"));
        frame.add(emailField);
        frame.add(new JLabel(""));
        frame.add(saveButton);

        frame.setVisible(true);
    }
}