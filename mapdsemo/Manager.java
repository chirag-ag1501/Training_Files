package mapdsemo;

import java.util.Objects;

/**
 *Author :Chirag.Agarwal
 *Date :08-Nov-2025
 *Time :3:18:14 pm
 *Project :CoreJava
 */
public class Manager {

	private int id;
	private String name;

	@Override
	public int hashCode() {
		return Objects.hash(id, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Manager other = (Manager) obj;
		return id == other.id && Objects.equals(name, other.name);
	}

	public Manager(int id, String name) {
		this.id = id;
		this.name = name;
	}

	public void display() {
		System.out.printf("👨‍💼 Manager ID: %d | Name: %s%n", id, name);
	}
}