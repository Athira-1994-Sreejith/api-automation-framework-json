package models;

public class UserResponse {
	private int userId;
	private int id;
	private String title;
	private String body;

	// Default Constructor (Jackson Deserialization-u )
	@com.fasterxml.jackson.annotation.JsonIgnoreProperties(ignoreUnknown = true)
	public UserResponse() {
	}

	// Getters and Setters
	public int getUserId() {
		return userId;
	}

	public int getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getBody() {
		return body;
	}

}