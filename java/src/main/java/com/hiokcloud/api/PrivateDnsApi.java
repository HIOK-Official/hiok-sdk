// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PrivateDns operations. */
public final class PrivateDnsApi {
    private final HiokClient c;
    public PrivateDnsApi(HiokClient client) { this.c = client; }

    /** Add link. [POST /api/privatedns/zones/{zoneId}/links] */
    public JsonNode addLink(String zoneId, Object body) {
        return c.send("POST", "/api/privatedns/zones/" + HiokClient.segment(zoneId) + "/links", body, null);
    }

    /** Add record. [POST /api/privatedns/zones/{zoneId}/records] */
    public JsonNode addRecord(String zoneId, Object body) {
        return c.send("POST", "/api/privatedns/zones/" + HiokClient.segment(zoneId) + "/records", body, null);
    }

    /** Create zone. [POST /api/privatedns/zones] */
    public JsonNode createZone(Object body) {
        return c.send("POST", "/api/privatedns/zones", body, null);
    }

    /** Delete link. [DELETE /api/privatedns/zones/{zoneId}/links/{id}] */
    public JsonNode deleteLink(String zoneId, String id) {
        return c.send("DELETE", "/api/privatedns/zones/" + HiokClient.segment(zoneId) + "/links/" + HiokClient.segment(id), null, null);
    }

    /** Delete record. [DELETE /api/privatedns/zones/{zoneId}/records/{id}] */
    public JsonNode deleteRecord(String zoneId, String id) {
        return c.send("DELETE", "/api/privatedns/zones/" + HiokClient.segment(zoneId) + "/records/" + HiokClient.segment(id), null, null);
    }

    /** Delete zone. [DELETE /api/privatedns/zones/{id}] */
    public JsonNode deleteZone(String id) {
        return c.send("DELETE", "/api/privatedns/zones/" + HiokClient.segment(id), null, null);
    }

    /** Links. [GET /api/privatedns/zones/{zoneId}/links] */
    public JsonNode links(String zoneId) {
        return c.send("GET", "/api/privatedns/zones/" + HiokClient.segment(zoneId) + "/links", null, null);
    }

    /** Records. [GET /api/privatedns/zones/{zoneId}/records] */
    public JsonNode records(String zoneId) {
        return c.send("GET", "/api/privatedns/zones/" + HiokClient.segment(zoneId) + "/records", null, null);
    }

    /** Zone. [GET /api/privatedns/zones/{id}] */
    public JsonNode zone(String id) {
        return c.send("GET", "/api/privatedns/zones/" + HiokClient.segment(id), null, null);
    }

    /** Zones. [GET /api/privatedns/zones] */
    public JsonNode zones() {
        return c.send("GET", "/api/privatedns/zones", null, null);
    }
}
