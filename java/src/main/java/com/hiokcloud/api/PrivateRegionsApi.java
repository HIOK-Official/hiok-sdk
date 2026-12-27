// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PrivateRegions operations. */
public final class PrivateRegionsApi {
    private final HiokClient c;
    public PrivateRegionsApi(HiokClient client) { this.c = client; }

    /** Bundle. [GET /api/private-regions/bundle] */
    public JsonNode bundle(Object kind) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("kind", kind);
        return c.send("GET", "/api/private-regions/bundle", null, query_);
    }
    public JsonNode bundle() {
        return bundle(null);
    }

    /** Create. [POST /api/private-regions] */
    public JsonNode create(Object body) {
        return c.send("POST", "/api/private-regions", body, null);
    }

    /** Delete. [DELETE /api/private-regions/{id}] */
    public JsonNode delete(String id) {
        return c.send("DELETE", "/api/private-regions/" + HiokClient.segment(id), null, null);
    }

    /** Enroll. [POST /api/private-regions/enroll] */
    public JsonNode enroll(Object body) {
        return c.send("POST", "/api/private-regions/enroll", body, null);
    }

    /** Heartbeat. [POST /api/private-regions/heartbeat] */
    public JsonNode heartbeat(Object body) {
        return c.send("POST", "/api/private-regions/heartbeat", body, null);
    }

    /** Installer. [GET /api/private-regions/installer] */
    public JsonNode installer() {
        return c.send("GET", "/api/private-regions/installer", null, null);
    }

    /** List. [GET /api/private-regions] */
    public JsonNode list() {
        return c.send("GET", "/api/private-regions", null, null);
    }

    /** Rotate token. [POST /api/private-regions/{id}/token] */
    public JsonNode rotateToken(String id) {
        return c.send("POST", "/api/private-regions/" + HiokClient.segment(id) + "/token", null, null);
    }

    /** Set profile. [PUT /api/private-regions/{id}/profile] */
    public JsonNode setProfile(String id, Object body) {
        return c.send("PUT", "/api/private-regions/" + HiokClient.segment(id) + "/profile", body, null);
    }
}
