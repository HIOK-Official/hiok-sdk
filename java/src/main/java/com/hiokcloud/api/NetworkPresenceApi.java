// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** NetworkPresence operations. */
public final class NetworkPresenceApi {
    private final HiokClient c;
    public NetworkPresenceApi(HiokClient client) { this.c = client; }

    /** Get. [GET /api/network-presence/{resourceType}/{resourceId}] */
    public JsonNode get(String resourceType, String resourceId) {
        return c.send("GET", "/api/network-presence/" + HiokClient.segment(resourceType) + "/" + HiokClient.segment(resourceId), null, null);
    }

    /** Pass. [POST /api/network-presence/passes] */
    public JsonNode pass(Object body) {
        return c.send("POST", "/api/network-presence/passes", body, null);
    }

    /** Ticket. [POST /api/network-presence/tickets] */
    public JsonNode ticket(Object body) {
        return c.send("POST", "/api/network-presence/tickets", body, null);
    }
}
