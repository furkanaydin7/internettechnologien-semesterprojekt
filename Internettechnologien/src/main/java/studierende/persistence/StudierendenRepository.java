package studierende.persistence;

import java.util.ArrayList;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


// Implementiert Funktionen von JPA
@Repository
public interface StudierendenRepository extends JpaRepository<Student, Integer>{

	// Filter Studenten nach Name oder Studienrichtung
	List<Student> findByNameContainingAndStudienrichtungContaining(String name, String studienrichtung);
	
}
