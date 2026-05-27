import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class Q17 {

	@Mock
	ProductRepository repo;

	@InjectMocks
	ProductService service;

	@Test
	void getByIdReturnsProduct() {
		Product sample = new Product();
		sample.setName("Laptop");

		when(repo.findById(1L)).thenReturn(Optional.of(sample));

		assertEquals("Laptop", service.getById(1L).getName());
	}

}
