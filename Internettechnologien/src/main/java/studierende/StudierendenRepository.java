package studierende;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Component;

@Component
public class StudierendenRepository {
	
	private List<Student> studierende = new ArrayList<>();
	
	public List<Student> getStudierende() {
		return studierende;
	}
	
	/* Speichert einen Studenten in die Liste. 
	 * Falls Student mit gleicher Matrikelnummer existiert, wird dieser ersetzt. 
	 */
	public void saveStudent(Student s) {
		Student removeOld = null;
		for (Student sOld : studierende) {
			if (sOld.getMatrikelnr() == s.getMatrikelnr()) {
				removeOld = sOld;
				break;
			}
		}
		if (removeOld != null) {
			studierende.remove(removeOld);
		}
		studierende.add(s);
	}
	
	public Student getStudentByMatrikelnr(int matrikelnr) {
		for (Student s : studierende) {
			if (s.getMatrikelnr() == matrikelnr) {
				return s;
			}
		}
		return null;
	}

}
