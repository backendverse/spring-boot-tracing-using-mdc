package com.mdc.concept.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class UserService {

    public String getMyProfile(final String email) {
        log.info("Validating Email");

        if (email.length() > 5) {
            log.error("Validation Failed For Invalid User Email : {}", email);
            throw new RuntimeException("Invalid User Email");
        }

        log.info("Found User Profile Returning Data For Email : {}", email);
        return "Hello User! " + email.toUpperCase() + " This Is Your Profile Data";
    }

}
