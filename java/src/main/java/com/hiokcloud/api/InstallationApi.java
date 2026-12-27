// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Installation operations. */
public final class InstallationApi {
    private final HiokClient c;
    public InstallationApi(HiokClient client) { this.c = client; }

    /** Activate. [POST /api/installation/licence] */
    public JsonNode activate(Object body) {
        return c.send("POST", "/api/installation/licence", body, null);
    }

    /** Add account. [POST /api/installation/accounts] */
    public JsonNode addAccount(Object body) {
        return c.send("POST", "/api/installation/accounts", body, null);
    }

    /** Get. [GET /api/installation] */
    public JsonNode get() {
        return c.send("GET", "/api/installation", null, null);
    }
}
