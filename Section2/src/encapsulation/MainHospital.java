package encapsulation;

public class MainHospital {
	public static void main(String[] args) {
		Hospital h = new Hospital();
		h.setName("ABCDEF");
		h.setAge(-99);
		h.setPatientID(145987);
		h.setPhNo(9985214630l);
		h.display();
	}
}
