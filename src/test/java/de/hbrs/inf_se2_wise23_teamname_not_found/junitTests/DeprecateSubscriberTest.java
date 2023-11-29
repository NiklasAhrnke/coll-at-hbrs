package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.DeprecateSubscriber;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.helger.commons.mock.CommonsAssert.assertEquals;

public class DeprecateSubscriberTest {
    private DeprecateSubscriber deprecateSubscriber;
    private User user;

    @BeforeEach
    public void setup() {
        user = new User();
        deprecateSubscriber = new DeprecateSubscriber();
    }

    @DisplayName("DeprecateSubscriber updates user to deprecated")
    @Test
    public void testUpdateDeprecated() {
        assertEquals(true, deprecateSubscriber.updateDeprecated(user).getDeprecated());
    }
}
