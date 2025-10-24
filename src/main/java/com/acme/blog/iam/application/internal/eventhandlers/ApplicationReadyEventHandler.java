package com.acme.blog.iam.application.internal.eventhandlers;

import com.acme.blog.iam.domain.model.commands.CreateAdminUserCommand;
import com.acme.blog.iam.domain.model.commands.SeedRolesCommand;
import com.acme.blog.iam.domain.model.queries.GetUserByUsernameQuery;
import com.acme.blog.iam.domain.services.RoleCommandService;
import com.acme.blog.iam.domain.services.UserCommandService;
import com.acme.blog.iam.domain.services.UserQueryService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Service;

import java.sql.Timestamp;

/**
 * Event handler for the ApplicationReadyEvent.
 * <p>
 *  This event is triggered when the application is ready to serve requests.
 *  It is used to seed the roles in the database.
 * </p>
 */
@Service
public class ApplicationReadyEventHandler {
    private final RoleCommandService roleCommandService;
    private final UserCommandService userCommandService;
    private final UserQueryService userQueryService;
    private static final Logger LOGGER = LoggerFactory.getLogger(ApplicationReadyEventHandler.class);

    /**
     * Constructor.
     *
     * @param roleCommandService the {@link RoleCommandService} role command service.
     * @param userCommandService the {@link UserCommandService} user command service.
     */
    public ApplicationReadyEventHandler(RoleCommandService roleCommandService, UserCommandService userCommandService, UserQueryService userQueryService) {
        this.roleCommandService = roleCommandService;
        this.userCommandService = userCommandService;
        this.userQueryService = userQueryService;
    }

    /**
     * Event listener for the ApplicationReadyEvent.
     * <p>
     *     This method is triggered when the application is ready to serve requests.
     *     It is used to seed the roles in the database.
     * </p>
     *
     * @param event the {@link ApplicationReadyEvent} event.
     */
    @EventListener
    public void on(ApplicationReadyEvent event) {
        var applicationName = event.getApplicationContext().getId();
        LOGGER.info("Starting to verify if roles seeding is needed for {} at {}", applicationName, currentTimestamp());
        var seedRolesCommand = new SeedRolesCommand();
        roleCommandService.handle(seedRolesCommand);
        LOGGER.info("Roles seeding verification finished for {} at {}", applicationName, currentTimestamp());
        LOGGER.info("Starting to verify if admin user creation is needed for {} at {}", applicationName, currentTimestamp());
        var getUserByUsernameQuery = new GetUserByUsernameQuery("admin");
        var user = userQueryService.handle(getUserByUsernameQuery);
        if (user.isEmpty()) {
            var createAdminUserCommand = new CreateAdminUserCommand();
            userCommandService.handle(createAdminUserCommand);
            LOGGER.info("Admin user creation verification finished for {} at {}", applicationName, currentTimestamp());
        } else {
            LOGGER.info("Admin user already exists for {} at {}", applicationName, currentTimestamp());
        }
    }

    /**
     * Get the current timestamp.
     *
     * @return the current timestamp.
     */
    private Timestamp currentTimestamp() {
        return new Timestamp(System.currentTimeMillis());
    }
}
