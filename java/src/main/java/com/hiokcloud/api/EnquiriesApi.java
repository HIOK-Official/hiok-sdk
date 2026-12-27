// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Enquiries operations. */
public final class EnquiriesApi {
    private final HiokClient c;
    public EnquiriesApi(HiokClient client) { this.c = client; }

    /** Pricing. [GET /api/enquiries/onprem-pricing] */
    public JsonNode pricing() {
        return c.send("GET", "/api/enquiries/onprem-pricing", null, null);
    }

    /** Public key. [GET /api/licensing/public-key] */
    public JsonNode publicKey() {
        return c.send("GET", "/api/licensing/public-key", null, null);
    }

    /** Submit. [POST /api/enquiries] */
    public JsonNode submit(Object body) {
        return c.send("POST", "/api/enquiries", body, null);
    }
}
