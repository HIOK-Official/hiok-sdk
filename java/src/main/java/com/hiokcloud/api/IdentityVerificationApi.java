// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** IdentityVerification operations. */
public final class IdentityVerificationApi {
    private final HiokClient c;
    public IdentityVerificationApi(HiokClient client) { this.c = client; }

    /** Get. [GET /api/billing/identity] */
    public JsonNode get() {
        return c.send("GET", "/api/billing/identity", null, null);
    }

    /** Submit. [POST /api/billing/identity] */
    public JsonNode submit(Map<String, String> form, Map<String, HiokClient.FilePart> files) {
        return c.sendMultipart("POST", "/api/billing/identity", form, files, null);
    }
}
