package oopsdemo4;


/**
  *Author :Chirag.Agarwal
  *Date :05-Nov-2025
  *Time :3:14:47 pm
  *Project :CoreJava
*/
public class Doctor extends HospitalStaff{
	
		private String specialization;

		public Doctor(String name, String id, String department, String specialization) {
			super(name, id, department);
			this.specialization = specialization;
		}

		@Override
		public void performDuties() {
			 System.out.println(getName() + " is  examining patients in " + getDepartment() + " department." +specialization);
			
		}

		public void prescribeMedication()
		{
			 System.out.println(getName() + " is writing a prescription ");
		}
		

}
