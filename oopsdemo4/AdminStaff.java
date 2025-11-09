package oopsdemo4;


/**
 *Author :Chirag.Agarwal
 *Date :05-Nov-2025
 *Time :3:08:22 pm
 *Project :CoreJava
 */
public class AdminStaff extends HospitalStaff{

	public String role;
	
	public AdminStaff(String name, String id, String department, String role) {
		super(name, id, department);
		this.role = role;
	}
		
    public void processPaperwork() {
        System.out.println(getName() + " is processing hospital paperwork.");
    }

	@Override
	public void performDuties() {
		System.out.println(getName()+ " is performing " + role +" tasks in the " + getDepartment() + "department.");		
	}

}
