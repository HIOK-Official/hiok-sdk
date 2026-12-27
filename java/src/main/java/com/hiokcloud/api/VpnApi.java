// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Vpn operations. */
public final class VpnApi {
    private final HiokClient c;
    public VpnApi(HiokClient client) { this.c = client; }

    /** Overview. [GET /api/vpn] */
    public JsonNode overview(Object days) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("days", days);
        return c.send("GET", "/api/vpn", null, query_);
    }
    public JsonNode overview() {
        return overview(null);
    }

    /** Remove. [DELETE /api/vpn/phones/{id}] */
    public JsonNode remove(String id) {
        return c.send("DELETE", "/api/vpn/phones/" + HiokClient.segment(id), null, null);
    }
}
