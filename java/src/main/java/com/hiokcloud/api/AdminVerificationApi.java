// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminVerification operations. */
public final class AdminVerificationApi {
    private final HiokClient c;
    public AdminVerificationApi(HiokClient client) { this.c = client; }

    /** Approve. [POST /api/admin/verification/{id}/approve] */
    public JsonNode approve(String id) {
        return c.send("POST", "/api/admin/verification/" + HiokClient.segment(id) + "/approve", null, null);
    }

    /** Document. [GET /api/admin/verification/{id}/documents/{documentId}] */
    public JsonNode document(String id, String documentId) {
        return c.send("GET", "/api/admin/verification/" + HiokClient.segment(id) + "/documents/" + HiokClient.segment(documentId), null, null);
    }

    /** List. [GET /api/admin/verification] */
    public JsonNode list(Object status) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("status", status);
        return c.send("GET", "/api/admin/verification", null, query_);
    }
    public JsonNode list() {
        return list(null);
    }

    /** Reject. [POST /api/admin/verification/{id}/reject] */
    public JsonNode reject(String id, Object body) {
        return c.send("POST", "/api/admin/verification/" + HiokClient.segment(id) + "/reject", body, null);
    }
}
