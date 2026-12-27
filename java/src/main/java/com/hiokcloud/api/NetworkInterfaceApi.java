// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** NetworkInterface operations. */
public final class NetworkInterfaceApi {
    private final HiokClient c;
    public NetworkInterfaceApi(HiokClient client) { this.c = client; }

    /** Attach. [POST /api/network-interfaces/{id}/attach] */
    public JsonNode attach(String id, Object body) {
        return c.send("POST", "/api/network-interfaces/" + HiokClient.segment(id) + "/attach", body, null);
    }

    /** Create. [POST /api/network-interfaces] */
    public JsonNode create(Object body) {
        return c.send("POST", "/api/network-interfaces", body, null);
    }

    /** Delete. [DELETE /api/network-interfaces/{id}] */
    public JsonNode delete(String id) {
        return c.send("DELETE", "/api/network-interfaces/" + HiokClient.segment(id), null, null);
    }

    /** Detach. [POST /api/network-interfaces/{id}/detach] */
    public JsonNode detach(String id) {
        return c.send("POST", "/api/network-interfaces/" + HiokClient.segment(id) + "/detach", null, null);
    }

    /** Get. [GET /api/network-interfaces/{id}] */
    public JsonNode get(String id) {
        return c.send("GET", "/api/network-interfaces/" + HiokClient.segment(id), null, null);
    }

    /** List. [GET /api/network-interfaces] */
    public JsonNode list(Object vm) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("vm", vm);
        return c.send("GET", "/api/network-interfaces", null, query_);
    }
    public JsonNode list() {
        return list(null);
    }

    /** Update. [PATCH /api/network-interfaces/{id}] */
    public JsonNode update(String id, Object body) {
        return c.send("PATCH", "/api/network-interfaces/" + HiokClient.segment(id), body, null);
    }
}
