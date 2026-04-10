package com.example.demo.security;

import jakarta.servlet.http.HttpServletRequest;

/**
 * Public reviewer GETs (no JWT). Everything else under /api/reviewer needs a reviewer JWT
 * (e.g. /suggest/week, POST suggest, DELETE unsuggest, PUT profile).
 */
public final class ReviewerPublicPaths {

    private ReviewerPublicPaths() {}

    /**
     * Path within the web app (no context path, no matrix). Prefer this over servletPath alone —
     * servletPath can be empty for some POST/dispath setups, which broke /api/auth matching and caused 403.
     */
    public static String resolvePath(HttpServletRequest request) {
        String uri = request.getRequestURI();
        if (uri == null) {
            return "";
        }
        String cp = request.getContextPath();
        if (cp != null && !cp.isEmpty() && uri.startsWith(cp)) {
            uri = uri.substring(cp.length());
        }
        int semicolon = uri.indexOf(';');
        if (semicolon >= 0) {
            uri = uri.substring(0, semicolon);
        }
        return uri;
    }

    public static boolean isPublicReviewerGet(String method, String path) {
        if (!"GET".equalsIgnoreCase(method)) {
            return false;
        }
        if (!path.startsWith("/api/reviewer")) {
            return false;
        }
        if (path.equals("/api/reviewer/all")) {
            return true;
        }
        return path.matches("/api/reviewer/\\d+");
    }

    public static boolean shouldSkipJwtForReviewer(HttpServletRequest request) {
        return isPublicReviewerGet(request.getMethod(), resolvePath(request));
    }
}
