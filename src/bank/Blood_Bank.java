package bank;

import java.sql.*;
import persons.*;

public class Blood_Bank {

	public void addDonor(Donor d, int units) throws Exception {

	    if (units <= 0) {
	        System.out.println("Invalid unit amount!");
	        return;
	    }

	    Connection con = DBConnection.getConnection();

	    String donorSql = "INSERT INTO donors(name, age, blood_type, phone) VALUES (?,?,?,?)";
	    PreparedStatement ps = con.prepareStatement(donorSql);
	    ps.setString(1, d.getName());
	    ps.setInt(2, d.getAge());
	    ps.setString(3, d.getBloodType());
	    ps.setString(4, d.getPhone());
	    ps.executeUpdate();

	    
	    String checkSql = "SELECT units FROM blood_stock WHERE blood_type = ?";
	    PreparedStatement checkPs = con.prepareStatement(checkSql);
	    checkPs.setString(1, d.getBloodType());
	    ResultSet rs = checkPs.executeQuery();

	    if (rs.next()) {
	        
	        String updateSql = "UPDATE blood_stock SET units = units + ? WHERE blood_type = ?";
	        PreparedStatement upPs = con.prepareStatement(updateSql);
	        upPs.setInt(1, units);
	        upPs.setString(2, d.getBloodType());
	        upPs.executeUpdate();
	    } else {
	        
	        String insertStock = "INSERT INTO blood_stock(blood_type, units) VALUES (?,?)";
	        PreparedStatement inPs = con.prepareStatement(insertStock);
	        inPs.setString(1, d.getBloodType());
	        inPs.setInt(2, units);
	        inPs.executeUpdate();
	    }

	    con.close();
	    System.out.println("Donor added and blood stock updated successfully.");
	}


    public void addPatient(Patient p) throws Exception {

        Connection con = DBConnection.getConnection();

        String sql = "INSERT INTO patients(name, age, blood_type, needed_units) VALUES (?,?,?,?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, p.getName());
        ps.setInt(2, p.getAge());
        ps.setString(3, p.getBloodType());
        ps.setInt(4, p.getNeededUnits());
        ps.executeUpdate();

        con.close();
        System.out.println("Patient added successfully.");
    }

    public void fulfillRequest(String type, int units) throws Exception {

        Connection con = DBConnection.getConnection();

        String check = "SELECT units FROM blood_stock WHERE blood_type=?";
        PreparedStatement ps = con.prepareStatement(check);
        ps.setString(1, type);
        ResultSet rs = ps.executeQuery();

        if (!rs.next() || rs.getInt("units") < units) {
            System.out.println("Not enough blood available.");
            con.close();
            return;
        }

        String update = "UPDATE blood_stock SET units = units - ? WHERE blood_type=?";
        PreparedStatement ps2 = con.prepareStatement(update);
        ps2.setInt(1, units);
        ps2.setString(2, type);
        ps2.executeUpdate();

        con.close();
        System.out.println("Blood issued successfully.");
    }

    public void displayStock() throws Exception {

        Connection con = DBConnection.getConnection();
        ResultSet rs = con.createStatement().executeQuery("SELECT * FROM blood_stock");

        System.out.println("\n--- Blood Stock ---");
        while (rs.next()) {
            System.out.println(rs.getString("blood_type") +
                    " : " + rs.getInt("units") + " units");
        }
        con.close();
    }
}
