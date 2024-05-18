package studierende;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;
import studierende.persistence.Student;
import studierende.persistence.StudierendenRepository;


@SpringBootApplication
public class InternettechnologienApplication {
	
	@Autowired
	private StudierendenRepository studierendenRepository;

	public static void main(String[] args) {
		SpringApplication.run(InternettechnologienApplication.class, args);
	}

}
