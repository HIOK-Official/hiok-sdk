// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** ResourceGroups operations. */
public final class ResourceGroupsApi {
    private final HiokClient c;
    public ResourceGroupsApi(HiokClient client) { this.c = client; }

    /** Create resource group. [POST /api/resourcegroups] */
    public JsonNode createResourceGroup(Object body) {
        return c.send("POST", "/api/resourcegroups", body, null);
    }

    /** Delete resource group. [DELETE /api/resourcegroups/{id}] */
    public JsonNode deleteResourceGroup(String id) {
        return c.send("DELETE", "/api/resourcegroups/" + HiokClient.segment(id), null, null);
    }

    /** List resource groups. [GET /api/resourcegroups] */
    public JsonNode listResourceGroups() {
        return c.send("GET", "/api/resourcegroups", null, null);
    }

    /** Move into resource group. [POST /api/resourcegroups/{id}/resources] */
    public JsonNode moveIntoResourceGroup(String id, Object body) {
        return c.send("POST", "/api/resourcegroups/" + HiokClient.segment(id) + "/resources", body, null);
    }
}
