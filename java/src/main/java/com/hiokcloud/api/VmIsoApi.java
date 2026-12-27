// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** VmIso operations. */
public final class VmIsoApi {
    private final HiokClient c;
    public VmIsoApi(HiokClient client) { this.c = client; }

    /** Abort upload. [DELETE /api/VirtualMachine/iso/uploads/{uploadId}] */
    public JsonNode abortUpload(String uploadId, Object region) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("region", region);
        return c.send("DELETE", "/api/VirtualMachine/iso/uploads/" + HiokClient.segment(uploadId), null, query_);
    }
    public JsonNode abortUpload(String uploadId) {
        return abortUpload(uploadId, null);
    }

    /** Complete. [POST /api/VirtualMachine/iso/uploads/{uploadId}/complete] */
    public JsonNode complete(String uploadId, Object body) {
        return c.send("POST", "/api/VirtualMachine/iso/uploads/" + HiokClient.segment(uploadId) + "/complete", body, null);
    }

    /** Delete. [DELETE /api/VirtualMachine/iso/{name}] */
    public JsonNode delete(String name, Object region) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("region", region);
        return c.send("DELETE", "/api/VirtualMachine/iso/" + HiokClient.segment(name), null, query_);
    }
    public JsonNode delete(String name) {
        return delete(name, null);
    }

    /** Import. [POST /api/VirtualMachine/iso/import] */
    public JsonNode import_(Object body) {
        return c.send("POST", "/api/VirtualMachine/iso/import", body, null);
    }

    /** List. [GET /api/VirtualMachine/iso] */
    public JsonNode list(Object region) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("region", region);
        return c.send("GET", "/api/VirtualMachine/iso", null, query_);
    }
    public JsonNode list() {
        return list(null);
    }

    /** Start upload. [POST /api/VirtualMachine/iso/uploads] */
    public JsonNode startUpload(Object body) {
        return c.send("POST", "/api/VirtualMachine/iso/uploads", body, null);
    }

    /** Write slice. [PUT /api/VirtualMachine/iso/uploads/{uploadId}] */
    public JsonNode writeSlice(String uploadId, Object offset, Object region) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("offset", offset);
        query_.put("region", region);
        return c.send("PUT", "/api/VirtualMachine/iso/uploads/" + HiokClient.segment(uploadId), null, query_);
    }
    public JsonNode writeSlice(String uploadId) {
        return writeSlice(uploadId, null, null);
    }
}
