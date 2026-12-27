// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Regions operations. */
public final class RegionsApi {
    private final HiokClient c;
    public RegionsApi(HiokClient client) { this.c = client; }

    /** Get. [GET /api/regions] */
    public JsonNode get() {
        return c.send("GET", "/api/regions", null, null);
    }
}
