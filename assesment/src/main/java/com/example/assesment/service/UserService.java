package com.example.assesment.service;

import com.example.assesment.dto.UserDTO;
import com.example.assesment.model.*;
import com.example.assesment.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Arrays;
import java.util.List;

@Service
@RequiredArgsConstructor
@CacheConfig(cacheNames = "users")
public class UserService implements IUserService{

    private final UserRepository userRepository;
    private final WebClient webClient = WebClient.create("https://dummyjson.com");

    private static final Logger logger = LoggerFactory.getLogger(UserService.class);

    // Load users from external API into H2
    @Override
    public List<User> loadUsers() {
        logger.info("Fetching users from external API...");
        UsersResponse response = webClient.get()
                .uri("/users")
                .retrieve()
                .bodyToMono(UsersResponse.class)
                .block();

        if (response != null && response.users != null) {
            logger.info("Received {} users from external API", response.users.length);
            List<User> users = Arrays.stream(response.users)
                    .map(this::mapDtoToUser)
                    .toList();

            userRepository.saveAll(users);
            logger.info("Saved {} users into H2 in-memory database", users.size());
            return users;
        }

        logger.warn("No users received from external API");
        return List.of();
    }

    @Override
    @Cacheable(value = "userSearch", key = "#text.toLowerCase()")
    public List<User> searchUsers(String text) {
        logger.info("Searching users with text: '{}'", text);
        List<User> users = userRepository.searchByText(text.toLowerCase());
        logger.info("Found {} users matching search text '{}'", users.size(), text);
        return users;
    }

    @Override
    @Cacheable(key = "#id")
    public User findById(Long id) {
        logger.info("Fetching user by ID: {}", id);
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            logger.info("User found: {} {}", user.getFirstName(), user.getLastName());
        } else {
            logger.warn("User not found with ID: {}", id);
        }
        return user;
    }

    @Override
    @Cacheable(key = "#email.toLowerCase()")
    public User findByEmail(String email) {
        logger.info("Fetching user by email: {}", email);
        User user = userRepository.findByEmail(email).orElse(null);
        if (user != null) {
            logger.info("User found: {} {}", user.getFirstName(), user.getLastName());
        } else {
            logger.warn("User not found with email: {}", email);
        }
        return user;
    }

    // DTO for parsing API response
    private static class UsersResponse {
        public UserDTO[] users;
    }

    private User mapDtoToUser(UserDTO u) {
        logger.debug("Mapping UserDTO to User entity: {} {}", u.firstName, u.lastName);

        User user = new User();
        user.setId(u.id);
        user.setFirstName(u.firstName);
        user.setLastName(u.lastName);
        user.setMaidenName(u.maidenName);
        user.setAge(u.age);
        user.setGender(u.gender);
        user.setEmail(u.email);
        user.setPhone(u.phone);
        user.setUsername(u.username);
        user.setPassword(u.password);
        user.setBirthDate(u.birthDate);
        user.setImage(u.image);
        user.setBloodGroup(u.bloodGroup);
        user.setHeight(u.height);
        user.setWeight(u.weight);
        user.setEyeColor(u.eyeColor);
        user.setEin(u.ein);
        user.setSsn(u.ssn);
        user.setUserAgent(u.userAgent);
        user.setUniversity(u.university);
        user.setRole(u.role);

        if (u.hair != null) {
            user.setHair(new Hair(u.hair.color, u.hair.type));
        }

        if (u.address != null) {
            Coordinates coordinates = null;
            if (u.address.coordinates != null) {
                coordinates = new Coordinates(u.address.coordinates.lat, u.address.coordinates.lng);
            }
            user.setAddress(new Address(
                    u.address.address,
                    u.address.city,
                    u.address.state,
                    u.address.stateCode,
                    u.address.postalCode,
                    u.address.country,
                    coordinates
            ));
        }

        if (u.bank != null) {
            user.setBank(new Bank(
                    u.bank.cardExpire,
                    u.bank.cardNumber,
                    u.bank.cardType,
                    u.bank.currency,
                    u.bank.iban
            ));
        }

        if (u.company != null) {
            Coordinates companyCoordinates = null;
            if (u.company.companyAddress != null && u.company.companyAddress.coordinates != null) {
                companyCoordinates = new Coordinates(
                        u.company.companyAddress.coordinates.lat,
                        u.company.companyAddress.coordinates.lng
                );
            }
            CompanyAddress companyAddress = null;
            if (u.company.companyAddress != null) {
                companyAddress = new CompanyAddress(
                        u.company.companyAddress.address,
                        u.company.companyAddress.city,
                        u.company.companyAddress.state,
                        u.company.companyAddress.stateCode,
                        u.company.companyAddress.postalCode,
                        u.company.companyAddress.country,
                        companyCoordinates
                );
            }
            user.setCompany(new Company(
                    u.company.department,
                    u.company.name,
                    u.company.title,
                    companyAddress
            ));
        }

        if (u.crypto != null) {
            user.setCrypto(new Crypto(
                    u.crypto.coin,
                    u.crypto.wallet,
                    u.crypto.network
            ));
        }

        return user;
    }
}
