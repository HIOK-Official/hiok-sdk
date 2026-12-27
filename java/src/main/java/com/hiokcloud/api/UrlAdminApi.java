// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** UrlAdmin operations. */
public final class UrlAdminApi {
    private final HiokClient c;
    public UrlAdminApi(HiokClient client) { this.c = client; }

    /** Do. [POST /api/admin/url/act] */
    public JsonNode do_(Object body) {
        return c.send("POST", "/api/admin/url/act", body, null);
    }

    /** Link. [GET /api/admin/url/links/{id}] */
    public JsonNode link(String id, Object at) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("at", at);
        return c.send("GET", "/api/admin/url/links/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode link(String id) {
        return link(id, null);
    }

    /** Overview. [GET /api/admin/url] */
    public JsonNode overview() {
        return c.send("GET", "/api/admin/url", null, null);
    }

    /** Settled. [POST /api/admin/url/reports/{id}] */
    public JsonNode settled(String id, Object body) {
        return c.send("POST", "/api/admin/url/reports/" + HiokClient.segment(id), body, null);
    }
}
