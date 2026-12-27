// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Assistant operations. */
public final class AssistantApi {
    private final HiokClient c;
    public AssistantApi(HiokClient client) { this.c = client; }

    /** Act. [POST /api/assistant/act] */
    public JsonNode act(Object body) {
        return c.send("POST", "/api/assistant/act", body, null);
    }

    /** Ask. [POST /api/assistant/ask] */
    public JsonNode ask(Object body) {
        return c.send("POST", "/api/assistant/ask", body, null);
    }

    /** Context. [GET /api/assistant/context] */
    public JsonNode context(Object part, Object focus) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("part", part);
        query_.put("focus", focus);
        return c.send("GET", "/api/assistant/context", null, query_);
    }
    public JsonNode context() {
        return context(null, null);
    }

    /** Findings. [GET /api/assistant/findings] */
    public JsonNode findings() {
        return c.send("GET", "/api/assistant/findings", null, null);
    }

    /** Form. [POST /api/assistant/form] */
    public JsonNode form(Object body) {
        return c.send("POST", "/api/assistant/form", body, null);
    }

    /** Stream. [POST /api/assistant/stream] */
    public JsonNode stream() {
        return c.send("POST", "/api/assistant/stream", null, null);
    }
}
