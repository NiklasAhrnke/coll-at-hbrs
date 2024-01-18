package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.icon.Icon;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Bewertungen;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.RatingRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
@AllArgsConstructor
public class RatingControl {
    @Autowired
    private RatingRepository ratingRepository;

    public void setStars(Icon[] stars, UUID studentID, UUID companyID){
        Bewertungen bewertungen = ratingRepository.findBewertungenByStudentIDAndCompanyID(studentID, companyID);
        int rating = 0;
        if(bewertungen != null) {
            rating = bewertungen.getRating();
        }
        for(int j = 0; j < stars.length; j++) {
            if(j <= (rating-1)) {
                stars[j].setColor("#0BA1E2");
            } else {
                stars[j].setColor("grey");
            }
        }
    }
    public void ratingStars(Icon[] stars, int i, UUID studentID, UUID companyID) {



        for(int j = 0; j < stars.length; j++) {
            if(j <= i) {
                stars[j].setColor("#0BA1E2");
            } else {
                stars[j].setColor("grey");
            }
        }

        Bewertungen bewertungen = ratingRepository.findBewertungenByStudentIDAndCompanyID(studentID, companyID);
        if(bewertungen == null) {
            bewertungen = new Bewertungen();
            bewertungen.setRating(i+1);
            bewertungen.setCompanyID(companyID);
            bewertungen.setStudentID(studentID);

        } else {
            bewertungen.setRating(i+1);
        }

        ratingRepository.save(bewertungen);

    }

    public double durchschnitt(UUID companyID) {
        List<Bewertungen> bewertungenList = ratingRepository.findAllByCompanyID(companyID);
        double rating = 0;
        if(bewertungenList.isEmpty()) {
            return 0;
        }
        for(Bewertungen bewertungen : bewertungenList) {
            rating += bewertungen.getRating();
        }
        rating = rating/ bewertungenList.size();
        System.out.println(rating);
        return rating;
    }
}
