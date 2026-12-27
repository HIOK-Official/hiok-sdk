// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PhotosShare operations. */
public final class PhotosShareApi {
    private final HiokClient c;
    public PhotosShareApi(HiokClient client) { this.c = client; }

    /** Get. [GET /api/photos/shared/{token}] */
    public JsonNode get(String token) {
        return c.send("GET", "/api/photos/shared/" + HiokClient.segment(token), null, null);
    }

    /** Get file. [GET /api/photos/shared/{token}/items/{id}/file] */
    public JsonNode getFile(String token, String id, Object save) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("save", save);
        return c.send("GET", "/api/photos/shared/" + HiokClient.segment(token) + "/items/" + HiokClient.segment(id) + "/file", null, query_);
    }
    public JsonNode getFile(String token, String id) {
        return getFile(token, id, null);
    }

    /** Get file head. [HEAD /api/photos/shared/{token}/items/{id}/file] */
    public JsonNode getFileHead(String token, String id, Object save) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("save", save);
        return c.send("HEAD", "/api/photos/shared/" + HiokClient.segment(token) + "/items/" + HiokClient.segment(id) + "/file", null, query_);
    }
    public JsonNode getFileHead(String token, String id) {
        return getFileHead(token, id, null);
    }

    /** Get picture. [GET /api/photos/shared/{token}/items/{id}/{part}] */
    public JsonNode getPicture(String token, String id, String part) {
        return c.send("GET", "/api/photos/shared/" + HiokClient.segment(token) + "/items/" + HiokClient.segment(id) + "/" + HiokClient.segment(part), null, null);
    }

    /** Open. [POST /api/photos/shared/{token}/open] */
    public JsonNode open(String token, Object body) {
        return c.send("POST", "/api/photos/shared/" + HiokClient.segment(token) + "/open", body, null);
    }
}
