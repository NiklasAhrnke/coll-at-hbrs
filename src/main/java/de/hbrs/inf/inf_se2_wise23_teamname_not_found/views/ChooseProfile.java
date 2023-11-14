package de.hbrs.inf.inf_se2_wise23_teamname_not_found.views;

import com.vaadin.flow.component.Composite;
import com.vaadin.flow.component.Text;
import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HasDynamicTitle;
import com.vaadin.flow.router.Route;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.Utils.Roles;

import javax.annotation.security.RolesAllowed;

@Route("profile/create")
@RolesAllowed({Roles.CREATE_PROFILE})
public class ChooseProfile extends Composite<VerticalLayout> implements HasDynamicTitle {

    @Override
    public String getPageTitle() {
        return this.getTranslation("view.chooseProfile.title");
    }

    public ChooseProfile() {
        HorizontalLayout header = new HorizontalLayout(); //Header
        Image image = new Image("/static/images/Logo.png", "Logo");
        image.setHeight("100px");
        image.setWidth("100px");
        header.add(image);

        HorizontalLayout main = new HorizontalLayout();

        VerticalLayout left = new VerticalLayout();
        Text text1 = new Text("Student Profile");
        Button submit1 = new Button();
        submit1.setText("Submit");
        left.add(text1, submit1);
        submit1.addClickListener(event -> this.navigateToCreateStudentProfile());

        VerticalLayout right = new VerticalLayout();
        Text text2 = new Text("Company Profile");
        Button submit2 = new Button();
        submit2.setText("Submit");
        right.add(text2, submit2);
        submit2.addClickListener(event -> this.navigateToCreateCompanyProfile());

        left.setAlignItems(FlexComponent.Alignment.CENTER);
        right.setAlignItems(FlexComponent.Alignment.CENTER);

        main.add(left, right);
        main.setSizeFull();

        this.getContent().add(header);
        this.getContent().add(main);
    }

    private void navigateToCreateStudentProfile() {
        UI.getCurrent().navigate(CreateStudentProfile.class);
    }

    private void navigateToCreateCompanyProfile() {
        UI.getCurrent().navigate(CreateCompanyProfile.class);
    }
}
