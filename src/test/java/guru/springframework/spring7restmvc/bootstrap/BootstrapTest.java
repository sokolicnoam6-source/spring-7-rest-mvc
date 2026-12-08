package guru.springframework.spring7restmvc.bootstrap;

import guru.springframework.spring7restmvc.repositories.BeerRepository;
import guru.springframework.spring7restmvc.repositories.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;


@DataJpaTest
class BootstrapTest {

    @Autowired
    BeerRepository beerRepository;

    @Autowired
    CustomerRepository customerRepository;

    BootstrapData bootstrap;


    @BeforeEach
    void setUp() {
        bootstrap = new BootstrapData(beerRepository, customerRepository);
    }
    @Test
    void testRun() throws Exception {
        bootstrap.run(null);

        assertThat(beerRepository.count()).isGreaterThan(0);
        assertThat(customerRepository.count()).isGreaterThan(0);

    }
}