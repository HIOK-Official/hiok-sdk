// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminAnalytics operations. */
public final class AdminAnalyticsApi {
    private final HiokClient c;
    public AdminAnalyticsApi(HiokClient client) { this.c = client; }

    /** Audience. [GET /api/admin/analytics/audience] */
    public JsonNode audience(Object days, Object region, Object country, Object product) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("days", days);
        query_.put("region", region);
        query_.put("country", country);
        query_.put("product", product);
        return c.send("GET", "/api/admin/analytics/audience", null, query_);
    }
    public JsonNode audience() {
        return audience(null, null, null, null);
    }

    /** Consent. [GET /api/admin/analytics/consent] */
    public JsonNode consent(Object days) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("days", days);
        return c.send("GET", "/api/admin/analytics/consent", null, query_);
    }
    public JsonNode consent() {
        return consent(null);
    }

    /** Heatmap. [GET /api/admin/analytics/heatmap] */
    public JsonNode heatmap(Object path, Object days, Object device) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("path", path);
        query_.put("days", days);
        query_.put("device", device);
        return c.send("GET", "/api/admin/analytics/heatmap", null, query_);
    }
    public JsonNode heatmap() {
        return heatmap(null, null, null);
    }

    /** Overview. [GET /api/admin/analytics/overview] */
    public JsonNode overview(Object days, Object region, Object country, Object product) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("days", days);
        query_.put("region", region);
        query_.put("country", country);
        query_.put("product", product);
        return c.send("GET", "/api/admin/analytics/overview", null, query_);
    }
    public JsonNode overview() {
        return overview(null, null, null, null);
    }

    /** People. [GET /api/admin/analytics/people] */
    public JsonNode people(Object days, Object q, Object region, Object country, Object product, Object anonymous) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("days", days);
        query_.put("q", q);
        query_.put("region", region);
        query_.put("country", country);
        query_.put("product", product);
        query_.put("anonymous", anonymous);
        return c.send("GET", "/api/admin/analytics/people", null, query_);
    }
    public JsonNode people() {
        return people(null, null, null, null, null, null);
    }

    /** Replay. [GET /api/admin/analytics/sessions/{sessionId}/replay] */
    public JsonNode replay(String sessionId) {
        return c.send("GET", "/api/admin/analytics/sessions/" + HiokClient.segment(sessionId) + "/replay", null, null);
    }

    /** Searches. [GET /api/admin/analytics/searches] */
    public JsonNode searches(Object days, Object region, Object country) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("days", days);
        query_.put("region", region);
        query_.put("country", country);
        return c.send("GET", "/api/admin/analytics/searches", null, query_);
    }
    public JsonNode searches() {
        return searches(null, null, null);
    }

    /** Timeline. [GET /api/admin/analytics/timeline] */
    public JsonNode timeline(Object email, Object visitor, Object days) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("email", email);
        query_.put("visitor", visitor);
        query_.put("days", days);
        return c.send("GET", "/api/admin/analytics/timeline", null, query_);
    }
    public JsonNode timeline() {
        return timeline(null, null, null);
    }
}
