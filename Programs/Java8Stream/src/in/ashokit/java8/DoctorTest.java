package in.ashokit.java8;

import java.util.function.Supplier;

class Doctor{
	public Doctor() {
		System.out.println("Doctor constructor....");
	}
}

public class DoctorTest {

	public static void main(String[] args) {
		
		Supplier<Doctor> s = Doctor::new;
		Doctor doctor = s.get();
		System.out.println(doctor.hashCode());

	}

}
