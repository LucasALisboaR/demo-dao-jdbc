package application;

import java.sql.Connection;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import db.DB;
import model.entities.Department;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) throws ParseException {

		Connection conn = DB.getConnection();
		DB.closeConnection();
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd/MM/yyyy");
		Seller seller1 = new Seller(1, "Lucas", "l@l.com", simpleDateFormat.parse("19/09/1996"), 7000.0, new Department(1, "Programador"));
		System.out.println(seller1);
	}
}