package br.com.rodnet.estoque;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
class RequestLoggingFilter implements Filter {

    private final ObjectMapper objectMapper;
    private final ObjectWriter prettyPrinter;

    RequestLoggingFilter(){
        this.objectMapper = new ObjectMapper();
        this.prettyPrinter = objectMapper.writerWithDefaultPrettyPrinter();
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;

        CachedBodyHttpServletRequest wrappedRequest = new CachedBodyHttpServletRequest(req);
        String body = wrappedRequest.getCachedAsString();
        if(!body.isEmpty()) body = prettyPrinter.writeValueAsString(objectMapper.readValue(body, Object.class));

        System.out.println(">>> Requisição recebida: " + req.getMethod() + " " + req.getRequestURI() + " | Body:\n " + body);

        chain.doFilter(wrappedRequest, response);
    }
}
