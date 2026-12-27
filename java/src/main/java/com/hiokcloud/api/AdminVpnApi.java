// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminVpn operations. */
public final class AdminVpnApi {
    private final HiokClient c;
    public AdminVpnApi(HiokClient client) { this.c = client; }

    /** Block. [POST /api/admin/vpn/block] */
    public JsonNode block(Object body) {
        return c.send("POST", "/api/admin/vpn/block", body, null);
    }

    /** Grant. [POST /api/admin/vpn/grant] */
    public JsonNode grant(Object body) {
        return c.send("POST", "/api/admin/vpn/grant", body, null);
    }

    /** Look up. [POST /api/admin/vpn/look-up] */
    public JsonNode lookUp(Object body) {
        return c.send("POST", "/api/admin/vpn/look-up", body, null);
    }

    /** Overview. [GET /api/admin/vpn] */
    public JsonNode overview() {
        return c.send("GET", "/api/admin/vpn", null, null);
    }
}
