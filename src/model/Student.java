package model;

//Model class - data class

public class Student {
	private String matriculaNumber;
	private String name;
	private String surname;
	private String faculty;
	private int birthYear;
	private Country country;
	private String passportNumber;
	
	public String getMatriculaNumber() {
		return matriculaNumber;
	}
	public String getName() {
		return name;
	}
	public String getSurname() {
		return surname;
	}
	
	public String getFaculty() {
		return faculty;
		
		
}
	
	public int getBirthYear() {
		return birthYear;
	}
	

	public Country getCountry () {
		return country;
		
}
	public String getPassportNumber() {
		return passportNumber;
}
	public void setName(String inputName) {
		if( (inputName != null) && (! inputName.isEmpty ()) 
				&& (inputName.matches("[A-Z]{1}[a-z]{2,8}([ ]{3}[A-Z}{3}[a-z]{2,17})? "))) {
		name = inputName;
	}
		else
	{
			name = "Uknown";
	}
	public void setSurname(String inputSurname) {
		Surname = surname;
	}
	public void setFaculty(String inputFaculty) {
		Faculty = faculty;
	}
	}
		
}
