// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AiOpenAi operations. */
public final class AiOpenAiApi {
    private final HiokClient c;
    public AiOpenAiApi(HiokClient client) { this.c = client; }

    /** Agent run. [GET /api/ai/v1/agents/runs/{id}] */
    public JsonNode agentRun(String id) {
        return c.send("GET", "/api/ai/v1/agents/runs/" + HiokClient.segment(id), null, null);
    }

    /** Chat. [POST /api/ai/v1/chat/completions] */
    public JsonNode chat() {
        return c.send("POST", "/api/ai/v1/chat/completions", null, null);
    }

    /** Embeddings. [POST /api/ai/v1/embeddings] */
    public JsonNode embeddings() {
        return c.send("POST", "/api/ai/v1/embeddings", null, null);
    }

    /** Models. [GET /api/ai/v1/models] */
    public JsonNode models() {
        return c.send("GET", "/api/ai/v1/models", null, null);
    }

    /** Run agent. [POST /api/ai/v1/agents/{name}/runs] */
    public JsonNode runAgent(String name) {
        return c.send("POST", "/api/ai/v1/agents/" + HiokClient.segment(name) + "/runs", null, null);
    }

    /** Run workflow. [POST /api/ai/v1/workflows/{name}/runs] */
    public JsonNode runWorkflow(String name) {
        return c.send("POST", "/api/ai/v1/workflows/" + HiokClient.segment(name) + "/runs", null, null);
    }
}
