// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Erp operations. */
public final class ErpApi {
    private final HiokClient c;
    public ErpApi(HiokClient client) { this.c = client; }

    /** List. [GET /api/erp] */
    public JsonNode list() {
        return c.send("GET", "/api/erp", null, null);
    }

    /** Name available. [GET /api/erp/name-available] */
    public JsonNode nameAvailable(Object name) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("name", name);
        return c.send("GET", "/api/erp/name-available", null, query_);
    }
    public JsonNode nameAvailable() {
        return nameAvailable(null);
    }
}
