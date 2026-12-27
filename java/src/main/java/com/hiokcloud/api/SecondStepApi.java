// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** SecondStep operations. */
public final class SecondStepApi {
    private final HiokClient c;
    public SecondStepApi(HiokClient client) { this.c = client; }

    /** Confirm. [POST /api/account/second-step/apps/{id}/confirm] */
    public JsonNode confirm(String id, Object body) {
        return c.send("POST", "/api/account/second-step/apps/" + HiokClient.segment(id) + "/confirm", body, null);
    }

    /** Distrust. [DELETE /api/account/second-step/devices] */
    public JsonNode distrust(Object id) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("id", id);
        return c.send("DELETE", "/api/account/second-step/devices", null, query_);
    }
    public JsonNode distrust() {
        return distrust(null);
    }

    /** Email codes. [POST /api/account/second-step/email-codes] */
    public JsonNode emailCodes(Object body) {
        return c.send("POST", "/api/account/second-step/email-codes", body, null);
    }

    /** Mail. [POST /api/account/second-step/email] */
    public JsonNode mail() {
        return c.send("POST", "/api/account/second-step/email", null, null);
    }

    /** Off. [POST /api/account/second-step/off] */
    public JsonNode off(Object body) {
        return c.send("POST", "/api/account/second-step/off", body, null);
    }

    /** Offered. [POST /api/account/second-step/offered] */
    public JsonNode offered() {
        return c.send("POST", "/api/account/second-step/offered", null, null);
    }

    /** Recovery. [POST /api/account/second-step/recovery] */
    public JsonNode recovery(Object body) {
        return c.send("POST", "/api/account/second-step/recovery", body, null);
    }

    /** Remove. [POST /api/account/second-step/apps/{id}/remove] */
    public JsonNode remove(String id, Object body) {
        return c.send("POST", "/api/account/second-step/apps/" + HiokClient.segment(id) + "/remove", body, null);
    }

    /** Rename. [PUT /api/account/second-step/apps/{id}] */
    public JsonNode rename(String id, Object body) {
        return c.send("PUT", "/api/account/second-step/apps/" + HiokClient.segment(id), body, null);
    }

    /** Show. [GET /api/account/second-step] */
    public JsonNode show() {
        return c.send("GET", "/api/account/second-step", null, null);
    }

    /** Start. [POST /api/account/second-step/apps] */
    public JsonNode start(Object body) {
        return c.send("POST", "/api/account/second-step/apps", body, null);
    }
}
