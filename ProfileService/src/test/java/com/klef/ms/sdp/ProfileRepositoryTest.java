package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;

import com.klef.ms.sdp.entity.Profile;
import com.klef.ms.sdp.repository.ProfileRepository;

@DataJpaTest
@AutoConfigureTestDatabase(
replace = AutoConfigureTestDatabase.Replace.NONE
)
public class ProfileRepositoryTest {

@Autowired
private ProfileRepository repository;
// =========================================================
// TEST CASE 1: FIND ALL PROFILES
// =========================================================
@Test
void testFindAllProfiles() {
    List<Profile> profiles = repository.findAll();
    assertNotNull(profiles);
    System.out.println("Total Profiles: " + profiles.size());
}
// =========================================================
// TEST CASE 2: FIND PROFILE BY ID
// =========================================================
@Test
void testFindProfileById() {
    Optional<Profile> profile = repository.findById(1L);
    assertTrue(
            profile.isPresent(),
            "Profile with ID 1 must exist in the test database"
    );
    assertEquals(1L, profile.get().getId());
    System.out.println("Profile ID: " + profile.get().getId());
    System.out.println("Name: " + profile.get().getFullName());
    System.out.println("Email: " + profile.get().getEmail());
}
// =========================================================
// TEST CASE 3: FIND PROFILE BY EMAIL
//
// Assumes ProfileRepository defines findByEmail().
// =========================================================
@Test
void testFindProfileByEmail() {
    Optional<Profile> profile =
            repository.findByEmail("hema@gmail.com");
    assertTrue(
            profile.isPresent(),
            "Profile with this email must exist in the test database"
    );
    assertEquals(
            "hema@gmail.com",
            profile.get().getEmail()
    );
    System.out.println("Email: " + profile.get().getEmail());
    System.out.println("Role: " + profile.get().getRole());
}
// =========================================================
// TEST CASE 4: INVALID EMAIL
// =========================================================
@Test
void testFindProfileByInvalidEmail() {
    Optional<Profile> profile =
            repository.findByEmail("notfound@gmail.com");
    assertFalse(
            profile.isPresent(),
            "A nonexistent email should not return a profile"
    );
    System.out.println("Invalid email correctly returned no profile");
}
// =========================================================
// TEST CASE 5: DATABASE CONNECTION
// =========================================================
@Test
void testDatabaseConnection() {
    long count = repository.count();
    assertTrue(count >= 0);
    System.out.println("Total Profiles in Database: " + count);
}
// =========================================================
// TEST CASE 6: PROFILE DETAILS
// =========================================================
@Test
void testProfileDetails() {
    Optional<Profile> profile = repository.findById(1L);
    assertTrue(
            profile.isPresent(),
            "Profile with ID 1 must exist in the test database"
    );
    Profile foundProfile = profile.get();
    assertNotNull(foundProfile.getFullName());
    assertNotNull(foundProfile.getEmail());
    assertNotNull(foundProfile.getRole());
    System.out.println("Name: " + foundProfile.getFullName());
    System.out.println("Email: " + foundProfile.getEmail());
    System.out.println("Role: " + foundProfile.getRole());
    System.out.println("Skills: " + foundProfile.getSkills());
    System.out.println("Experience: " + foundProfile.getExperience());
}
// =========================================================
// TEST CASE 7: TOTAL PROFILE COUNT
// =========================================================
@Test
void testTotalProfileCount() {
    long count = repository.count();
    assertTrue(
            count >= 0,
            "Profile count should not be negative"
    );
    System.out.println("Total Profiles: " + count);
}

}