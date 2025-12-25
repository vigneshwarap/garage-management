package com.codewithvicky.garageManagement.component;

import org.flywaydb.core.Flyway;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
public class FlywayConfiguration {

    @Bean(initMethod = "migrate")
    public Flyway flyway(DataSource dataSource) {
        System.out.println("🚀 Configuring Flyway...");

        Flyway flyway = Flyway.configure()
                .dataSource(dataSource)
                .locations("classpath:db/migration")
                .baselineOnMigrate(true)
                .validateOnMigrate(true)
                .cleanDisabled(true)
                .load();

        // Debug information
        var info = flyway.info();
        System.out.println("📊 Flyway Status:");
        System.out.println("   Total migrations found: " + info.all().length);
        System.out.println("   Applied migrations: " + info.applied().length);
        System.out.println("   Pending migrations: " + info.pending().length);

        // List all found migrations
        for (var migration : info.all()) {
            System.out.println("   - " + migration.getScript() +
                    " [" + migration.getState().getDisplayName() + "]");
        }

        if (info.all().length == 0) {
            System.err.println("⚠️  WARNING: No migration files found!");
            System.err.println("   Expected: src/main/resources/db/migration/V1__*.sql");
        }

        return flyway;
    }
}
