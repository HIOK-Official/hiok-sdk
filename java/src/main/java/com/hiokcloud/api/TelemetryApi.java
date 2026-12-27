// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Telemetry operations. */
public final class TelemetryApi {
    private final HiokClient c;
    public TelemetryApi(HiokClient client) { this.c = client; }

    /** Events. [POST /api/telemetry/events] */
    public JsonNode events(Object body) {
        return c.send("POST", "/api/telemetry/events", body, null);
    }

    /** Forget me. [DELETE /api/telemetry/mine] */
    public JsonNode forgetMe() {
        return c.send("DELETE", "/api/telemetry/mine", null, null);
    }

    /** Get consent. [GET /api/telemetry/consent] */
    public JsonNode getConsent() {
        return c.send("GET", "/api/telemetry/consent", null, null);
    }

    /** Mine. [GET /api/telemetry/mine] */
    public JsonNode mine() {
        return c.send("GET", "/api/telemetry/mine", null, null);
    }

    /** Replay. [POST /api/telemetry/replay] */
    public JsonNode replay(Object session, Object seq, Object path) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("session", session);
        query_.put("seq", seq);
        query_.put("path", path);
        return c.send("POST", "/api/telemetry/replay", null, query_);
    }
    public JsonNode replay() {
        return replay(null, null, null);
    }

    /** Save consent. [PUT /api/telemetry/consent] */
    public JsonNode saveConsent(Object body) {
        return c.send("PUT", "/api/telemetry/consent", body, null);
    }
}
