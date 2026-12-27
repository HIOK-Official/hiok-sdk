// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** RegionalCustomerKeys operations. */
public final class RegionalCustomerKeysApi {
    private final HiokClient c;
    public RegionalCustomerKeysApi(HiokClient client) { this.c = client; }

    /** Import. [POST /api/customer-keys/{region}] */
    public JsonNode import_(String region, Object body) {
        return c.send("POST", "/api/customer-keys/" + HiokClient.segment(region), body, null);
    }

    /** List. [GET /api/customer-keys/{region}] */
    public JsonNode list(String region) {
        return c.send("GET", "/api/customer-keys/" + HiokClient.segment(region), null, null);
    }

    /** Memory protection. [GET /api/customer-keys/{region}/memory-protection] */
    public JsonNode memoryProtection(String region) {
        return c.send("GET", "/api/customer-keys/" + HiokClient.segment(region) + "/memory-protection", null, null);
    }

    /** Reconcile. [POST /api/customer-keys/{region}/{id}/reconcile] */
    public JsonNode reconcile(String region, String id) {
        return c.send("POST", "/api/customer-keys/" + HiokClient.segment(region) + "/" + HiokClient.segment(id) + "/reconcile", null, null);
    }
}
