import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class StudentManagement extends JFrame {

    private JTextField tfId, tfName, tfAge;
    private JButton btnAdd, btnUpdate, btnDelete, btnView;

    private Connection con;

    public StudentManagement() {
        setTitle("Student Database Management");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblId = new JLabel("ID:");
        lblId.setBounds(20, 20, 50, 25);
        add(lblId);

        tfId = new JTextField();
        tfId.setBounds(80, 20, 100, 25);
        add(tfId);

        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 60, 50, 25);
        add(lblName);

        tfName = new JTextField();
        tfName.setBounds(80, 60, 200, 25);
        add(tfName);

        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(20, 100, 50, 25);
        add(lblAge);

        tfAge = new JTextField();
        tfAge.setBounds(80, 100, 50, 25);
        add(tfAge);

        btnAdd = new JButton("Add");
        btnAdd.setBounds(20, 150, 80, 25);
        add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(110, 150, 80, 25);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(200, 150, 80, 25);
        add(btnDelete);

        btnView = new JButton("View");
        btnView.setBounds(290, 150, 80, 25);
        add(btnView);

        connectDB();

        btnAdd.addActionListener(e -> addStudent());
        btnView.addActionListener(e -> viewStudents());
        btnUpdate.addActionListener(e -> updateStudent());
        btnDelete.addActionListener(e -> deleteStudent());
    }

    private void connectDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // MySQL JDBC Driver
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/studentdb",
                    "root", "password");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void addStudent() {
        try {
            PreparedStatement pst = con.prepareStatement("INSERT INTO students(id,name,age) VALUES(?,?,?)");
            pst.setInt(1, Integer.parseInt(tfId.getText()));
            pst.setString(2, tfName.getText());
            pst.setInt(3, Integer.parseInt(tfAge.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Added!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void viewStudents() {
        try {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");
            String data = "";
            while(rs.next()) {
                data += rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getInt("age") + "\n";
            }
            JOptionPane.showMessageDialog(this, data);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void updateStudent() {
        try {
            PreparedStatement pst = con.prepareStatement("UPDATE students SET name=?, age=? WHERE id=?");
            pst.setString(1, tfName.getText());
            pst.setInt(2, Integer.parseInt(tfAge.getText()));
            pst.setInt(3, Integer.parseInt(tfId.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Updated!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void deleteStudent() {
        try {
            PreparedStatement pst = con.prepareStatement("DELETE FROM students WHERE id=?");
            pst.setInt(1, Integer.parseInt(tfId.getText()));
            pst.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Deleted!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    public static void main(String[] args) {
        new StudentManagement().setVisible(true);
    }
}
