package com.hirenest.ai.config;


import com.hirenest.ai.jwt.JwtConstant;
import com.hirenest.ai.jwt.JwtUtil;
import org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions;
import org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.function.RequestPredicates;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerRequest;
import org.springframework.web.servlet.function.ServerResponse;


@Configuration
public class RouteConfig {

    private final JwtUtil jwtUtil;

    public RouteConfig(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Bean
    public RouterFunction<ServerResponse> authRoutes(){
            return GatewayRouterFunctions
                    .route("auth-routes")
                    .route(RequestPredicates.path("/api/v1/auth/**"), HandlerFunctions.http())
                    .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-USER-SERVICE"))
                    .build();
    }

    @Bean
    public RouterFunction<ServerResponse> userRoutes(){
        return GatewayRouterFunctions
                .route("admin-routes")
                .route(RequestPredicates.path("/api/v1/admin/**"), HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-USER-SERVICE"))
                .before(this::jwtAuthFilter)
                .before(request -> requireRole(request, "ROLE_ADMIN"))
                .build();
    }

    private ServerRequest requireRole(ServerRequest request, String roleAdmin) {
        String role = request.headers().firstHeader("X-User-Role");
        if (role == null || !role.contains(roleAdmin)){
            throw  new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Access denied for role"+ roleAdmin
            );
        }
        return request;
    }

    @Bean
    public RouterFunction<ServerResponse> userServiceRoutes(){
        return GatewayRouterFunctions
                .route("user-service-routes")
                .route(RequestPredicates.path("/api/v1/user/**")
                        .or(RequestPredicates.path("/api/users/email/**")),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-USER-SERVICE"))
                .before(this::jwtAuthFilter)
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> companyServiceRoutes(){
        return GatewayRouterFunctions
                .route("company-service-routes")
                .route(RequestPredicates.path("/api/v1/company/**"), HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-COMPANY-SERVICE"))
                .before(this::jwtAuthFilter)
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> jobServiceRoutes(){
        return GatewayRouterFunctions
                .route("job-service-routes")
                .route(
                        RequestPredicates.path("/api/v1/jobs/**")
                                .or(RequestPredicates.path("/api/v1/jobs/category/**"))
                                .or(RequestPredicates.path("/api/v1/jobs/skill/**"))
                                .or(RequestPredicates.path("/api/v1/tag/**")),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-JOB-SERVICE"))
                .before(this::jwtAuthFilter)
                .build();
    }


    @Bean
    public RouterFunction<ServerResponse> jobPortalServiceRoutes(){
        return GatewayRouterFunctions
                .route("job-portal-service-routes")
                .route(RequestPredicates.path("/api/v1/application/**")
                        .or(RequestPredicates.path("/api/v1/app-note/**")),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-JOB-PORTAL-SERVICE"))
                .before(this::jwtAuthFilter)
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> jobPortalPreferencesServiceRoutes(){
        return GatewayRouterFunctions
                .route("job-portal-preferences-service-routes")
                .route(RequestPredicates.path("/api/v1/preferences/**"), HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-JOB-PORTAL-PREFERENCES"))
                .before(this::jwtAuthFilter)
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> resumeServiceRoutes(){
        return GatewayRouterFunctions
                .route("resume-service-routes")
                .route(
                        RequestPredicates.path("/api/v1/{resumeId}/awards/**")
                                .or(RequestPredicates.path("/api/v1/{resumeId}/certificates/**"))
                                .or(RequestPredicates.path("/api/v1/{resumeId}/education/**"))
                                .or(RequestPredicates.path("/api/v1/{resumeId}/language/**"))
                                .or(RequestPredicates.path("/api/v1/{resumeId}/project/**"))
//                                .or(RequestPredicates.path("/api/v1/resume/**"))
                                .or(RequestPredicates.path("/api/v1/{resumeId}/resume-skill/**"))
                                .or(RequestPredicates.path("/api/v1/{resumeId}/work-experience/**")),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-RESUME-SERVICE"))
                .before(this::jwtAuthFilter)
                .build();
    }

    @Bean
    public RouterFunction<ServerResponse> aiRoutes(){
        return GatewayRouterFunctions
                .route("ai-routes")
                .route(RequestPredicates.path("/api/v1/ai/**")
                                .or(RequestPredicates.path("/api/v1/ai/resume/**"))
                                .or(RequestPredicates.path("/api/v1/ai-job/**"))
                                .or(RequestPredicates.path("/api/v1/ai/application/**")),
                        HandlerFunctions.http())
                .filter(LoadBalancerFilterFunctions.lb("HIRENEST-AI-SERVICE"))
                .before(this::jwtAuthFilter)
                .build();
    }

    private ServerRequest jwtAuthFilter(ServerRequest request){

        String authHeader = request.headers()
                .firstHeader(JwtConstant.JWT_HEADER);
        if (authHeader == null || !authHeader.startsWith(JwtConstant.TOKEN_PREFIX)){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                    "missing or invalid authorization header");
        }

        String token = authHeader.substring(JwtConstant.TOKEN_PREFIX.length());
        if (!jwtUtil.isTokenValid(token)){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,
                    "Invalid or Expire Token");
        }
        String email = jwtUtil.extractEmail(token);
        String authorities = jwtUtil.extractAuthorities(token);
        Long userId = jwtUtil.extractUserID(token);

        System.out.println("JWT AUTH FILTER EXECUTED");
        System.out.println("USER ID: " + userId);

        return ServerRequest.from(request)
                .header("X-User-Id", String.valueOf(userId))
                .headers(headers -> {
                    headers.set("X-User-Email", email);
                })
                .header("X-User-Role", authorities)
                .build();
    }
}