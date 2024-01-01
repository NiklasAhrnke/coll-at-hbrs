package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.dependency.StyleSheet;
import com.vaadin.flow.component.html.Label;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;

import com.vaadin.flow.data.binder.Binder;
import com.vaadin.flow.data.binder.ReadOnlyHasValue;
import com.vaadin.flow.router.BeforeEnterEvent;
import com.vaadin.flow.router.BeforeEnterObserver;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import javax.annotation.security.RolesAllowed;

import java.util.UUID;
import java.util.regex.Pattern;

@Route(value = "company/profile/:companyID", layout = ProfileLayout.class)
@RolesAllowed({Roles.STUDENT})
@StyleSheet("")
public class CompanyProfileView extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private String companyId;

    private final CompanyRepository companyRepository;

    private final Binder<Company> binder = new Binder<>(Company.class);

    @Override
    public String getPageTitle() {
        return "Test";
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        event.getRouteParameters().get("companyID").ifPresent(value -> this.companyId = value);

        createView();
    }

    public CompanyProfileView(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public void createView() {
        Pattern pattern = Pattern.compile(PatternType.getUUID_PATTERN());
        if(this.companyId == null || !pattern.matcher(this.companyId).matches() || !this.companyRepository.existsByCompanyId(UUID.fromString(this.companyId))) {
            //TODO Show Error Page
            Text text = new Text("Error!");
            this.getContent().add(text);
            return;
        }

        Company company = this.companyRepository.findCompanyByCompanyId(UUID.fromString(this.companyId));

        Label industryLabel = new Label();
        ReadOnlyHasValue<String> industry =
                new ReadOnlyHasValue<>(
                        industryLabel::setText);

        this.binder.forField(industry)
                .bind(Company::getIndustry, null);

        this.binder.setBean(company);
        this.binder.bindInstanceFields(this);

        this.getContent().add(industryLabel);
    }
}
