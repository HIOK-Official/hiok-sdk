// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** ExternalMail operations. */
public final class ExternalMailApi {
    private final HiokClient c;
    public ExternalMailApi(HiokClient client) { this.c = client; }

    /** Attempts. [GET /api/workplace/{service}/external-accounts/{connection}/attempts] */
    public JsonNode attempts(String service, String connection) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection) + "/attempts", null, null);
    }

    /** Capabilities. [GET /api/workplace/{service}/external-accounts/capabilities] */
    public JsonNode capabilities(String service) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/capabilities", null, null);
    }

    /** Complete oauth. [POST /api/workplace/external-accounts/oauth/complete] */
    public JsonNode completeOAuth(Object body) {
        return c.send("POST", "/api/workplace/external-accounts/oauth/complete", body, null);
    }

    /** Discover. [POST /api/workplace/{service}/external-accounts/{connection}/discover] */
    public JsonNode discover(String service, String connection) {
        return c.send("POST", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection) + "/discover", null, null);
    }

    /** Folders. [GET /api/workplace/{service}/external-accounts/{connection}/folders] */
    public JsonNode folders(String service, String connection) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection) + "/folders", null, null);
    }

    /** Link. [POST /api/workplace/{service}/external-accounts] */
    public JsonNode link(String service, Object body) {
        return c.send("POST", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts", body, null);
    }

    /** List. [GET /api/workplace/{service}/external-accounts] */
    public JsonNode list(String service) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts", null, null);
    }

    /** Map. [POST /api/workplace/{service}/external-accounts/{connection}/mappings] */
    public JsonNode map(String service, String connection, Object body) {
        return c.send("POST", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection) + "/mappings", body, null);
    }

    /** Mappings. [GET /api/workplace/{service}/external-accounts/{connection}/mappings] */
    public JsonNode mappings(String service, String connection) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection) + "/mappings", null, null);
    }

    /** Revoke. [DELETE /api/workplace/{service}/external-accounts/{connection}] */
    public JsonNode revoke(String service, String connection) {
        return c.send("DELETE", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection), null, null);
    }

    /** Start oauth. [POST /api/workplace/{service}/external-accounts/oauth/start] */
    public JsonNode startOAuth(String service, Object body) {
        return c.send("POST", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/oauth/start", body, null);
    }

    /** Status. [GET /api/workplace/{service}/external-accounts/{connection}/status] */
    public JsonNode status(String service, String connection) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(service) + "/external-accounts/" + HiokClient.segment(connection) + "/status", null, null);
    }
}
