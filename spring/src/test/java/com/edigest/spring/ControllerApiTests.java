package com.edigest.spring;

import com.edigest.spring.Controller.Login_Controller;
import com.edigest.spring.Controller.SignupController;
import com.edigest.spring.Entity.Login_Entity;
import com.edigest.spring.Entity.Signup_Entity;
import com.edigest.spring.Service.Controller_call_Service_Login;
import com.edigest.spring.Service.Controller_call_Service_Signup;
import com.edigest.spring.dto.LoginRequest;
import com.edigest.spring.dto.SignupRequest;
import com.edigest.spring.dto.SignupUpdateRequest;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class ControllerApiTests {

    @Test
    void signupRootShouldReturnAllProfiles() {
        Controller_call_Service_Signup signupService = mock(Controller_call_Service_Signup.class);
        SignupController controller = new SignupController();
        ReflectionTestUtils.setField(controller, "Signup", signupService);

        Signup_Entity signup = new Signup_Entity();
        signup.setFirstName("Abdul");
        signup.setLastName("Khan");
        signup.setEmail("abdul@example.com");
        when(signupService.getAll()).thenReturn(List.of(signup));

        ResponseEntity<List<Signup_Entity>> response = controller.getall();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().size());
        assertEquals("abdul@example.com", response.getBody().get(0).getEmail());
    }

    @Test
    void signupShouldCreateLinkedProfile() {
        Controller_call_Service_Signup signupService = mock(Controller_call_Service_Signup.class);
        SignupController controller = new SignupController();
        ReflectionTestUtils.setField(controller, "Signup", signupService);

        SignupRequest request = new SignupRequest();
        request.setUsername("abdul");
        request.setPassword("secret");
        request.setFirstName("Abdul");
        request.setLastName("Khan");
        request.setEmail("abdul@example.com");

        Signup_Entity saved = new Signup_Entity();
        saved.setFirstName("Abdul");
        saved.setLastName("Khan");
        saved.setEmail("abdul@example.com");
        when(signupService.createSignup(any(SignupRequest.class))).thenReturn(saved);

        ResponseEntity<Signup_Entity> response = controller.create(request);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("abdul@example.com", response.getBody().getEmail());
    }

    @Test
    void signupForUserShouldReturnSingleProfile() {
        Controller_call_Service_Signup signupService = mock(Controller_call_Service_Signup.class);
        SignupController controller = new SignupController();
        ReflectionTestUtils.setField(controller, "Signup", signupService);

        Signup_Entity signup = new Signup_Entity();
        signup.setFirstName("Abdul");
        signup.setLastName("Khan");
        signup.setEmail("abdul@example.com");
        when(signupService.getEntryForUser("abdul")).thenReturn(Optional.of(signup));

        ResponseEntity<Signup_Entity> response = controller.getSignupEntryOFUser("abdul");

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Abdul", response.getBody().getFirstName());
    }

    @Test
    void loginEndpointShouldRejectInvalidCredentials() {
        Controller_call_Service_Login loginService = mock(Controller_call_Service_Login.class);
        Login_Controller controller = new Login_Controller();
        ReflectionTestUtils.setField(controller, "Login", loginService);

        LoginRequest request = new LoginRequest();
        request.setUsername("abdul");
        request.setPassword("bad-password");

        when(loginService.authenticate("abdul", "bad-password")).thenReturn(false);

        ResponseEntity<Map<String, String>> response = controller.login(request);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid username or password", response.getBody().get("message"));
    }

    @Test
    void deleteUserShouldCascadeWhenServiceDeletesAccount() {
        Controller_call_Service_Login loginService = mock(Controller_call_Service_Login.class);
        Login_Controller controller = new Login_Controller();
        ReflectionTestUtils.setField(controller, "Login", loginService);

        when(loginService.deleteByUsername(eq("abdul"))).thenReturn(true);

        ResponseEntity<Void> response = controller.delete("abdul");

        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void passwordUpdateShouldRejectMismatchedUserNames() {
        Controller_call_Service_Login loginService = mock(Controller_call_Service_Login.class);
        Login_Controller controller = new Login_Controller();
        ReflectionTestUtils.setField(controller, "Login", loginService);

        LoginRequest request = new LoginRequest();
        request.setUsername("other-user");
        request.setPassword("new-secret");

        ResponseEntity<Login_Entity> response = controller.updatePassword("abdul", request);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
    }

    @Test
    void updateSignupShouldReturnConflictForDuplicateEmail() {
        Controller_call_Service_Signup signupService = mock(Controller_call_Service_Signup.class);
        SignupController controller = new SignupController();
        ReflectionTestUtils.setField(controller, "Signup", signupService);

        SignupUpdateRequest request = new SignupUpdateRequest();
        request.setFirstName("Abdul");
        request.setLastName("Khan");
        request.setEmail("abdul@example.com");

        when(signupService.updateEntryForUser(eq("abdul"), any(SignupUpdateRequest.class)))
                .thenThrow(new IllegalArgumentException("Email already exists"));

        ResponseEntity<Signup_Entity> response = controller.update("abdul", request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
    }
}
