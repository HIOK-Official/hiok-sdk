// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Support operations. */
public final class SupportApi {
    private final HiokClient c;
    public SupportApi(HiokClient client) { this.c = client; }

    /** Add files. [POST /api/support/tickets/{id}/files] */
    public JsonNode addFiles(String id, Object body) {
        return c.send("POST", "/api/support/tickets/" + HiokClient.segment(id) + "/files", body, null);
    }

    /** Close. [POST /api/support/tickets/{id}/close] */
    public JsonNode close(String id, Object body) {
        return c.send("POST", "/api/support/tickets/" + HiokClient.segment(id) + "/close", body, null);
    }

    /** Mine. [GET /api/support/tickets] */
    public JsonNode mine() {
        return c.send("GET", "/api/support/tickets", null, null);
    }

    /** Open file. [GET /api/support/files/{id}] */
    public JsonNode openFile(String id) {
        return c.send("GET", "/api/support/files/" + HiokClient.segment(id), null, null);
    }

    /** Raise. [POST /api/support/tickets] */
    public JsonNode raise(Object body) {
        return c.send("POST", "/api/support/tickets", body, null);
    }

    /** Remove file. [DELETE /api/support/files/{id}] */
    public JsonNode removeFile(String id) {
        return c.send("DELETE", "/api/support/files/" + HiokClient.segment(id), null, null);
    }

    /** Upload. [POST /api/support/files] */
    public JsonNode upload(Map<String, String> form, Map<String, HiokClient.FilePart> files) {
        return c.sendMultipart("POST", "/api/support/files", form, files, null);
    }
}
