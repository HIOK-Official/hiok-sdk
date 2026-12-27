// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AiPublic operations. */
public final class AiPublicApi {
    private final HiokClient c;
    public AiPublicApi(HiokClient client) { this.c = client; }

    /** App auth. [GET /api/ai/apps/auth] */
    public JsonNode appAuth() {
        return c.send("GET", "/api/ai/apps/auth", null, null);
    }

    /** App launch. [GET /api/ai/apps/launch] */
    public JsonNode appLaunch(Object t) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("t", t);
        return c.send("GET", "/api/ai/apps/launch", null, query_);
    }
    public JsonNode appLaunch() {
        return appLaunch(null);
    }

    /** Job report. [POST /api/ai/jobs/{id}/report] */
    public JsonNode jobReport(String id, Object body) {
        return c.send("POST", "/api/ai/jobs/" + HiokClient.segment(id) + "/report", body, null);
    }

    /** Langfuse health. [GET /api/ai/langfuse/api/public/health] */
    public JsonNode langfuseHealth() {
        return c.send("GET", "/api/ai/langfuse/api/public/health", null, null);
    }

    /** Langfuse ingest. [POST /api/ai/langfuse/api/public/ingestion] */
    public JsonNode langfuseIngest(Object body) {
        return c.send("POST", "/api/ai/langfuse/api/public/ingestion", body, null);
    }

    /** Langfuse projects. [GET /api/ai/langfuse/api/public/projects] */
    public JsonNode langfuseProjects() {
        return c.send("GET", "/api/ai/langfuse/api/public/projects", null, null);
    }

    /** Mcp. [POST /api/ai/mcp] */
    public JsonNode mcp() {
        return c.send("POST", "/api/ai/mcp", null, null);
    }

    /** Mcp get. [GET /api/ai/mcp] */
    public JsonNode mcpGet() {
        return c.send("GET", "/api/ai/mcp", null, null);
    }

    /** Otlp. [POST /api/ai/otel/v1/traces] */
    public JsonNode otlp() {
        return c.send("POST", "/api/ai/otel/v1/traces", null, null);
    }

    /** Otlp post. [POST /api/ai/langfuse/api/public/otel/v1/traces] */
    public JsonNode otlpPost() {
        return c.send("POST", "/api/ai/langfuse/api/public/otel/v1/traces", null, null);
    }
}
