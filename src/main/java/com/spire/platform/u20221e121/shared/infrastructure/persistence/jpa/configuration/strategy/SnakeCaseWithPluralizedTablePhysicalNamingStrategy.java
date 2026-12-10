package com.spire.platform.u20221e121.shared.infrastructure.persistence.jpa.configuration.strategy;

import org.hibernate.boot.model.naming.Identifier;
import org.hibernate.boot.model.naming.PhysicalNamingStrategy;
import org.hibernate.engine.jdbc.env.spi.JdbcEnvironment;

import java.util.Locale;

import static io.github.encryptorcode.pluralize.Pluralize.pluralize;

/**
 * Converts database identifiers to snake case and pluralizes table names.
 *
 * @author u20221e121
 */
public class SnakeCaseWithPluralizedTablePhysicalNamingStrategy implements PhysicalNamingStrategy {

    /** Creates the SnakeCaseWithPluralizedTablePhysicalNamingStrategy base component. */
    public SnakeCaseWithPluralizedTablePhysicalNamingStrategy() {
    }


    /**
     * {@inheritDoc}
     */
    @Override
    public Identifier toPhysicalCatalogName(Identifier name, JdbcEnvironment environment) {
        return toSnakeCase(name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Identifier toPhysicalSchemaName(Identifier name, JdbcEnvironment environment) {
        return toSnakeCase(name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Identifier toPhysicalTableName(Identifier name, JdbcEnvironment environment) {
        if (name == null) {
            return null;
        }
        Identifier snakeCase = toSnakeCase(name);
        return Identifier.toIdentifier(pluralize(snakeCase.getText()), name.isQuoted());
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Identifier toPhysicalSequenceName(Identifier name, JdbcEnvironment environment) {
        return toSnakeCase(name);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public Identifier toPhysicalColumnName(Identifier name, JdbcEnvironment environment) {
        return toSnakeCase(name);
    }

    /**
     * Converts camel case and acronym boundaries without losing quoted identifiers.
     *
     * @param name logical identifier, possibly null
     * @return snake-case identifier, or null when no name was supplied
     */
    private Identifier toSnakeCase(Identifier name) {
        if (name == null) {
            return null;
        }
        String snakeCase = name.getText()
                .replaceAll("([A-Z]+)([A-Z][a-z])", "$1_$2")
                .replaceAll("([a-z0-9])([A-Z])", "$1_$2")
                .toLowerCase(Locale.ROOT);
        return Identifier.toIdentifier(snakeCase, name.isQuoted());
    }
}
