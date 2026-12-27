// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminMachines operations. */
public final class AdminMachinesApi {
    private final HiokClient c;
    public AdminMachinesApi(HiokClient client) { this.c = client; }

    /** Close month. [POST /api/admin/machines/payouts/close-month] */
    public JsonNode closeMonth(Object body) {
        return c.send("POST", "/api/admin/machines/payouts/close-month", body, null);
    }

    /** List. [GET /api/admin/machines] */
    public JsonNode list() {
        return c.send("GET", "/api/admin/machines", null, null);
    }

    /** Paid. [POST /api/admin/machines/payouts/{id}/paid] */
    public JsonNode paid(String id, Object body) {
        return c.send("POST", "/api/admin/machines/payouts/" + HiokClient.segment(id) + "/paid", body, null);
    }

    /** Review. [POST /api/admin/machines/{id}/review] */
    public JsonNode review(String id, Object body) {
        return c.send("POST", "/api/admin/machines/" + HiokClient.segment(id) + "/review", body, null);
    }

    /** Terms. [PUT /api/admin/machines/{id}/terms] */
    public JsonNode terms(String id, Object body) {
        return c.send("PUT", "/api/admin/machines/" + HiokClient.segment(id) + "/terms", body, null);
    }
}
