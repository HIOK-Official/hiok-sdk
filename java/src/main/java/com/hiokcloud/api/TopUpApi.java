// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** TopUp operations. */
public final class TopUpApi {
    private final HiokClient c;
    public TopUpApi(HiokClient client) { this.c = client; }

    /** Cancel. [POST /api/billing/topup/{id}/cancel] */
    public JsonNode cancel(String id) {
        return c.send("POST", "/api/billing/topup/" + HiokClient.segment(id) + "/cancel", null, null);
    }

    /** Capture. [POST /api/billing/topup/{id}/capture] */
    public JsonNode capture(String id) {
        return c.send("POST", "/api/billing/topup/" + HiokClient.segment(id) + "/capture", null, null);
    }

    /** History. [GET /api/billing/topup/history] */
    public JsonNode history(Object subscriptionId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("subscriptionId", subscriptionId);
        return c.send("GET", "/api/billing/topup/history", null, query_);
    }
    public JsonNode history() {
        return history(null);
    }

    /** Ledger. [GET /api/billing/topup/ledger] */
    public JsonNode ledger(Object subscriptionId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("subscriptionId", subscriptionId);
        return c.send("GET", "/api/billing/topup/ledger", null, query_);
    }
    public JsonNode ledger() {
        return ledger(null);
    }

    /** Options. [GET /api/billing/topup/options] */
    public JsonNode options() {
        return c.send("GET", "/api/billing/topup/options", null, null);
    }

    /** Pay pal webhook. [POST /api/billing/paypal/webhook] */
    public JsonNode payPalWebhook() {
        return c.send("POST", "/api/billing/paypal/webhook", null, null);
    }

    /** Start. [POST /api/billing/topup/order] */
    public JsonNode start(Object body) {
        return c.send("POST", "/api/billing/topup/order", body, null);
    }

    /** Status. [GET /api/billing/topup/{id}] */
    public JsonNode status(String id) {
        return c.send("GET", "/api/billing/topup/" + HiokClient.segment(id), null, null);
    }

    /** Submit utr. [POST /api/billing/topup/{id}/utr] */
    public JsonNode submitUtr(String id, Object body) {
        return c.send("POST", "/api/billing/topup/" + HiokClient.segment(id) + "/utr", body, null);
    }
}
