package com.cts;


import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class JavaUtil {

	public Connection getConnection() {

		String dbURL = "jdbc:mysql://localhost:3306/cognizant?useSSL=false";
		String dbUsername = "root";
		String dbPasswd = "E&ardeRh4C1DFl";

		try {
			Connection conn = DriverManager.getConnection( dbURL, dbUsername, dbPasswd );

			if ( conn != null ) {
				return conn;
			} else {
				System.out.println( "Incorrect credentials" );
			}

		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;

	}


	public List<UserDTO> getAllUsers() {

		String sql = "SELECT id, email, firstname, lastname FROM users";

		List<UserDTO> users = new ArrayList<>();

		// Connection & Statement are AutoCloseable
		try ( Connection conn = getConnection(); Statement statement = conn.createStatement(); ) {

			// Getting results from database
			ResultSet result = statement.executeQuery( sql );

			// Mapping results to User -> UserDTO
			while ( result.next() ) {
				User user = mapRow( result );
				UserDTO udto = toDTO( user );
				users.add( udto );
			}

		} catch ( SQLException e ) {
			// TODO: handle exception
			e.printStackTrace();
		}

		return users;

	}


	public UserDTO getUserbyId( long id ) {

		String sql = "SELECT id, email, firstname, lastname FROM users WHERE id = ?";

		try (

			Connection conn = getConnection();
			PreparedStatement statement = conn.prepareStatement( sql );

		) {

			statement.setLong( 1, id );

			try ( ResultSet result = statement.executeQuery(); ) {

				if ( result.next() ) {
					User user = mapRow( result );
					UserDTO udto = toDTO( user );
					return udto;
				}

			}

		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return null;

	}


	public void updateRecord( UserDTO udto ) {

		String sql = "UPDATE users SET firstname=?, lastname=?, email=? WHERE id=?";

		try ( Connection conn = getConnection(); PreparedStatement stmt = conn.prepareStatement( sql ); ) {

			stmt.setString( 1, udto.getFirstname() );
			stmt.setString( 2, udto.getLastname() );
			stmt.setString( 3, udto.getEmail() );
			stmt.setLong( 4, udto.getId() );

			int rowsAffected = stmt.executeUpdate();

			if ( rowsAffected != 1 ) {
				System.err.println( "Failed to update correct number of rows" );
			}

		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}


	public void insertUser(UserDTO udto) {
		
		String sql = "INSERT INTO users VALUES (?, ?, ?, ?);";
		
		try (
			Connection conn = getConnection();
			PreparedStatement stmt = conn.prepareStatement( sql );
		) {
			
			stmt.setLong(1, udto.getId());
			stmt.setString(2, udto.getFirstname());
			stmt.setString(3, udto.getLastname());
			stmt.setString(4, udto.getEmail());
			
			if ( stmt.executeUpdate() != 1 ) {
				System.err.println( "Failed to insert user#" + udto.getId() );
			}
			
		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	// Calls "add_numbers" function and prints the results
	public void addNumber(int num1, int num2) {
		
		String sql = "{? = call add_numbers(?, ?)}";
		
		try (
			Connection conn = getConnection();
			CallableStatement stmt = conn.prepareCall( sql );
		) {
			
			stmt.registerOutParameter( 1, Types.INTEGER );
			stmt.setInt(2, num1);
			stmt.setInt(3, num2);
			stmt.execute();
			
			int result = stmt.getInt(1);
			System.out.println( result );
			
		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	
	public void deleteUserById( long id ) {

		String sql = "DELETE FROM users WHERE id = ?";

		try ( 
			Connection conn = getConnection(); 
			PreparedStatement stmt = conn.prepareStatement( sql ) 
		) {
			
			stmt.setLong(1, id);
			if ( stmt.executeUpdate() != 1 ) {
				System.err.println( "Failed to delete user#" + id );
			}
			
		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	
	public void printMetaData() {
		
		String sql = "SELECT id, email, firstname, lastname FROM users WHERE id = 1";

		try (

			Connection conn = getConnection();
			PreparedStatement statement = conn.prepareStatement( sql );

		) {

			try ( ResultSet result = statement.executeQuery(); ) {

				ResultSetMetaData meta = result.getMetaData();
				int n = meta.getColumnCount();
				
				for (int i = 1; i <= n; i++) {
					
					System.out.println( meta.getColumnLabel( i ) + "\t" + meta.getColumnName( i ) + "\t" + meta.getColumnTypeName( i ) );
					
//					System.out.println( "Column Label: " + meta.getColumnLabel( i ) );
//					System.out.println( "Column Name: " + meta.getColumnName( i ) );
//					System.out.println( "Column Type: " + meta.getColumnTypeName( i ) );
				}

			}

		} catch ( SQLException e ) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}
	
	
	// Maps next result in a set to a User
	private User mapRow( ResultSet result ) throws SQLException {

		User user = new User();
		user.setId( result.getLong( "id" ) );
		user.setEmail( result.getString( "email" ) );
		user.setFirstname( result.getString( "firstname" ) );
		user.setLastname( result.getString( "lastname" ) );
		return user;

	}


	// Entity -> DTO : used when sending data OUT of the DAO to callers
	private UserDTO toDTO( User user ) {

		if ( user == null )
			return null;
		return new UserDTO( user.getId(), user.getFirstname(), user.getLastname(), user.getEmail() );

	}


	// DTO -> Entity : used when data comes IN from callers to be saved
	private User toEntity( UserDTO dto ) {

		if ( dto == null )
			return null;
		return new User( dto.getId(), dto.getFirstname(), dto.getLastname(), dto.getEmail() );

	}

}
