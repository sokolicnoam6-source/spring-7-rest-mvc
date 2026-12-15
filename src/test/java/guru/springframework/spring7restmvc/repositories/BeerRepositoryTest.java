package guru.springframework.spring7restmvc.repositories;

import guru.springframework.spring7restmvc.bootstrap.BootstrapData;
import guru.springframework.spring7restmvc.entities.Beer;
import guru.springframework.spring7restmvc.model.BeerStyle;
import guru.springframework.spring7restmvc.services.BeerCsvServiceImpl;
import jakarta.validation.ConstraintViolationException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.context.annotation.Import;
import org.springframework.data.domain.Page;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Import({BootstrapData.class, BeerCsvServiceImpl.class})
class BeerRepositoryTest {

    @Autowired
    BeerRepository beerRepository;

    @Test
    void testGetBeerListByName() {
        Page<Beer> beerList = beerRepository.findAllByBeerNameIsLikeIgnoreCase("%IPA%", null);

        assertThat(beerList.getContent().size()).isEqualTo(336);
    }

    @Test
    void testGetBeerListByStyle() {
        Page<Beer> beerList = beerRepository.findAllByBeerStyle(BeerStyle.IPA, null);

        assertThat(beerList.getContent().size()).isEqualTo(548);
    }

    @Test
    void  testSaveBeerToLong() {

        assertThrows(ConstraintViolationException.class, () ->
                {
                    Beer savedBeer = beerRepository.save(Beer.builder()
                            .beerName("My Beer 13131313131313131313131313313131313131313131313131313131313133131313131313131331323232323")
                            .beerStyle(BeerStyle.PALE_ALE)
                            .upc("12345")
                            .price(new BigDecimal("12.22"))
                            .build());
                    beerRepository.flush();
                });
    }

    @Test
    void  testSaveBeer() {
        Beer savedBeer = beerRepository.save(Beer.builder()
                        .beerName("My Beer")
                        .beerStyle(BeerStyle.PALE_ALE)
                        .upc("12345")
                        .price(new BigDecimal("12.22"))
                .build());

        beerRepository.flush();

        assertThat(savedBeer).isNotNull();
        assertThat(savedBeer.getId()).isNotNull();
    }
}