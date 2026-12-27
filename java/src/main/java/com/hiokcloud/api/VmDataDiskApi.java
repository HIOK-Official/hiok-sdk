// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** VmDataDisk operations. */
public final class VmDataDiskApi {
    private final HiokClient c;
    public VmDataDiskApi(HiokClient client) { this.c = client; }

    /** Attach. [POST /api/vm-disks/{id}/attach] */
    public JsonNode attach(String id, Object body) {
        return c.send("POST", "/api/vm-disks/" + HiokClient.segment(id) + "/attach", body, null);
    }

    /** Boot config. [GET /api/vm-boot/{vm}] */
    public JsonNode bootConfig(String vm) {
        return c.send("GET", "/api/vm-boot/" + HiokClient.segment(vm), null, null);
    }

    /** Boot order. [PUT /api/vm-boot/{vm}/order] */
    public JsonNode bootOrder(String vm, Object body) {
        return c.send("PUT", "/api/vm-boot/" + HiokClient.segment(vm) + "/order", body, null);
    }

    /** Browse. [GET /api/vm-disks/{id}/browse] */
    public JsonNode browse(String id, Object path, Object fs) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("path", path);
        query_.put("fs", fs);
        return c.send("GET", "/api/vm-disks/" + HiokClient.segment(id) + "/browse", null, query_);
    }
    public JsonNode browse(String id) {
        return browse(id, null, null);
    }

    /** Create. [POST /api/vm-disks] */
    public JsonNode create(Object body) {
        return c.send("POST", "/api/vm-disks", body, null);
    }

    /** Delete. [DELETE /api/vm-disks/{id}] */
    public JsonNode delete(String id) {
        return c.send("DELETE", "/api/vm-disks/" + HiokClient.segment(id), null, null);
    }

    /** Detach. [POST /api/vm-disks/{id}/detach] */
    public JsonNode detach(String id) {
        return c.send("POST", "/api/vm-disks/" + HiokClient.segment(id) + "/detach", null, null);
    }

    /** Download file. [GET /api/vm-disks/{id}/file] */
    public JsonNode downloadFile(String id, Object path, Object fs) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("path", path);
        query_.put("fs", fs);
        return c.send("GET", "/api/vm-disks/" + HiokClient.segment(id) + "/file", null, query_);
    }
    public JsonNode downloadFile(String id) {
        return downloadFile(id, null, null);
    }

    /** List. [GET /api/vm-disks] */
    public JsonNode list(Object vm) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("vm", vm);
        return c.send("GET", "/api/vm-disks", null, query_);
    }
    public JsonNode list() {
        return list(null);
    }

    /** Media. [POST /api/vm-boot/{vm}/media] */
    public JsonNode media(String vm, Object body) {
        return c.send("POST", "/api/vm-boot/" + HiokClient.segment(vm) + "/media", body, null);
    }

    /** Mount share. [POST /api/vm-disks/mount-share/{vm}] */
    public JsonNode mountShare(String vm, Object body) {
        return c.send("POST", "/api/vm-disks/mount-share/" + HiokClient.segment(vm), body, null);
    }

    /** Resize. [PUT /api/vm-disks/{id}/size] */
    public JsonNode resize(String id, Object body) {
        return c.send("PUT", "/api/vm-disks/" + HiokClient.segment(id) + "/size", body, null);
    }

    /** Snapshots. [GET /api/vm-disks/{id}/snapshots] */
    public JsonNode snapshots(String id) {
        return c.send("GET", "/api/vm-disks/" + HiokClient.segment(id) + "/snapshots", null, null);
    }
}
