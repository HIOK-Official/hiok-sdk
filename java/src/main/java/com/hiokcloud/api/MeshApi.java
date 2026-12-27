// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Mesh operations. */
public final class MeshApi {
    private final HiokClient c;
    public MeshApi(HiokClient client) { this.c = client; }

    /** Add key. [POST /api/mesh/{id}/keys] */
    public JsonNode addKey(String id, Object body) {
        return c.send("POST", "/api/mesh/" + HiokClient.segment(id) + "/keys", body, null);
    }

    /** Create. [POST /api/mesh] */
    public JsonNode create(Object body) {
        return c.send("POST", "/api/mesh", body, null);
    }

    /** Delete. [DELETE /api/mesh/{id}] */
    public JsonNode delete(String id) {
        return c.send("DELETE", "/api/mesh/" + HiokClient.segment(id), null, null);
    }

    /** Devices. [GET /api/mesh/{id}/devices] */
    public JsonNode devices(String id) {
        return c.send("GET", "/api/mesh/" + HiokClient.segment(id) + "/devices", null, null);
    }

    /** Get. [GET /api/mesh/{id}] */
    public JsonNode get(String id) {
        return c.send("GET", "/api/mesh/" + HiokClient.segment(id), null, null);
    }

    /** Keys. [GET /api/mesh/{id}/keys] */
    public JsonNode keys(String id) {
        return c.send("GET", "/api/mesh/" + HiokClient.segment(id) + "/keys", null, null);
    }

    /** List. [GET /api/mesh] */
    public JsonNode list() {
        return c.send("GET", "/api/mesh", null, null);
    }

    /** Name available. [GET /api/mesh/name-available] */
    public JsonNode nameAvailable(Object name) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("name", name);
        return c.send("GET", "/api/mesh/name-available", null, query_);
    }
    public JsonNode nameAvailable() {
        return nameAvailable(null);
    }

    /** Networks. [PUT /api/mesh/{id}/devices/{device}/networks] */
    public JsonNode networks(String id, String device, Object body) {
        return c.send("PUT", "/api/mesh/" + HiokClient.segment(id) + "/devices/" + HiokClient.segment(device) + "/networks", body, null);
    }

    /** Regions. [GET /api/mesh/regions] */
    public JsonNode regions() {
        return c.send("GET", "/api/mesh/regions", null, null);
    }

    /** Remove device. [DELETE /api/mesh/{id}/devices/{device}] */
    public JsonNode removeDevice(String id, String device) {
        return c.send("DELETE", "/api/mesh/" + HiokClient.segment(id) + "/devices/" + HiokClient.segment(device), null, null);
    }

    /** Remove key. [DELETE /api/mesh/{id}/keys/{key}] */
    public JsonNode removeKey(String id, String key) {
        return c.send("DELETE", "/api/mesh/" + HiokClient.segment(id) + "/keys/" + HiokClient.segment(key, true), null, null);
    }

    /** Rename. [PUT /api/mesh/{id}/devices/{device}] */
    public JsonNode rename(String id, String device, Object body) {
        return c.send("PUT", "/api/mesh/" + HiokClient.segment(id) + "/devices/" + HiokClient.segment(device), body, null);
    }

    /** Save. [PUT /api/mesh/{id}/settings] */
    public JsonNode save(String id, Object body) {
        return c.send("PUT", "/api/mesh/" + HiokClient.segment(id) + "/settings", body, null);
    }

    /** Settings. [GET /api/mesh/{id}/settings] */
    public JsonNode settings(String id) {
        return c.send("GET", "/api/mesh/" + HiokClient.segment(id) + "/settings", null, null);
    }

    /** Start. [POST /api/mesh/{id}/start] */
    public JsonNode start(String id) {
        return c.send("POST", "/api/mesh/" + HiokClient.segment(id) + "/start", null, null);
    }

    /** Stop. [POST /api/mesh/{id}/stop] */
    public JsonNode stop(String id) {
        return c.send("POST", "/api/mesh/" + HiokClient.segment(id) + "/stop", null, null);
    }
}
