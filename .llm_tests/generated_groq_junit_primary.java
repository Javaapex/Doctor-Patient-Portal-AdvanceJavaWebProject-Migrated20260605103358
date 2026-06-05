package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.entity.User;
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
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.never;

@ExtendWith(MockitoExtension.class)
public class AdminLoginServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private AdminLoginServlet adminLoginServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("email")).thenReturn("admin@gmail.com");
        when(request.getParameter("password")).thenReturn("admin");
        when(request.getSession()).thenReturn(new HttpSession() {
            @Override
            public void setAttribute(String name, Object value) {
                // Mock session attribute setting
            }

            @Override
            public Object getAttribute(String name) {
                return null;
            }

            @Override
            public void removeAttribute(String name) {
                // Mock session attribute removal
            }

            @Override
            public Object getAttributeNames() {
                return null;
            }

            @Override
            public long getCreationTime() {
                return 0;
            }

            @Override
            public String getId() {
                return null;
            }

            @Override
            public long getLastAccessedTime() {
                return 0;
            }

            @Override
            public int getMaxInactiveInterval() {
                return 0;
            }

            @Override
            public void setMaxInactiveInterval(int interval) {
                // Mock session max inactive interval setting
            }

            @Override
            public HttpSessionContext getSessionContext() {
                return null;
            }

            @Override
            public Object getValue(String name) {
                return null;
            }

            @Override
            public Enumeration<String> getValues(String name) {
                return null;
            }

            @Override
            public void putValue(String name, Object value) {
                // Mock session value setting
            }

            @Override
            public void removeValue(String name) {
                // Mock session value removal
            }
        });
    }

    @Test
    public void testDoPost_AdminLoginSuccess() throws ServletException, IOException {
        adminLoginServlet.doPost(request, response);
        verify(response).sendRedirect("admin/index.jsp");
        verify(request.getSession()).setAttribute("adminObj", new User());
    }

    @Test
    public void testDoPost_AdminLoginFailure() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn("wrong@gmail.com");
        adminLoginServlet.doPost(request, response);
        verify(response).sendRedirect("admin_login.jsp");
        verify(request.getSession()).setAttribute("errorMsg", "Invalid Username or Password.");
    }

    @Test
    public void testDoPost_NullEmail() throws ServletException, IOException {
        when(request.getParameter("email")).thenReturn(null);
        assertThrows(NullPointerException.class, () -> adminLoginServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyPassword() throws ServletException, IOException {
        when(request.getParameter("password")).thenReturn("");
        adminLoginServlet.doPost(request, response);
        verify(response).sendRedirect("admin_login.jsp");
        verify(request.getSession()).setAttribute("errorMsg", "Invalid Username or Password.");
    }
}