// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminLicensing operations. */
public final class AdminLicensingApi {
    private final HiokClient c;
    public AdminLicensingApi(HiokClient client) { this.c = client; }

    /** Enquiries. [GET /api/admin/licensing/enquiries] */
    public JsonNode enquiries(Object status) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("status", status);
        return c.send("GET", "/api/admin/licensing/enquiries", null, query_);
    }
    public JsonNode enquiries() {
        return enquiries(null);
    }

    /** Issue. [POST /api/admin/licensing/licences] */
    public JsonNode issue(Object body) {
        return c.send("POST", "/api/admin/licensing/licences", body, null);
    }

    /** Key. [GET /api/admin/licensing/licences/{id}/key] */
    public JsonNode key(String id) {
        return c.send("GET", "/api/admin/licensing/licences/" + HiokClient.segment(id) + "/key", null, null);
    }

    /** Licences. [GET /api/admin/licensing/licences] */
    public JsonNode licences() {
        return c.send("GET", "/api/admin/licensing/licences", null, null);
    }

    /** Revoke. [POST /api/admin/licensing/licences/{id}/revoke] */
    public JsonNode revoke(String id, Object body) {
        return c.send("POST", "/api/admin/licensing/licences/" + HiokClient.segment(id) + "/revoke", body, null);
    }

    /** Update enquiry. [PUT /api/admin/licensing/enquiries/{id}] */
    public JsonNode updateEnquiry(String id, Object body) {
        return c.send("PUT", "/api/admin/licensing/enquiries/" + HiokClient.segment(id), body, null);
    }

    /** Verify. [POST /api/admin/licensing/verify] */
    public JsonNode verify(Object body) {
        return c.send("POST", "/api/admin/licensing/verify", body, null);
    }
}
