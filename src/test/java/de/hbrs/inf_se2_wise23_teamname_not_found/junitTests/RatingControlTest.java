package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import com.vaadin.flow.component.icon.Icon;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RatingControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Bewertungen;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.RatingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.mockito.Spy;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RatingControlTest {

    @Spy
    private RatingRepository ratingRepository;

    @InjectMocks
    private RatingControl ratingControl = new RatingControl(ratingRepository);

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("RatingControl setStars sets stars")
    @Test
    public void testSetStars() {
        Bewertungen bewertungen = new Bewertungen();
        bewertungen.setRating(3);
        Icon[] stars = new Icon[5];
        for (int i = 0; i < stars.length; i++) {
            stars[i] = new Icon();
        }
        Mockito.when(ratingRepository.findBewertungenByStudentIDAndCompanyID(Mockito.any(), (Mockito.any()))).thenReturn(bewertungen);
        ratingControl.setStars(stars, new UUID(12,12), new UUID(12,12));
        assertEquals("#0BA1E2", stars[0].getColor());
        assertEquals("#0BA1E2", stars[1].getColor());
        assertEquals("#0BA1E2", stars[2].getColor());
        assertEquals("grey", stars[3].getColor());
        assertEquals("grey", stars[4].getColor());
    }

    @DisplayName("RatingControl ratingStars sets stars and saves rating")
    @Test
    public void testRatingStars() {
        Bewertungen bewertungen = new Bewertungen();
        bewertungen.setRating(3);
        Icon[] stars = new Icon[5];
        for (int i = 0; i < stars.length; i++) {
            stars[i] = new Icon();
        }
        Mockito.when(ratingRepository.findBewertungenByStudentIDAndCompanyID(Mockito.any(), (Mockito.any()))).thenReturn(bewertungen);
        ratingControl.ratingStars(stars, 2, new UUID(12,12), new UUID(12,12));
        assertEquals("#0BA1E2", stars[0].getColor());
        assertEquals("#0BA1E2", stars[1].getColor());
        assertEquals("#0BA1E2", stars[2].getColor());
        assertEquals("grey", stars[3].getColor());
        assertEquals("grey", stars[4].getColor());
        assertEquals(3, bewertungen.getRating());
    }

    @DisplayName("RatingControl durchschnitt average")
    @Test
    public void testDurchschnitt() {
        Bewertungen bewertungen = new Bewertungen();
        bewertungen.setRating(3);
        Mockito.when(ratingRepository.findAllByCompanyID(Mockito.any())).thenReturn(java.util.List.of(bewertungen));
        assertEquals(3, ratingControl.durchschnitt(new UUID(12,12)));
    }




}
