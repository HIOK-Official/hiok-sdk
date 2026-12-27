// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AiConsole operations. */
public final class AiConsoleApi {
    private final HiokClient c;
    public AiConsoleApi(HiokClient client) { this.c = client; }

    /** Add connection. [POST /api/ai/connections] */
    public JsonNode addConnection(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/connections", body, query_);
    }
    public JsonNode addConnection(Object body) {
        return addConnection(body, null);
    }

    /** Add guardrail. [POST /api/ai/guardrails] */
    public JsonNode addGuardrail(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/guardrails", body, query_);
    }
    public JsonNode addGuardrail(Object body) {
        return addGuardrail(body, null);
    }

    /** Catalog. [GET /api/ai/catalog] */
    public JsonNode catalog() {
        return c.send("GET", "/api/ai/catalog", null, null);
    }

    /** Connections. [GET /api/ai/connections] */
    public JsonNode connections(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/connections", null, query_);
    }
    public JsonNode connections() {
        return connections(null);
    }

    /** Create key. [POST /api/ai/keys] */
    public JsonNode createKey(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/keys", body, query_);
    }
    public JsonNode createKey(Object body) {
        return createKey(body, null);
    }

    /** Delete connection. [DELETE /api/ai/connections/{id}] */
    public JsonNode deleteConnection(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/connections/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteConnection(String id) {
        return deleteConnection(id, null);
    }

    /** Delete guardrail. [DELETE /api/ai/guardrails/{id}] */
    public JsonNode deleteGuardrail(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/guardrails/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteGuardrail(String id) {
        return deleteGuardrail(id, null);
    }

    /** Get settings. [GET /api/ai/settings] */
    public JsonNode getSettings(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/settings", null, query_);
    }
    public JsonNode getSettings() {
        return getSettings(null);
    }

    /** Guardrails. [GET /api/ai/guardrails] */
    public JsonNode guardrails(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/guardrails", null, query_);
    }
    public JsonNode guardrails() {
        return guardrails(null);
    }

    /** Hf files. [GET /api/ai/hf/files] */
    public JsonNode hfFiles(Object repo, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("repo", repo);
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/hf/files", null, query_);
    }
    public JsonNode hfFiles() {
        return hfFiles(null, null);
    }

    /** Hf search. [GET /api/ai/hf/search] */
    public JsonNode hfSearch(Object q, Object kind, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("q", q);
        query_.put("kind", kind);
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/hf/search", null, query_);
    }
    public JsonNode hfSearch() {
        return hfSearch(null, null, null);
    }

    /** Keys. [GET /api/ai/keys] */
    public JsonNode keys(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/keys", null, query_);
    }
    public JsonNode keys() {
        return keys(null);
    }

    /** Models. [GET /api/ai/models] */
    public JsonNode models(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/models", null, query_);
    }
    public JsonNode models() {
        return models(null);
    }

    /** Overview. [GET /api/ai/overview] */
    public JsonNode overview(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/overview", null, query_);
    }
    public JsonNode overview() {
        return overview(null);
    }

    /** Playground. [POST /api/ai/playground/chat] */
    public JsonNode playground(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/playground/chat", null, query_);
    }
    public JsonNode playground() {
        return playground(null);
    }

    /** Playground embeddings. [POST /api/ai/playground/embeddings] */
    public JsonNode playgroundEmbeddings(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/playground/embeddings", body, query_);
    }
    public JsonNode playgroundEmbeddings(Object body) {
        return playgroundEmbeddings(body, null);
    }

    /** Providers. [GET /api/ai/providers] */
    public JsonNode providers() {
        return c.send("GET", "/api/ai/providers", null, null);
    }

    /** Put settings. [PUT /api/ai/settings] */
    public JsonNode putSettings(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/settings", body, query_);
    }
    public JsonNode putSettings(Object body) {
        return putSettings(body, null);
    }

    /** Requests. [GET /api/ai/requests] */
    public JsonNode requests(Object suiteId, Object page, Object status, Object model) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("page", page);
        query_.put("status", status);
        query_.put("model", model);
        return c.send("GET", "/api/ai/requests", null, query_);
    }
    public JsonNode requests() {
        return requests(null, null, null, null);
    }

    /** Revoke key. [DELETE /api/ai/keys/{id}] */
    public JsonNode revokeKey(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/keys/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode revokeKey(String id) {
        return revokeKey(id, null);
    }

    /** Score. [POST /api/ai/traces/{id}/scores] */
    public JsonNode score(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/traces/" + HiokClient.segment(id) + "/scores", body, query_);
    }
    public JsonNode score(String id, Object body) {
        return score(id, body, null);
    }

    /** Subscriptions. [GET /api/ai/subscriptions] */
    public JsonNode subscriptions() {
        return c.send("GET", "/api/ai/subscriptions", null, null);
    }

    /** Test connection. [POST /api/ai/connections/{id}/test] */
    public JsonNode testConnection(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/connections/" + HiokClient.segment(id) + "/test", null, query_);
    }
    public JsonNode testConnection(String id) {
        return testConnection(id, null);
    }

    /** Test guardrail. [POST /api/ai/guardrails/test] */
    public JsonNode testGuardrail(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/guardrails/test", body, query_);
    }
    public JsonNode testGuardrail(Object body) {
        return testGuardrail(body, null);
    }

    /** Trace. [GET /api/ai/traces/{id}] */
    public JsonNode trace(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/traces/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode trace(String id) {
        return trace(id, null);
    }

    /** Traces. [GET /api/ai/traces] */
    public JsonNode traces(Object suiteId, Object q, Object source, Object status, Object session, Object page) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("q", q);
        query_.put("source", source);
        query_.put("status", status);
        query_.put("session", session);
        query_.put("page", page);
        return c.send("GET", "/api/ai/traces", null, query_);
    }
    public JsonNode traces() {
        return traces(null, null, null, null, null, null);
    }

    /** Update connection. [PUT /api/ai/connections/{id}] */
    public JsonNode updateConnection(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/connections/" + HiokClient.segment(id), body, query_);
    }
    public JsonNode updateConnection(String id, Object body) {
        return updateConnection(id, body, null);
    }

    /** Update guardrail. [PUT /api/ai/guardrails/{id}] */
    public JsonNode updateGuardrail(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/guardrails/" + HiokClient.segment(id), body, query_);
    }
    public JsonNode updateGuardrail(String id, Object body) {
        return updateGuardrail(id, body, null);
    }

    /** Update key. [PUT /api/ai/keys/{id}] */
    public JsonNode updateKey(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/keys/" + HiokClient.segment(id), body, query_);
    }
    public JsonNode updateKey(String id, Object body) {
        return updateKey(id, body, null);
    }

    /** Usage. [GET /api/ai/usage] */
    public JsonNode usage(Object suiteId, Object days) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("days", days);
        return c.send("GET", "/api/ai/usage", null, query_);
    }
    public JsonNode usage() {
        return usage(null, null);
    }
}
