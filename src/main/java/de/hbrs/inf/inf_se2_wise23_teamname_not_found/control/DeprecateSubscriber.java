package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;

public class DeprecateSubscriber {

    public User updateDeprecated(User user) {
        // change users status to inactive
        user.setDeprecated(true);
        return user;
    }
}
