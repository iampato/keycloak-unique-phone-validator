package com.example.keycloak.validators;

import org.keycloak.models.KeycloakSession;
import org.keycloak.models.RealmModel;
import org.keycloak.models.UserModel;
import org.keycloak.validate.SimpleValidator;
import org.keycloak.validate.ValidationContext;
import org.keycloak.validate.ValidationError;
import org.keycloak.validate.ValidatorConfig;

import java.util.List;
import java.util.stream.Collectors;

public class UniquePhoneNumberValidator implements SimpleValidator {

    public static final String ID = "unique-phone-number";

    @Override
    public String getId() {
        return ID;
    }

    @Override
    public ValidationContext validate(Object value, String inputHint,
                                      ValidationContext context,
                                      ValidatorConfig config) {

        KeycloakSession session = context.getSession();
        String phoneNumber = (String) value;

        if (phoneNumber == null || phoneNumber.isBlank()) {
            return context;
        }

        // Get realm from session
        RealmModel realm = session.getContext().getRealm();

        List<UserModel> existingUsers = session.users()
            .searchForUserByUserAttributeStream(realm, "phoneNumber", phoneNumber)
            .collect(Collectors.toList());

        // Get current user from session context
        UserModel currentUser = session.getContext().getAuthenticationSession() != null
            ? null
            : session.users().getUserById(realm,
                session.getContext().getAuthenticationSession() != null
                    ? session.getContext().getAuthenticationSession().getAuthenticatedUser().getId()
                    : null);

        boolean isDuplicate = existingUsers.stream()
            .anyMatch(u -> currentUser == null ||
                          !u.getId().equals(currentUser.getId()));

        if (isDuplicate) {
            context.addError(new ValidationError(
                ID,
                inputHint,
                "Phone number is already registered to another account"
            ));
        }

        return context;
    }
}
