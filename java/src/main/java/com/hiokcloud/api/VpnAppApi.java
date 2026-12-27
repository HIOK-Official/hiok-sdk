// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** VpnApp operations. */
public final class VpnAppApi {
    private final HiokClient c;
    public VpnAppApi(HiokClient client) { this.c = client; }

    /** Address. [GET /api/vpn/app/address] */
    public JsonNode address() {
        return c.send("GET", "/api/vpn/app/address", null, null);
    }

    /** Close. [DELETE /api/vpn/app/account] */
    public JsonNode close() {
        return c.send("DELETE", "/api/vpn/app/account", null, null);
    }

    /** History. [GET /api/vpn/app/history] */
    public JsonNode history() {
        return c.send("GET", "/api/vpn/app/history", null, null);
    }

    /** Me. [GET /api/vpn/app/me] */
    public JsonNode me() {
        return c.send("GET", "/api/vpn/app/me", null, null);
    }

    /** Purchase. [POST /api/vpn/app/purchase] */
    public JsonNode purchase(Object body) {
        return c.send("POST", "/api/vpn/app/purchase", body, null);
    }

    /** Regions. [GET /api/vpn/app/regions] */
    public JsonNode regions() {
        return c.send("GET", "/api/vpn/app/regions", null, null);
    }

    /** Remove. [DELETE /api/vpn/app/phones/{id}] */
    public JsonNode remove(String id) {
        return c.send("DELETE", "/api/vpn/app/phones/" + HiokClient.segment(id), null, null);
    }

    /** Rename. [PUT /api/vpn/app/phones/{id}] */
    public JsonNode rename(String id, Object body) {
        return c.send("PUT", "/api/vpn/app/phones/" + HiokClient.segment(id), body, null);
    }

    /** Save details. [POST /api/vpn/app/details] */
    public JsonNode saveDetails(Object body) {
        return c.send("POST", "/api/vpn/app/details", body, null);
    }

    /** Sign in. [POST /api/vpn/app/sign-in] */
    public JsonNode signIn(Object body) {
        return c.send("POST", "/api/vpn/app/sign-in", body, null);
    }

    /** Start. [GET /api/vpn/app/start] */
    public JsonNode start() {
        return c.send("GET", "/api/vpn/app/start", null, null);
    }

    /** Trial. [POST /api/vpn/app/trial] */
    public JsonNode trial(Object body) {
        return c.send("POST", "/api/vpn/app/trial", body, null);
    }
}
