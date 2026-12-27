// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Machines operations. */
public final class MachinesApi {
    private final HiokClient c;
    public MachinesApi(HiokClient client) { this.c = client; }

    /** Attach. [POST /api/machines] */
    public JsonNode attach(Object body) {
        return c.send("POST", "/api/machines", body, null);
    }

    /** Bundle. [GET /api/machines/bundle] */
    public JsonNode bundle() {
        return c.send("GET", "/api/machines/bundle", null, null);
    }

    /** Detach. [DELETE /api/machines/{id}] */
    public JsonNode detach(String id) {
        return c.send("DELETE", "/api/machines/" + HiokClient.segment(id), null, null);
    }

    /** Enroll. [POST /api/machines/enroll] */
    public JsonNode enroll(Object body) {
        return c.send("POST", "/api/machines/enroll", body, null);
    }

    /** Heartbeat. [POST /api/machines/agent/heartbeat] */
    public JsonNode heartbeat(Object body) {
        return c.send("POST", "/api/machines/agent/heartbeat", body, null);
    }

    /** Installer. [GET /api/machines/installer] */
    public JsonNode installer() {
        return c.send("GET", "/api/machines/installer", null, null);
    }

    /** Jobs. [GET /api/machines/agent/jobs] */
    public JsonNode jobs(Object wait) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("wait", wait);
        return c.send("GET", "/api/machines/agent/jobs", null, query_);
    }
    public JsonNode jobs() {
        return jobs(null);
    }

    /** Mine. [GET /api/machines] */
    public JsonNode mine() {
        return c.send("GET", "/api/machines", null, null);
    }

    /** New install. [POST /api/machines/{id}/install] */
    public JsonNode newInstall(String id) {
        return c.send("POST", "/api/machines/" + HiokClient.segment(id) + "/install", null, null);
    }

    /** Regions. [GET /api/machines/regions] */
    public JsonNode regions() {
        return c.send("GET", "/api/machines/regions", null, null);
    }

    /** Reply. [POST /api/machines/agent/replies] */
    public JsonNode reply() {
        return c.send("POST", "/api/machines/agent/replies", null, null);
    }

    /** Set visibility. [PUT /api/machines/{id}/visibility] */
    public JsonNode setVisibility(String id, Object body) {
        return c.send("PUT", "/api/machines/" + HiokClient.segment(id) + "/visibility", body, null);
    }
}
