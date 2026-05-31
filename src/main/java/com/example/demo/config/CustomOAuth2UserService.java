package com.example.demo.config;

import com.example.demo.model.User;
import com.example.demo.security.CustomUserDetails;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    @Autowired
    private UserService userService;
@Override
public OAuth2User loadUser(OAuth2UserRequest request) {
    OAuth2User oAuth2User = super.loadUser(request);
    Map<String, Object> attributes = oAuth2User.getAttributes();

    String email = (String) attributes.get("email");
    String name = (String) attributes.getOrDefault("name", "Google User");

    Optional<User> optionalUser = userService.findByEmail(email);
    User user;

    if (optionalUser.isPresent()) {
        user = optionalUser.get();
    } else {
        user = new User();
        user.setEmail(email);
        user.setUsername(name);
        user.setPassword("oauth2user");
        user.setProvider("GOOGLE");

        userService.register(user);
    }

    return new CustomOAuth2User(user, attributes);
}

}
