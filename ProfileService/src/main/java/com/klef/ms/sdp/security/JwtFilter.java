	package com.klef.ms.sdp.security;
	
	import java.io.IOException;
	
	import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
	import org.springframework.security.core.context.SecurityContextHolder;
	import org.springframework.security.core.userdetails.UserDetails;
	import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
	import org.springframework.stereotype.Component;
	import org.springframework.web.filter.OncePerRequestFilter;
	
	import com.klef.ms.sdp.service.ProfileService;
	
	import jakarta.servlet.FilterChain;
	import jakarta.servlet.ServletException;
	import jakarta.servlet.http.HttpServletRequest;
	import jakarta.servlet.http.HttpServletResponse;
	
	@Component
	public class JwtFilter extends OncePerRequestFilter {
	
	    @Autowired
	    private JwtUtil jwtUtil;
	
	    @Autowired
	    private ProfileService service;
	
	
	    @Override
	    protected void doFilterInternal(
	            HttpServletRequest request,
	            HttpServletResponse response,
	            FilterChain chain)
	            throws ServletException, IOException {
	
	        String path = request.getServletPath();
	
	
	        boolean isPublicEndpoint =
	                path.equals("/profile/")
	                || path.equals("/profile/test")
	                || path.equals("/profile/add")
	                || path.equals("/auth/login")
	                || path.startsWith("/swagger-ui")
	                || path.startsWith("/v3/api-docs");
	
	
	        // Public endpoints
	        if (isPublicEndpoint) {
	
	            chain.doFilter(request, response);
	            return;
	        }
	
	
	        // Read Authorization header
	        String header =
	                request.getHeader("Authorization");
	
	
	        // Check Bearer token
	        if (header == null
	                || !header.startsWith("Bearer ")) {
	
	            sendErrorResponse(
	                    response,
	                    401,
	                    "Authorization header is missing or invalid"
	            );
	
	            return;
	        }
	
	
	        String token =
	                header.substring(7).trim();
	
	
	        try {
	
	            // Extract email
	            String username =
	                    jwtUtil.extractUsername(token);
	
	
	            // Check whether authentication already exists
	            if (SecurityContextHolder
	                    .getContext()
	                    .getAuthentication() == null) {
	
	
	                // Load profile from database
	                UserDetails userDetails =
	                        service.loadUserByUsername(username);
	
	
	                // Validate JWT
	                if (userDetails != null
	                        && jwtUtil.validateToken(
	                                token,
	                                userDetails)) {
	
	
	                    UsernamePasswordAuthenticationToken
	                            authToken =
	                            new UsernamePasswordAuthenticationToken(
	                                    userDetails,
	                                    null,
	                                    userDetails.getAuthorities()
	                            );
	
	
	                    authToken.setDetails(
	                            new WebAuthenticationDetailsSource()
	                                    .buildDetails(request)
	                    );
	
	
	                    SecurityContextHolder
	                            .getContext()
	                            .setAuthentication(
	                                    authToken
	                            );
	
	                } else {
	
	                    sendErrorResponse(
	                            response,
	                            401,
	                            "Invalid or expired token"
	                    );
	
	                    return;
	                }
	            }
	
	        } catch (Exception e) {
	
	            sendErrorResponse(
	                    response,
	                    401,
	                    "Invalid token"
	            );
	
	            return;
	        }
	
	
	        chain.doFilter(request, response);
	    }
	
	
	    private void sendErrorResponse(
	            HttpServletResponse response,
	            int status,
	            String message)
	            throws IOException {
	
	        response.setStatus(status);
	        response.setContentType("application/json");
	        response.setCharacterEncoding("UTF-8");
	
	        String jsonResponse =
	                "{\"error\":\"Unauthorized\",\"message\":\""
	                + message
	                + "\"}";
	
	        response.getWriter().write(jsonResponse);
	    }
	}