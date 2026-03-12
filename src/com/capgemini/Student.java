package com.capgemini;
import java.util.ArrayList;
import java.util.List;

interface IStudent{
    String getId();
    String getName();
    double getMarks();
}

interface IStudentService{
    void addStudent(String id, String name, String marks);
    void updateMarks(String id, String marks);
     void removeStudent(String id);
    List<IStudent> getAllStudents();
}
public class Student implements IStudent {
    private String id;
    private String name;
    private double marks;

    public Student(String id, String name, double marks){
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getMarks() {
        return marks;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }
}

class StudentService implements IStudentService{
	List<IStudent> st = new ArrayList<IStudent>();
	
	@Override
	public void addStudent(String id, String name, String marks) {
			addStudent(id, name, marks);
			double m = Double.parseDouble(marks);
			Student student = new Student(id, name, m);
			st.add(student);
			
			
	}

	@Override
	public void updateMarks(String id, String marks) {
		updateMarks(id, marks);

		double m = Double.parseDouble(marks);
	for(IStudent s :st) {
		if(s.getId().equals(id)) {
			((Student) s).setMarks(m);
			
		}
	}
	}

	@Override
	public void removeStudent(String id) {
		removeStudent(id);
		st.removeIf(s->s.getId().equals(id));
		
		
	}

	@Override
	public List<IStudent> getAllStudents() {
		return st;
	
		
	}
    
}