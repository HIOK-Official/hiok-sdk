// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** KubernetesManagement operations. */
public final class KubernetesManagementApi {
    private final HiokClient c;
    public KubernetesManagementApi(HiokClient client) { this.c = client; }

    /** Create. [POST /api/kubernetes/clusters/{id}/manage/{kind}] */
    public JsonNode create(String id, String kind, Object body, Object ns) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("ns", ns);
        return c.send("POST", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/manage/" + HiokClient.segment(kind), body, query_);
    }
    public JsonNode create(String id, String kind, Object body) {
        return create(id, kind, body, null);
    }

    /** Delete. [DELETE /api/kubernetes/clusters/{id}/manage/{kind}/{name}] */
    public JsonNode delete(String id, String kind, String name, Object body, Object ns) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("ns", ns);
        return c.send("DELETE", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/manage/" + HiokClient.segment(kind) + "/" + HiokClient.segment(name), body, query_);
    }
    public JsonNode delete(String id, String kind, String name, Object body) {
        return delete(id, kind, name, body, null);
    }

    /** Get. [GET /api/kubernetes/clusters/{id}/manage/{kind}/{name}] */
    public JsonNode get(String id, String kind, String name, Object ns) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("ns", ns);
        return c.send("GET", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/manage/" + HiokClient.segment(kind) + "/" + HiokClient.segment(name), null, query_);
    }
    public JsonNode get(String id, String kind, String name) {
        return get(id, kind, name, null);
    }

    /** Update. [PUT /api/kubernetes/clusters/{id}/manage/{kind}/{name}] */
    public JsonNode update(String id, String kind, String name, Object body, Object ns) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("ns", ns);
        return c.send("PUT", "/api/kubernetes/clusters/" + HiokClient.segment(id) + "/manage/" + HiokClient.segment(kind) + "/" + HiokClient.segment(name), body, query_);
    }
    public JsonNode update(String id, String kind, String name, Object body) {
        return update(id, kind, name, body, null);
    }
}
