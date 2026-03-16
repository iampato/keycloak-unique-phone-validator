package com.example.keycloak.validators;

import org.keycloak.Config;
import org.keycloak.models.KeycloakSession;
import org.keycloak.models.KeycloakSessionFactory;
import org.keycloak.validate.ValidatorFactory;

public class UniquePhoneNumberValidatorFactory implements ValidatorFactory {

    @Override
    public String getId() {
        return UniquePhoneNumberValidator.ID;
    }

    @Override
    public UniquePhoneNumberValidator create(KeycloakSession session) {
        return new UniquePhoneNumberValidator();
    }

    @Override
    public void init(Config.Scope config) {}

    @Override
    public void postInit(KeycloakSessionFactory factory) {}

    @Override
    public void close() {}
}
