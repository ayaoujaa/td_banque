package banque_;

import java.sql.*;

public class mainConnector {

	public static void main(String[] args) throws ClassNotFoundException, SQLException {

		 String BDD = "gestioncateg";
	        String url = "jdbc:mysql://localhost:3306/" + BDD;
	        String user = "root";
	        String passwd = "root";

	        Class.forName("com.mysql.cj.jdbc.Driver");
	        Connection conn = DriverManager.getConnection(url, user, passwd);

	        System.out.println("Co réussie !");

		
		ResultSet afficherClients;
		String requete_afficherClients = "SELECT * FROM client";

		Statement stmt_afficherClients = conn.createStatement();
		afficherClients = stmt_afficherClients.executeQuery(requete_afficherClients);
		System.out.println("Affichage en cours...");
		System.out.println("");

		while (afficherClients.next()) {
			System.out.println(afficherClients.getInt(1) + " | " + afficherClients.getString(2) + " | " + afficherClients.getString(3) + " | " + afficherClients.getString(4) + " | " + afficherClients.getString(5) + " | " + afficherClients.getString(6) + " | " + afficherClients.getString(7) + " | " + afficherClients.getString(8));
			System.out.println("");
		}

		int modifier_numTelClients;
		String requete_modifier_numTelClients = "UPDATE client SET tel= '0612345678' WHERE client.id = 1";

		Statement stmt_modifier_numTelClients = conn.createStatement();
		modifier_numTelClients = stmt_modifier_numTelClients.executeUpdate(requete_modifier_numTelClients);
		System.out.println("Modification réussie !");
		System.out.println("");




	}

}