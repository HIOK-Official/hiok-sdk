// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** OAuth operations. */
public final class OAuthApi {
    private final HiokClient c;
    public OAuthApi(HiokClient client) { this.c = client; }

    /** Finish sign in. [POST /api/OAuth/token/second] */
    public JsonNode finishSignIn(Object body, Object handoff) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("handoff", handoff);
        return c.send("POST", "/api/OAuth/token/second", body, query_);
    }
    public JsonNode finishSignIn(Object body) {
        return finishSignIn(body, null);
    }

    /** Get client token. [POST /api/OAuth/token/client] */
    public JsonNode getClientToken(Object body) {
        return c.send("POST", "/api/OAuth/token/client", body, null);
    }

    /** Get token. [POST /api/OAuth/token] */
    public JsonNode getToken(Object body, Object handoff) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("handoff", handoff);
        return c.send("POST", "/api/OAuth/token", body, query_);
    }
    public JsonNode getToken(Object body) {
        return getToken(body, null);
    }

    /** Issue handoff. [POST /api/OAuth/handoff] */
    public JsonNode issueHandoff(Object body) {
        return c.send("POST", "/api/OAuth/handoff", body, null);
    }

    /** Mail second step. [POST /api/OAuth/token/second/email] */
    public JsonNode mailSecondStep(Object body) {
        return c.send("POST", "/api/OAuth/token/second/email", body, null);
    }

    /** Redeem handoff. [POST /api/OAuth/handoff/redeem] */
    public JsonNode redeemHandoff(Object body) {
        return c.send("POST", "/api/OAuth/handoff/redeem", body, null);
    }
}
