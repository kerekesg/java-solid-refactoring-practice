package com.cleancode.srp.refactored;

/**
 * REFACTORED: Each class now has a single responsibility
 * UserService orchestrates the workflow but delegates specific tasks
 */
public class UserService {
    private final UserValidator validator;
    private final UserRepository repository;
    private final EmailService emailService;
    private final Logger logger;

    public UserService(UserValidator validator, UserRepository repository, 
                       EmailService emailService, Logger logger) {
        this.validator = validator;
        this.repository = repository;
        this.emailService = emailService;
        this.logger = logger;
    }

    public void createUser(User user) {
        validator.validate(user);
        repository.save(user);
        emailService.sendWelcomeEmail(user);
        logger.log("User created: " + user.getName());
    }

    public static void main(String[] args) {
        UserValidator validator = new UserValidator();
        UserRepository repository = new UserRepository();
        EmailService emailService = new EmailService();
        Logger logger = new Logger();

        UserService service = new UserService(validator, repository, emailService, logger);
        User user = new User("John Doe", "john@example.com");
        service.createUser(user);
    }
}
