// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** RegionalPlatformKeys operations. */
public final class RegionalPlatformKeysApi {
    private final HiokClient c;
    public RegionalPlatformKeysApi(HiokClient client) { this.c = client; }

    /** Activate. [POST /api/admin/platform-keys/{region}/activate] */
    public JsonNode activate(String region, Object body) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region) + "/activate", body, null);
    }

    /** Create. [POST /api/admin/platform-keys/{region}] */
    public JsonNode create(String region, Object body) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region), body, null);
    }

    /** Inventory. [GET /api/admin/platform-keys/{region}] */
    public JsonNode inventory(String region) {
        return c.send("GET", "/api/admin/platform-keys/" + HiokClient.segment(region), null, null);
    }

    /** Reconcile. [POST /api/admin/platform-keys/{region}/{id}/reconcile] */
    public JsonNode reconcile(String region, String id) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region) + "/" + HiokClient.segment(id) + "/reconcile", null, null);
    }

    /** Renew. [POST /api/admin/platform-keys/{region}/renew] */
    public JsonNode renew(String region) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region) + "/renew", null, null);
    }

    /** Rotate. [POST /api/admin/platform-keys/{region}/{id}/rotate] */
    public JsonNode rotate(String region, String id, Object body) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region) + "/" + HiokClient.segment(id) + "/rotate", body, null);
    }

    /** Setup. [POST /api/admin/platform-keys/{region}/setup] */
    public JsonNode setup(String region, Object body) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region) + "/setup", body, null);
    }

    /** Unseal. [POST /api/admin/platform-keys/{region}/unseal] */
    public JsonNode unseal(String region, Object body) {
        return c.send("POST", "/api/admin/platform-keys/" + HiokClient.segment(region) + "/unseal", body, null);
    }
}
