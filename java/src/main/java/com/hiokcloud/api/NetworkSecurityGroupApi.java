// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** NetworkSecurityGroup operations. */
public final class NetworkSecurityGroupApi {
    private final HiokClient c;
    public NetworkSecurityGroupApi(HiokClient client) { this.c = client; }

    /** Associate. [PUT /api/network-security-groups/associations/{kind}/{id}] */
    public JsonNode associate(String kind, String id, Object body) {
        return c.send("PUT", "/api/network-security-groups/associations/" + HiokClient.segment(kind) + "/" + HiokClient.segment(id), body, null);
    }

    /** Create. [POST /api/network-security-groups] */
    public JsonNode create(Object body) {
        return c.send("POST", "/api/network-security-groups", body, null);
    }

    /** Delete. [DELETE /api/network-security-groups/{id}] */
    public JsonNode delete(String id) {
        return c.send("DELETE", "/api/network-security-groups/" + HiokClient.segment(id), null, null);
    }

    /** Get association. [GET /api/network-security-groups/associations/{kind}/{id}] */
    public JsonNode getAssociation(String kind, String id) {
        return c.send("GET", "/api/network-security-groups/associations/" + HiokClient.segment(kind) + "/" + HiokClient.segment(id), null, null);
    }

    /** List. [GET /api/network-security-groups] */
    public JsonNode list() {
        return c.send("GET", "/api/network-security-groups", null, null);
    }

    /** Rules. [PUT /api/network-security-groups/{id}/rules] */
    public JsonNode rules(String id, Object body) {
        return c.send("PUT", "/api/network-security-groups/" + HiokClient.segment(id) + "/rules", body, null);
    }
}
