# Unique Phone Number Validator for Keycloak

A Keycloak SPI (Service Provider Interface) that enforces uniqueness of the `phoneNumber` user attribute.

## Requirements

- Java 17+
- Maven 3.9+
- Keycloak 26+

## How It Works

When a user registers or updates their profile, this validator checks if the phone number is already in use by another account. If it is, the request fails with an error message.

## Build
```bash
mvn clean package -DskipTests
```

The JAR will be at `target/unique-phone-validator-1.0.0.jar`

## Deploy

### Docker
```bash
docker cp target/unique-phone-validator-1.0.0.jar <container_name>:/opt/keycloak/providers/
docker restart <container_name>
```

### Direct Server
```bash
cp target/unique-phone-validator-1.0.0.jar /opt/keycloak/providers/
/opt/keycloak/bin/kc.sh build
/opt/keycloak/bin/kc.sh start
```

## Attach Validator in Keycloak Admin Console

1. Go to **Realm settings → User profile → Attributes → phoneNumber**
2. Scroll to **Validations**
3. Click **Add validator**
4. Select **unique-phone-number**
5. Click **Save**

## Error Message

> "Phone number is already registered to another account"
