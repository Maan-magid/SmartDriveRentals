import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class CarForm extends JFrame {

    private JTextField txtBrand, txtModel, txtYear, txtPlate;
    private JButton btnRegister;

    public CarForm() {

        setTitle("SmartDrive Rentals - Car Registration");
        setSize(350, 300);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel lblBrand = new JLabel("Brand:");
        lblBrand.setBounds(20, 20, 100, 25);
        add(lblBrand);

        txtBrand = new JTextField();
        txtBrand.setBounds(120, 20, 150, 25);
        add(txtBrand);

        JLabel lblModel = new JLabel("Model:");
        lblModel.setBounds(20, 60, 100, 25);
        add(lblModel);

        txtModel = new JTextField();
        txtModel.setBounds(120, 60, 150, 25);
        add(txtModel);

        JLabel lblYear = new JLabel("Year:");
        lblYear.setBounds(20, 100, 100, 25);
        add(lblYear);

        txtYear = new JTextField();
        txtYear.setBounds(120, 100, 150, 25);
        add(txtYear);

        JLabel lblPlate = new JLabel("Plate No:");
        lblPlate.setBounds(20, 140, 100, 25);
        add(lblPlate);

        txtPlate = new JTextField();
        txtPlate.setBounds(120, 140, 150, 25);
        add(txtPlate);

        btnRegister = new JButton("Register Car");
        btnRegister.setBounds(100, 190, 130, 30);
        add(btnRegister);

        btnRegister.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                registerCar();
            }
        });
    }

    private void registerCar() {
        try {
            String brand = txtBrand.getText();
            String model = txtModel.getText();
            int year = Integer.parseInt(txtYear.getText());
            String plate = txtPlate.getText();

            Car car = new Car(brand, model, year, plate);

            Connection con = DBConnection.getConnection();
            
            String sql = "INSERT INTO cars (brand, model, year, plate_number) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(sql);

            pst.setString(1, car.getBrand());
            pst.setString(2, car.getModel());
            pst.setInt(3, car.getYear());
            pst.setString(4, car.getPlateNumber());

            pst.executeUpdate();
            con.close();

            JOptionPane.showMessageDialog(this, "Car Registered Successfully!");

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Year must be a number!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new CarForm().setVisible(true);
    }
}
