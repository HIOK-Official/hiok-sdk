// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** IphoneProfile operations. */
public final class IphoneProfileApi {
    private final HiokClient c;
    public IphoneProfileApi(HiokClient client) { this.c = client; }

    /** Get. [GET /api/mail/iphone] */
    public JsonNode get(Object signed) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("signed", signed);
        return c.send("GET", "/api/mail/iphone", null, query_);
    }
    public JsonNode get() {
        return get(null);
    }
}
