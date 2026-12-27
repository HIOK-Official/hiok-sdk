// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** K9sConsole operations. */
public final class K9sConsoleApi {
    private final HiokClient c;
    public K9sConsoleApi(HiokClient client) { this.c = client; }

    /** Console. [GET /api/kubernetes/clusters/{id}/console] */
    public JsonNode console(String id) {
        return c.send("GET", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/console", null, null);
    }

    /** Permission review. [POST /api/kubernetes/clusters/{id}/console-proxy/{path}] */
    public JsonNode permissionReview(String id, String path) {
        return c.send("POST", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/console-proxy/" + HiokClient.segment(path, true), null, null);
    }

    /** Proxy. [GET /api/kubernetes/clusters/{id}/console-proxy/{path}] */
    public JsonNode proxy(String id, String path) {
        return c.send("GET", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/console-proxy/" + HiokClient.segment(path, true), null, null);
    }

    /** Status. [GET /api/kubernetes/clusters/{id}/console/status] */
    public JsonNode status(String id) {
        return c.send("GET", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/console/status", null, null);
    }
}
