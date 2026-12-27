// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminPayments operations. */
public final class AdminPaymentsApi {
    private final HiokClient c;
    public AdminPaymentsApi(HiokClient client) { this.c = client; }

    /** Approve. [POST /api/admin/payments/upi/{id}/approve] */
    public JsonNode approve(String id, Object body) {
        return c.send("POST", "/api/admin/payments/upi/" + HiokClient.segment(id) + "/approve", body, null);
    }

    /** List. [GET /api/admin/payments/upi] */
    public JsonNode list(Object status) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("status", status);
        return c.send("GET", "/api/admin/payments/upi", null, query_);
    }
    public JsonNode list() {
        return list(null);
    }

    /** Reject. [POST /api/admin/payments/upi/{id}/reject] */
    public JsonNode reject(String id, Object body) {
        return c.send("POST", "/api/admin/payments/upi/" + HiokClient.segment(id) + "/reject", body, null);
    }

    /** Unmatched alerts. [GET /api/admin/payments/upi/alerts] */
    public JsonNode unmatchedAlerts() {
        return c.send("GET", "/api/admin/payments/upi/alerts", null, null);
    }
}
