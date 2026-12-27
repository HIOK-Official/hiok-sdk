// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Communication operations. */
public final class CommunicationApi {
    private final HiokClient c;
    public CommunicationApi(HiokClient client) { this.c = client; }

    /** Add domain. [POST /api/Communication/services/{id}/domains] */
    public JsonNode addDomain(String id, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/domains", body, null);
    }

    /** Add sender. [POST /api/Communication/services/{id}/domains/{domainId}/senders] */
    public JsonNode addSender(String id, String domainId, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/domains/" + HiokClient.segment(domainId) + "/senders", body, null);
    }

    /** Create connector. [POST /api/Communication/services/{id}/connectors] */
    public JsonNode createConnector(String id, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/connectors", body, null);
    }

    /** Create push app. [POST /api/Communication/services/{id}/push-apps] */
    public JsonNode createPushApp(String id, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps", body, null);
    }

    /** Create service. [POST /api/Communication/services] */
    public JsonNode createService(Object body) {
        return c.send("POST", "/api/Communication/services", body, null);
    }

    /** Delete connector. [DELETE /api/Communication/services/{id}/connectors/{connectorId}] */
    public JsonNode deleteConnector(String id, String connectorId) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id) + "/connectors/" + HiokClient.segment(connectorId), null, null);
    }

    /** Delete domain. [DELETE /api/Communication/services/{id}/domains/{domainId}] */
    public JsonNode deleteDomain(String id, String domainId) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id) + "/domains/" + HiokClient.segment(domainId), null, null);
    }

    /** Delete message. [DELETE /api/Communication/services/{id}/emails/{messageId}] */
    public JsonNode deleteMessage(String id, String messageId) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id) + "/emails/" + HiokClient.segment(messageId), null, null);
    }

    /** Delete push app. [DELETE /api/Communication/services/{id}/push-apps/{appId}] */
    public JsonNode deletePushApp(String id, String appId) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps/" + HiokClient.segment(appId), null, null);
    }

    /** Delete push device. [DELETE /api/Communication/services/{id}/push-apps/{appId}/devices/{deviceId}] */
    public JsonNode deletePushDevice(String id, String appId, String deviceId) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps/" + HiokClient.segment(appId) + "/devices/" + HiokClient.segment(deviceId), null, null);
    }

    /** Delete sender. [DELETE /api/Communication/services/{id}/domains/{domainId}/senders/{senderId}] */
    public JsonNode deleteSender(String id, String domainId, String senderId) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id) + "/domains/" + HiokClient.segment(domainId) + "/senders/" + HiokClient.segment(senderId), null, null);
    }

    /** Delete service. [DELETE /api/Communication/services/{id}] */
    public JsonNode deleteService(String id) {
        return c.send("DELETE", "/api/Communication/services/" + HiokClient.segment(id), null, null);
    }

    /** Get message. [GET /api/Communication/services/{id}/emails/{messageId}] */
    public JsonNode getMessage(String id, String messageId) {
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/emails/" + HiokClient.segment(messageId), null, null);
    }

    /** Get service. [GET /api/Communication/services/{id}] */
    public JsonNode getService(String id) {
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id), null, null);
    }

    /** List connectors. [GET /api/Communication/services/{id}/connectors] */
    public JsonNode listConnectors(String id) {
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/connectors", null, null);
    }

    /** List domains. [GET /api/Communication/services/{id}/domains] */
    public JsonNode listDomains(String id) {
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/domains", null, null);
    }

    /** List messages. [GET /api/Communication/services/{id}/emails] */
    public JsonNode listMessages(String id, Object limit) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("limit", limit);
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/emails", null, query_);
    }
    public JsonNode listMessages(String id) {
        return listMessages(id, null);
    }

    /** List push apps. [GET /api/Communication/services/{id}/push-apps] */
    public JsonNode listPushApps(String id) {
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps", null, null);
    }

    /** List push devices. [GET /api/Communication/services/{id}/push-apps/{appId}/devices] */
    public JsonNode listPushDevices(String id, String appId, Object limit) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("limit", limit);
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps/" + HiokClient.segment(appId) + "/devices", null, query_);
    }
    public JsonNode listPushDevices(String id, String appId) {
        return listPushDevices(id, appId, null);
    }

    /** List push sends. [GET /api/Communication/services/{id}/push-apps/{appId}/sends] */
    public JsonNode listPushSends(String id, String appId, Object limit) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("limit", limit);
        return c.send("GET", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps/" + HiokClient.segment(appId) + "/sends", null, query_);
    }
    public JsonNode listPushSends(String id, String appId) {
        return listPushSends(id, appId, null);
    }

    /** List services. [GET /api/Communication/services] */
    public JsonNode listServices() {
        return c.send("GET", "/api/Communication/services", null, null);
    }

    /** Register push device. [POST /api/Communication/services/{id}/push-apps/{appId}/devices] */
    public JsonNode registerPushDevice(String id, String appId, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps/" + HiokClient.segment(appId) + "/devices", body, null);
    }

    /** Send email. [POST /api/Communication/services/{id}/emails] */
    public JsonNode sendEmail(String id, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/emails", body, null);
    }

    /** Send push. [POST /api/Communication/services/{id}/push-apps/{appId}/send] */
    public JsonNode sendPush(String id, String appId, Object body) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/push-apps/" + HiokClient.segment(appId) + "/send", body, null);
    }

    /** Verify domain. [POST /api/Communication/services/{id}/domains/{domainId}/verify] */
    public JsonNode verifyDomain(String id, String domainId) {
        return c.send("POST", "/api/Communication/services/" + HiokClient.segment(id) + "/domains/" + HiokClient.segment(domainId) + "/verify", null, null);
    }
}
