// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** VpnRegion operations. */
public final class VpnRegionApi {
    private final HiokClient c;
    public VpnRegionApi(HiokClient client) { this.c = client; }

    /** Phones. [POST /api/vpn/region/phones] */
    public JsonNode phones(Object body) {
        return c.send("POST", "/api/vpn/region/phones", body, null);
    }

    /** Sessions. [POST /api/vpn/region/sessions] */
    public JsonNode sessions(Object body) {
        return c.send("POST", "/api/vpn/region/sessions", body, null);
    }
}
