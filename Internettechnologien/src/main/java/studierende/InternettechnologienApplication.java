package studierende;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import einheit1.Customer;
import einheit1.CustomerRepository;
import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class InternettechnologienApplication {
	
	@Autowired
	private CustomerRepository customerRepository;

	public static void main(String[] args) {
		SpringApplication.run(InternettechnologienApplication.class, args);
	}
	
	@PostConstruct
	public void createTestData() {
		Customer c = new Customer();
		c.setId("123");
		c.setName("Hans");
		
		customerRepository.addCustomer(c);
	}

}
