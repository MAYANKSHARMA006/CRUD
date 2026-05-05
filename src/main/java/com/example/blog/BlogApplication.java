package com.example.blog;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.ui.Model;
import java.util.List;


@SpringBootApplication
public class BlogApplication {

	public static void main(String[] args) {
		SpringApplication.run(BlogApplication.class, args);
	}

}


@Entity
@Table(name = "students")
class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private String email;
	private String rollNumber;
	private LocalDate dateOfBirth;
	private Double gpa;
	private LocalDateTime enrollmentDate;
	private Boolean isActive;
	private String department;
	private String phoneNumber;

	Student(){}

	public Student(String name, String email, String rollNumber, LocalDate dateOfBirth, 
				   Double gpa, LocalDateTime enrollmentDate, Boolean isActive, 
				   String department, String phoneNumber) {
		this.name = name;
		this.email = email;
		this.rollNumber = rollNumber;
		this.dateOfBirth = dateOfBirth;
		this.gpa = gpa;
		this.enrollmentDate = enrollmentDate;
		this.isActive = isActive;
		this.department = department;
		this.phoneNumber = phoneNumber;
	}

	public Long getId() {
		return id;
	}

	public String getName() {
		return name;
	}

	public String getEmail() {
		return email;
	}

	public String getRollNumber() {
		return rollNumber;
	}

	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	public Double getGpa() {
		return gpa;
	}

	public LocalDateTime getEnrollmentDate() {
		return enrollmentDate;
	}

	public Boolean getIsActive() {
		return isActive;
	}

	public String getDepartment() {
		return department;
	}

	public String getPhoneNumber() {
		return phoneNumber;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setRollNumber(String rollNumber) {
		this.rollNumber = rollNumber;
	}

	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	public void setGpa(Double gpa) {
		this.gpa = gpa;
	}

	public void setEnrollmentDate(LocalDateTime enrollmentDate) {
		this.enrollmentDate = enrollmentDate;
	}

	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
}

interface StudentRepository extends JpaRepository<Student, Long> {
	// JpaRepository provides basic CRUD operations
}

@Controller
@RequestMapping()
class StudentController {

	private final StudentRepository studentRepository;

	public StudentController(StudentRepository studentRepository) {
		this.studentRepository = studentRepository;
	}


	@GetMapping("/")
	public String home(Model model) {
		List<Student> students = studentRepository.findAll();
		model.addAttribute("students", students);
		return "home";
	}

	@GetMapping("/student-create")
	public String studentCreate(Model model) {
		Student student = new Student();
		model.addAttribute("student", student);
		model.addAttribute("formAction", "/student-create");
		model.addAttribute("formTitle", "Create Student");
		model.addAttribute("submitLabel", "Create Student");
		return "student-form";
	}

	@PostMapping("/student-create")
	public String createStudent(@ModelAttribute Student student) {
		if (student.getEnrollmentDate() == null) {
			student.setEnrollmentDate(LocalDateTime.now());
		}
		if (student.getIsActive() == null) {
			student.setIsActive(true);
		}
		studentRepository.save(student);
		return "redirect:/";
	}

	@GetMapping("/student-view/{id}")
	public String studentView(@PathVariable("id") Long id, Model model) {
		Student student = studentRepository.findById(id).orElse(null);
		if (student == null) {
			return "redirect:/";
		}
		model.addAttribute("student", student);
		return "student-view";
	}

	@GetMapping("/student-edit/{id}")
	public String studentEdit(@PathVariable("id") Long id, Model model) {
		Student student = studentRepository.findById(id).orElse(null);
		if (student == null) {
			return "redirect:/";
		}
		model.addAttribute("student", student);
		model.addAttribute("formAction", "/student-edit/" + id);
		model.addAttribute("formTitle", "Edit Student");
		model.addAttribute("submitLabel", "Update Student");
		return "student-form";
	}

	@PostMapping("/student-edit/{id}")
	public String updateStudent(@PathVariable("id") Long id, @ModelAttribute Student studentForm) {
		Student student = studentRepository.findById(id).orElse(null);
		if (student == null) {
			return "redirect:/";
		}

		student.setName(studentForm.getName());
		student.setEmail(studentForm.getEmail());
		student.setRollNumber(studentForm.getRollNumber());
		student.setDateOfBirth(studentForm.getDateOfBirth());
		student.setGpa(studentForm.getGpa());
		student.setIsActive(studentForm.getIsActive());
		student.setDepartment(studentForm.getDepartment());
		student.setPhoneNumber(studentForm.getPhoneNumber());
		studentRepository.save(student);

		return "redirect:/student-view/" + id;
	}

	@GetMapping("/student-delete/{id}")
	public String deleteStudent(@PathVariable("id") Long id){
		Student student = studentRepository.findById(id).orElse(null);
		if (student != null) {
			studentRepository.delete(student);
		}
		return "redirect:/";
	}
	
}
