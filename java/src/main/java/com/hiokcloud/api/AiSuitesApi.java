// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AiSuites operations. */
public final class AiSuitesApi {
    private final HiokClient c;
    public AiSuitesApi(HiokClient client) { this.c = client; }

    /** By app. [GET /api/ai/suites/by-app] */
    public JsonNode byApp(Object host) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("host", host);
        return c.send("GET", "/api/ai/suites/by-app", null, query_);
    }
    public JsonNode byApp() {
        return byApp(null);
    }

    /** Create. [POST /api/ai/suites] */
    public JsonNode create(Object body) {
        return c.send("POST", "/api/ai/suites", body, null);
    }

    /** Delete. [DELETE /api/ai/suites/{id}] */
    public JsonNode delete(String id) {
        return c.send("DELETE", "/api/ai/suites/" + HiokClient.segment(id), null, null);
    }

    /** Get. [GET /api/ai/suites/{id}] */
    public JsonNode get(String id) {
        return c.send("GET", "/api/ai/suites/" + HiokClient.segment(id), null, null);
    }

    /** List. [GET /api/ai/suites] */
    public JsonNode list() {
        return c.send("GET", "/api/ai/suites", null, null);
    }

    /** Update. [PUT /api/ai/suites/{id}] */
    public JsonNode update(String id, Object body) {
        return c.send("PUT", "/api/ai/suites/" + HiokClient.segment(id), body, null);
    }
}
