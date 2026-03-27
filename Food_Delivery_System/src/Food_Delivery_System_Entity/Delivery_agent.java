package Food_Delivery_System_Entity;

public class Delivery_agent {
	private int daid;
	private String daname;
	private int dnumber;
	private String vnumber;
	
	public Delivery_agent(int daid,String dname,int dnumber,String vnumber){
		this.daid =daid;
		this.daname =dname;
		this.dnumber = dnumber;
		this.vnumber = vnumber;
	}

	public int getDaid() {
		return daid;
	}

	public void setDaid(int daid) {
		this.daid = daid;
	}

	public String getDaname() {
		return daname;
	}

	public void setDaname(String daname) {
		this.daname = daname;
	}

	public int getDnumber() {
		return dnumber;
	}

	public void setDnumber(int dnumber) {
		this.dnumber = dnumber;
	}

	public String getVnumber() {
		return vnumber;
	}

	public void setVnumber(String vnumber) {
		this.vnumber = vnumber;
	}
}
