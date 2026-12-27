// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** StorageImport operations. */
public final class StorageImportApi {
    private final HiokClient c;
    public StorageImportApi(HiokClient client) { this.c = client; }

    /** Cancel. [DELETE /api/storageaccount/{accountId}/imports/{jobId}] */
    public JsonNode cancel(String accountId, String jobId) {
        return c.send("DELETE", "/api/storageaccount/" + HiokClient.segment(accountId) + "/imports/" + HiokClient.segment(jobId), null, null);
    }

    /** List. [GET /api/storageaccount/{accountId}/imports] */
    public JsonNode list(String accountId) {
        return c.send("GET", "/api/storageaccount/" + HiokClient.segment(accountId) + "/imports", null, null);
    }

    /** Start. [POST /api/storageaccount/{accountId}/imports] */
    public JsonNode start(String accountId, Object body) {
        return c.send("POST", "/api/storageaccount/" + HiokClient.segment(accountId) + "/imports", body, null);
    }
}
