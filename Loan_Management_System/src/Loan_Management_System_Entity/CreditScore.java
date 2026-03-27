package Loan_Management_System_Entity;

public class CreditScore {
	private int id;
	private int score;
	private User user;
	private String rating;
	public CreditScore(int score, User user_id, String rating) {
		super();
		this.id = this.id++;
		this.score = score;
		this.user= user_id;
		this.rating = rating;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public int getScore() {
		return score;
	}
	public void setScore(int score) {
		this.score = score;
	}
	public User getUser_id() {
		return user;
	}
	public void setUser_id(User user_id) {
		this.user = user_id;
	}
	public String getRating() {
		return rating;
	}
	public void setRating(String rating) {
		this.rating = rating;
	}
	
	
}
