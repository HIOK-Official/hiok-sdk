// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Admin operations. */
public final class AdminApi {
    private final HiokClient c;
    public AdminApi(HiokClient client) { this.c = client; }

    /** End sign in wait. [POST /api/Admin/sign-in-wait/end] */
    public JsonNode endSignInWait(Object body) {
        return c.send("POST", "/api/Admin/sign-in-wait/end", body, null);
    }

    /** Grant. [POST /api/Admin/access] */
    public JsonNode grant(Object body) {
        return c.send("POST", "/api/Admin/access", body, null);
    }

    /** List grants. [GET /api/Admin/access] */
    public JsonNode listGrants() {
        return c.send("GET", "/api/Admin/access", null, null);
    }

    /** Me. [GET /api/Admin/me] */
    public JsonNode me() {
        return c.send("GET", "/api/Admin/me", null, null);
    }

    /** Revoke. [DELETE /api/Admin/access/{id}] */
    public JsonNode revoke(String id) {
        return c.send("DELETE", "/api/Admin/access/" + HiokClient.segment(id), null, null);
    }

    /** Second step off. [POST /api/Admin/second-step/off] */
    public JsonNode secondStepOff(Object body) {
        return c.send("POST", "/api/Admin/second-step/off", body, null);
    }

    /** Sign in wait. [GET /api/Admin/sign-in-wait] */
    public JsonNode signInWait(Object email) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("email", email);
        return c.send("GET", "/api/Admin/sign-in-wait", null, query_);
    }
    public JsonNode signInWait() {
        return signInWait(null);
    }
}
