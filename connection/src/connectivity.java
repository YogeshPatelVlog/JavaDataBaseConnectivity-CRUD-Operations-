import java.sql.*;
import javax.swing.JFrame;
import java.util.*;

public class connectivity extends JFrame {
	private static final long serialVersionUID = 1L;

	public static void main(String[] args) {
		try {
			String URL = "jdbc:mysql://localhost:3306/Yourdatabsename(Ex- College)";
			String USERNAME = "Enter Your Username (Ex- root)";
			String PASSWORD = "Enter Your password (Ex- xyzs)";
			Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
			Statement stmt = connection.createStatement();
			System.out.println("Connecton Successfully Established.......");
			try (Scanner sc = new Scanner(System.in)) {
				System.out.println("Enter Your Choose : \n1. Add \n2. See\n3. Update\n4. Delete \n");
				int choose = sc.nextInt();
				switch (choose) {
					case 1: // Insert Operation
						System.out.println("Enter Your Name : ");
						String nameValues = sc.next();

						System.out.println("Enter Your Email : ");
						String addressValues = sc.next();
						String query = "INSERT INTO student(name, address) VALUES ('" + nameValues + "','" + addressValues
								+ "')";
						System.out.println("Data Added Successfully");
						stmt.executeUpdate(query);
						break;
					case 2: // Read Operation
						System.out.println("Enter Your ID : ");
						int id = sc.nextInt();
						query = "SELECT * FROM student WHERE id = " + id;
						ResultSet rs = stmt.executeQuery(query);
						if (rs.next()) {
							System.out.println("Id : " + rs.getString("id"));
							System.out.println("Name : " + rs.getString("name"));
							System.out.println("Email : " + rs.getString("address"));
						} else {
							System.out.println("User Not Found");
						}
						break;
					case 3: // Update Operation
						System.out.println("Enter Your Id : ");
						int newID = sc.nextInt();
						System.out.println("Enter Your New Name : ");
						String newName = sc.next();
						System.out.println("Enter Your New Email");
						String newAddress = sc.next();
						query = "UPDATE student SET name = '" + newName + "',address = '" + newAddress + "' WHERE id = "
								+ newID;
						int result = stmt.executeUpdate(query);
						if (result > 0) {
							System.out.println("DATA Updated Successfully");
						} else {
							System.out.println("User Not Found");
						}
						stmt.executeUpdate(query);
						break;
					case 4: // Delete Operation
						System.out.println("Enter Your id : ");
						int deleteId = sc.nextInt();
						query = "DELETE FROM student WHERE id = " + deleteId;
						int result1 = stmt.executeUpdate(query);
						if (result1 > 0) {
							System.out.println("User Info. Deleted SuccessFully ");
						}
						break;
				}
			}
			stmt.close();
			connection.close();

			System.out.println("Connection Closed......");
		} catch (Exception e) {
			System.out.println("Error : " + e);
			System.out.print("Connection Not Establishing.....");
		}

	}
}

