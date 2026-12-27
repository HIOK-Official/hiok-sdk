// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** VmDnsName operations. */
public final class VmDnsNameApi {
    private final HiokClient c;
    public VmDnsNameApi(HiokClient client) { this.c = client; }

    /** Availability. [GET /api/vm-dns/availability] */
    public JsonNode availability(Object label, Object region, Object vmId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("label", label);
        query_.put("region", region);
        query_.put("vmId", vmId);
        return c.send("GET", "/api/vm-dns/availability", null, query_);
    }
    public JsonNode availability() {
        return availability(null, null, null);
    }

    /** Set. [PUT /api/vm-dns/{vmId}] */
    public JsonNode set(String vmId, Object body) {
        return c.send("PUT", "/api/vm-dns/" + HiokClient.segment(vmId), body, null);
    }
}
