// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** RegionalHealth operations. */
public final class RegionalHealthApi {
    private final HiokClient c;
    public RegionalHealthApi(HiokClient client) { this.c = client; }

    /** Get. [GET /healthz] */
    public JsonNode get() {
        return c.send("GET", "/healthz", null, null);
    }

    /** Get get. [GET /api/healthz] */
    public JsonNode getGet() {
        return c.send("GET", "/api/healthz", null, null);
    }
}
