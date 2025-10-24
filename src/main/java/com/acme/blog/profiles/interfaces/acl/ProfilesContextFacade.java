package com.acme.blog.profiles.interfaces.acl;

/**
 * ProfilesContextFacade
 */
public interface ProfilesContextFacade {
    /**
     * Create a new profile
     * @param firstName The first name
     * @param lastName The last name
     * @param email The email address
     * @param street The street address
     * @param number The street number
     * @param city The city
     * @param postalCode The postal code
     * @param country The country
     * @param userId The user ID
     * @return The profile ID
     */
    Long createProfile(String firstName, String lastName, String email, String street, String number, String city, String postalCode, String country, Long userId);

    /**
     * Fetch a profile ID by email
     * @param email The email address
     * @return The profile ID
     */
    Long fetchProfileIdByEmail(String email);

    /**
     * Fetch an author full name by user ID
     * @param userId The user ID
     * @return The author full name
     */
    String fetchAuthorFullNameByUserId(Long userId);
}
