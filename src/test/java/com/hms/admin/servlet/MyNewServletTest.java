package com.hms.admin.servlet;

.hms.admin.servlet;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class MyNewServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @InjectMocks
    private MyNewServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getContextPath()).thenReturn("/context/path");
    }

    @Test
    public void testDoGet() throws ServletException, IOException {
        servlet.doGet(request, response);
        verify(response.getWriter()).append(anyString());
        assertEquals("/context/path", response.getHeader("Context-Path"));
    }

    @Test
    public void testDoGetNullRequest() throws ServletException, IOException {
        assertThrows(NullPointerException.class, () -> servlet.doGet(null, response));
    }

    @Test
    public void testDoGetEmptyContextPath() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn("");
        servlet.doGet(request, response);
        verify(response.getWriter()).append(anyString());
        assertEquals("", response.getHeader("Context-Path"));
    }

    @Test
    public void testDoPost() throws ServletException, IOException {
        servlet.doPost(request, response);
        verify(response.getWriter()).append(anyString());
        assertEquals("/context/path", response.getHeader("Context-Path"));
    }

    @Test
    public void testDoPostNullRequest() throws ServletException, IOException {
        assertThrows(NullPointerException.class, () -> servlet.doPost(null, response));
    }

    @Test
    public void testDoPostEmptyContextPath() throws ServletException, IOException {
        when(request.getContextPath()).thenReturn("");
        servlet.doPost(request, response);
        verify(response.getWriter()).append(anyString());
        assertEquals("", response.getHeader("Context-Path"));
    }
}