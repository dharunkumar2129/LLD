package Food_Delivery_System_Entity;

public class Delivery {
	private int deleiveryid;
	private User user;
	private Delivery_agent da;
	private Orders order;
	public int getDeleiveryid() {
		return deleiveryid;
	}
	public void setDeleiveryid(int deleiveryid) {
		this.deleiveryid = deleiveryid;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	public Delivery_agent getDa() {
		return da;
	}
	public void setDa(Delivery_agent da) {
		this.da = da;
	}
	public Orders getOrder() {
		return order;
	}
	public void setOrder(Orders order) {
		this.order = order;
	}
	public Delivery(int deleiveryid, User user, Delivery_agent da, Orders order) {
		super();
		this.deleiveryid = deleiveryid;
		this.user = user;
		this.da = da;
		this.order = order;
	}
	
}
