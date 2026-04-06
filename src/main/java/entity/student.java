package entity;
public class student {
	public student() {
		super();
		// TODO Auto-generated constructor stub
	}
	private int id;
	private String sname;
	private int age;
	@Override
	public String toString() {
		return "student [id=" + id + ", name=" + sname + ", age=" + age + "]";
	}
	public student(int id, String sname, int age) {
		super();
		this.id = id;
		this.sname = sname;
		this.age = age;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	
}
