package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.admin.model.Doctor;
import com.hms.admin.model.Log;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorLogoutServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private DoctorLogoutServlet doctorLogoutServlet;

    @BeforeEach
    public void setup() {
        when(request.getSession()).thenReturn(mock(HttpSession.class));
    }

    @Test
    public void testDoGet_DoctorLogout() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        when(request.getSession().getAttribute("doctorObj")).thenReturn(new Doctor());

        // When
        doctorLogoutServlet.doGet(request, response);

        // Then
        verify(request.getSession()).removeAttribute("doctorObj");
        verify(request.getSession()).setAttribute(anyString(), anyString());
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    public void testDoGet_NoDoctorObj() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(mock(HttpSession.class));
        when(request.getSession().getAttribute("doctorObj")).thenReturn(null);

        // When
        doctorLogoutServlet.doGet(request, response);

        // Then
        verify(request.getSession()).removeAttribute("doctorObj");
        verify(request.getSession()).setAttribute(anyString(), anyString());
        verify(response).sendRedirect("doctor_login.jsp");
    }

    @Test
    public void testDoGet_NullSession() throws ServletException, IOException {
        // Given
        when(request.getSession()).thenReturn(null);

        // When
        assertThrows(NullPointerException.class, () -> doctorLogoutServlet.doGet(request, response));

        // Then
        verify(request, never()).getSession();
    }

    @Test
    public void testDoGet_NullResponse() throws ServletException {
        // Given
        when(request.getSession()).thenReturn(mock(HttpSession.class));

        // When
        assertThrows(NullPointerException.class, () -> doctorLogoutServlet.doGet(request, null));

        // Then
        verify(request, never()).getSession();
    }
}