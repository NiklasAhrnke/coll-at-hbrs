package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.html.*;
import com.vaadin.flow.router.*;
import com.vaadin.flow.component.avatar.Avatar;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.server.StreamResource;
import com.vaadin.flow.theme.lumo.LumoUtility.Gap;
import com.vaadin.flow.component.details.Details;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.components.MainLayout;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.student.MainView;

import org.springframework.security.core.context.SecurityContextHolder;

import javax.annotation.security.RolesAllowed;
import java.io.ByteArrayInputStream;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.UUID;
import java.util.regex.Pattern;

@Route(value = "CompanyProfile/:companyId", layout = MainLayout.class)
@RolesAllowed({Roles.COMPANY, Roles.STUDENT})
public class CompanyProfil2View extends Composite<VerticalLayout> implements HasDynamicTitle, BeforeEnterObserver {

    private UUID advertisementId;

    private final CompanyRepository companyRepository;

    public CompanyProfil2View(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.companyProfil2View.title");
    }

    @Override
    public void beforeEnter(BeforeEnterEvent event) {
        String advertisementId = event.getRouteParameters().get("companyId").orElse(null);

        if(advertisementId != null && !advertisementId.isEmpty()) {
            this.advertisementId = UUID.fromString(advertisementId);
        }

        this.createView();
    }

    public void createView() {
        Pattern pattern = Pattern.compile(PatternType.getUUID_PATTERN());
        if(advertisementId == null || !pattern.matcher(advertisementId.toString()).matches() || !this.companyRepository.existsByCompanyId(advertisementId)) {

            if(SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_" + Roles.STUDENT))) {
                UI.getCurrent().navigate(MainView.class);

            } else if(SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream().anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_" + Roles.COMPANY))) {
                UI.getCurrent().navigate(CompanyMainView.class);
            }

            return;
        }

        Company company = this.companyRepository.findCompanyByCompanyId(advertisementId);

        VerticalLayout layoutColumn2 = new VerticalLayout();
        Avatar avatar = new Avatar();
        byte[] profilePicture = company.getUser().getPicture();

        if (profilePicture != null) {
            StreamResource streamResource = new StreamResource("profilePicture", () -> new ByteArrayInputStream(profilePicture));
            avatar.setImageResource(streamResource);
        }

        H1 h1 = new H1();
        H4 h4 = new H4();
        H6 h6 = new H6();
        Hr hr = new Hr();
        Paragraph textMedium = new Paragraph();
        HorizontalLayout layoutRow = new HorizontalLayout();
        Hr hr2 = new Hr();
        Hr hr3 = new Hr();
        Hr hr4 = new Hr();
        Hr hr5 = new Hr();
        HorizontalLayout layoutRow2 = new HorizontalLayout();
        getContent().setWidth("100%");
        getContent().getStyle().set("flex-grow", "1");
        layoutColumn2.setWidthFull();
        getContent().setFlexGrow(1.0, layoutColumn2);
        layoutColumn2.setWidth("100%");
        layoutColumn2.getStyle().set("flex-grow", "1");
        avatar.setName("Firstname Lastname");
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, avatar);
        avatar.setWidth("80px");
        avatar.setHeight("80px");
        h1.setText(company.getName());// verknüpfen
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, h1);
        h1.setWidth("max-content");
        h6.setText(company.getIndustry());// verknüpfen
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, h6);
        h6.setWidth("max-content");
        textMedium.setText(company.getUser().getDescription());//Beschreibung des Unternehmens
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, textMedium);
        textMedium.setWidth("500px");
        textMedium.setHeight("150px");
        textMedium.getStyle().set("font-size", "var(--lumo-font-size-m)");

        Span facebook = new Span(company.getSocialMediaFacebook());
        Span twitter = new Span(company.getSocialMediaX());
        Span insta = new Span(company.getSocialMediaInstagram());
        Span linkedin = new Span(company.getSocialMediaLinkedIn());
        Span xing = new Span(company.getSocialMediaXing());

        VerticalLayout content = new VerticalLayout(facebook, twitter, insta, linkedin, xing);
        content.setSpacing(false);
        content.setPadding(false);

        Details details = new Details("Social Media", content);
        details.setOpened(true);
        //buttonSecondary.setText("Button");
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, details);
        details.setWidth("min-content");

        //TODO Hier die Stern Icons hin
        NumberFormat format = new DecimalFormat("#.##");

        //DIE BEWERTUNG VON STERNEN
        if(company.getRating() < 0) {
            h4.setText(format.format(0));

        } else {
            h4.setText(format.format(company.getRating()));
        }

        HorizontalLayout header_buttons = new HorizontalLayout();

        /*stern1.setWidth("35px");
        stern2.setWidth("35px");
        stern3.setWidth("35px");
        stern4.setWidth("35px");
        stern5.setWidth("35px");

        header_buttons.add(stern1, stern2, stern3, stern4, stern4, stern5, h4);*/
        //header_buttons.setAlignItems(Alignment.END);
        layoutColumn2.setAlignSelf(FlexComponent.Alignment.CENTER, header_buttons);

        layoutRow.setWidthFull();
        layoutColumn2.setFlexGrow(1.0, layoutRow);
        layoutRow.addClassName(Gap.MEDIUM);
        layoutRow.setWidth("100%");
        layoutRow.getStyle().set("flex-grow", "1");
        layoutRow2.setWidthFull();
        layoutColumn2.setFlexGrow(1.0, layoutRow2);
        layoutRow2.addClassName(Gap.MEDIUM);
        layoutRow2.setWidth("100%");
        layoutRow2.getStyle().set("flex-grow", "1");
        getContent().add(layoutColumn2);
        layoutColumn2.add(avatar);
        layoutColumn2.add(h1);
        layoutColumn2.add(hr4);
        layoutColumn2.add(h6);
        layoutColumn2.add(hr);
        layoutColumn2.add(textMedium);
        layoutColumn2.add(hr3);
        layoutColumn2.add(details);
        layoutColumn2.add(layoutRow);
        layoutColumn2.add(hr2);
        layoutColumn2.add(layoutRow2);
        layoutColumn2.add(header_buttons);
        layoutColumn2.add(hr5);
    }
}