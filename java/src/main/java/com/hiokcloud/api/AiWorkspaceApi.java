// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AiWorkspace operations. */
public final class AiWorkspaceApi {
    private final HiokClient c;
    public AiWorkspaceApi(HiokClient client) { this.c = client; }

    /** Add mcp. [POST /api/ai/mcp-servers] */
    public JsonNode addMcp(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/mcp-servers", body, query_);
    }
    public JsonNode addMcp(Object body) {
        return addMcp(body, null);
    }

    /** Agent run. [GET /api/ai/agent-runs/{id}] */
    public JsonNode agentRun(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/agent-runs/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode agentRun(String id) {
        return agentRun(id, null);
    }

    /** Agent runs. [GET /api/ai/agents/{id}/runs] */
    public JsonNode agentRuns(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/agents/" + HiokClient.segment(id) + "/runs", null, query_);
    }
    public JsonNode agentRuns(String id) {
        return agentRuns(id, null);
    }

    /** Agents. [GET /api/ai/agents] */
    public JsonNode agents(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/agents", null, query_);
    }
    public JsonNode agents() {
        return agents(null);
    }

    /** App logs. [GET /api/ai/apps/{id}/logs] */
    public JsonNode appLogs(String id, Object suiteId, Object tail) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("tail", tail);
        return c.send("GET", "/api/ai/apps/" + HiokClient.segment(id) + "/logs", null, query_);
    }
    public JsonNode appLogs(String id) {
        return appLogs(id, null, null);
    }

    /** Apps. [GET /api/ai/apps] */
    public JsonNode apps(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/apps", null, query_);
    }
    public JsonNode apps() {
        return apps(null);
    }

    /** Cancel agent run. [POST /api/ai/agent-runs/{id}/cancel] */
    public JsonNode cancelAgentRun(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/agent-runs/" + HiokClient.segment(id) + "/cancel", null, query_);
    }
    public JsonNode cancelAgentRun(String id) {
        return cancelAgentRun(id, null);
    }

    /** Cancel job. [POST /api/ai/jobs/{id}/cancel] */
    public JsonNode cancelJob(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/jobs/" + HiokClient.segment(id) + "/cancel", null, query_);
    }
    public JsonNode cancelJob(String id) {
        return cancelJob(id, null);
    }

    /** Create agent. [POST /api/ai/agents] */
    public JsonNode createAgent(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/agents", body, query_);
    }
    public JsonNode createAgent(Object body) {
        return createAgent(body, null);
    }

    /** Create deployment. [POST /api/ai/deployments] */
    public JsonNode createDeployment(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/deployments", body, query_);
    }
    public JsonNode createDeployment(Object body) {
        return createDeployment(body, null);
    }

    /** Create workflow. [POST /api/ai/workflows] */
    public JsonNode createWorkflow(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/workflows", body, query_);
    }
    public JsonNode createWorkflow(Object body) {
        return createWorkflow(body, null);
    }

    /** Dataset. [GET /api/ai/datasets/{id}] */
    public JsonNode dataset(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/datasets/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode dataset(String id) {
        return dataset(id, null);
    }

    /** Datasets. [GET /api/ai/datasets] */
    public JsonNode datasets(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/datasets", null, query_);
    }
    public JsonNode datasets() {
        return datasets(null);
    }

    /** Delete agent. [DELETE /api/ai/agents/{id}] */
    public JsonNode deleteAgent(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/agents/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteAgent(String id) {
        return deleteAgent(id, null);
    }

    /** Delete app. [DELETE /api/ai/apps/{id}] */
    public JsonNode deleteApp(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/apps/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteApp(String id) {
        return deleteApp(id, null);
    }

    /** Delete dataset. [DELETE /api/ai/datasets/{id}] */
    public JsonNode deleteDataset(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/datasets/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteDataset(String id) {
        return deleteDataset(id, null);
    }

    /** Delete deployment. [DELETE /api/ai/deployments/{id}] */
    public JsonNode deleteDeployment(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/deployments/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteDeployment(String id) {
        return deleteDeployment(id, null);
    }

    /** Delete eval. [DELETE /api/ai/evals/{id}] */
    public JsonNode deleteEval(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/evals/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteEval(String id) {
        return deleteEval(id, null);
    }

    /** Delete mcp. [DELETE /api/ai/mcp-servers/{id}] */
    public JsonNode deleteMcp(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/mcp-servers/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteMcp(String id) {
        return deleteMcp(id, null);
    }

    /** Delete workflow. [DELETE /api/ai/workflows/{id}] */
    public JsonNode deleteWorkflow(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("DELETE", "/api/ai/workflows/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode deleteWorkflow(String id) {
        return deleteWorkflow(id, null);
    }

    /** Deployment logs. [GET /api/ai/deployments/{id}/logs] */
    public JsonNode deploymentLogs(String id, Object suiteId, Object replica, Object tail) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("replica", replica);
        query_.put("tail", tail);
        return c.send("GET", "/api/ai/deployments/" + HiokClient.segment(id) + "/logs", null, query_);
    }
    public JsonNode deploymentLogs(String id) {
        return deploymentLogs(id, null, null, null);
    }

    /** Deployments. [GET /api/ai/deployments] */
    public JsonNode deployments(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/deployments", null, query_);
    }
    public JsonNode deployments() {
        return deployments(null);
    }

    /** Eval. [GET /api/ai/evals/{id}] */
    public JsonNode eval(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/evals/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode eval(String id) {
        return eval(id, null);
    }

    /** Evals. [GET /api/ai/evals] */
    public JsonNode evals(Object suiteId, Object kind) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("kind", kind);
        return c.send("GET", "/api/ai/evals", null, query_);
    }
    public JsonNode evals() {
        return evals(null, null);
    }

    /** Import hf. [POST /api/ai/datasets/import-hf] */
    public JsonNode importHf(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/datasets/import-hf", body, query_);
    }
    public JsonNode importHf(Object body) {
        return importHf(body, null);
    }

    /** Job. [GET /api/ai/jobs/{id}] */
    public JsonNode job(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/jobs/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode job(String id) {
        return job(id, null);
    }

    /** Job file. [GET /api/ai/jobs/{id}/files] */
    public JsonNode jobFile(String id, Object path, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("path", path);
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/jobs/" + HiokClient.segment(id) + "/files", null, query_);
    }
    public JsonNode jobFile(String id) {
        return jobFile(id, null, null);
    }

    /** Jobs. [GET /api/ai/jobs] */
    public JsonNode jobs(Object suiteId, Object kind) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        query_.put("kind", kind);
        return c.send("GET", "/api/ai/jobs", null, query_);
    }
    public JsonNode jobs() {
        return jobs(null, null);
    }

    /** Launch app. [POST /api/ai/apps] */
    public JsonNode launchApp(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/apps", body, query_);
    }
    public JsonNode launchApp(Object body) {
        return launchApp(body, null);
    }

    /** Mcp servers. [GET /api/ai/mcp-servers] */
    public JsonNode mcpServers(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/mcp-servers", null, query_);
    }
    public JsonNode mcpServers() {
        return mcpServers(null);
    }

    /** Open app. [POST /api/ai/apps/{id}/open] */
    public JsonNode openApp(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/apps/" + HiokClient.segment(id) + "/open", null, query_);
    }
    public JsonNode openApp(String id) {
        return openApp(id, null);
    }

    /** Refresh mcp. [POST /api/ai/mcp-servers/{id}/refresh] */
    public JsonNode refreshMcp(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/mcp-servers/" + HiokClient.segment(id) + "/refresh", null, query_);
    }
    public JsonNode refreshMcp(String id) {
        return refreshMcp(id, null);
    }

    /** Run agent. [POST /api/ai/agents/{id}/runs] */
    public JsonNode runAgent(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/agents/" + HiokClient.segment(id) + "/runs", body, query_);
    }
    public JsonNode runAgent(String id, Object body) {
        return runAgent(id, body, null);
    }

    /** Run workflow. [POST /api/ai/workflows/{id}/runs] */
    public JsonNode runWorkflow(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/workflows/" + HiokClient.segment(id) + "/runs", body, query_);
    }
    public JsonNode runWorkflow(String id, Object body) {
        return runWorkflow(id, body, null);
    }

    /** Start app. [POST /api/ai/apps/{id}/start] */
    public JsonNode startApp(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/apps/" + HiokClient.segment(id) + "/start", null, query_);
    }
    public JsonNode startApp(String id) {
        return startApp(id, null);
    }

    /** Start deployment. [POST /api/ai/deployments/{id}/start] */
    public JsonNode startDeployment(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/deployments/" + HiokClient.segment(id) + "/start", null, query_);
    }
    public JsonNode startDeployment(String id) {
        return startDeployment(id, null);
    }

    /** Start eval. [POST /api/ai/evals] */
    public JsonNode startEval(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/evals", body, query_);
    }
    public JsonNode startEval(Object body) {
        return startEval(body, null);
    }

    /** Start job. [POST /api/ai/jobs] */
    public JsonNode startJob(Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/jobs", body, query_);
    }
    public JsonNode startJob(Object body) {
        return startJob(body, null);
    }

    /** Stop app. [POST /api/ai/apps/{id}/stop] */
    public JsonNode stopApp(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/apps/" + HiokClient.segment(id) + "/stop", null, query_);
    }
    public JsonNode stopApp(String id) {
        return stopApp(id, null);
    }

    /** Stop deployment. [POST /api/ai/deployments/{id}/stop] */
    public JsonNode stopDeployment(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("POST", "/api/ai/deployments/" + HiokClient.segment(id) + "/stop", null, query_);
    }
    public JsonNode stopDeployment(String id) {
        return stopDeployment(id, null);
    }

    /** Update agent. [PUT /api/ai/agents/{id}] */
    public JsonNode updateAgent(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/agents/" + HiokClient.segment(id), body, query_);
    }
    public JsonNode updateAgent(String id, Object body) {
        return updateAgent(id, body, null);
    }

    /** Update deployment. [PUT /api/ai/deployments/{id}] */
    public JsonNode updateDeployment(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/deployments/" + HiokClient.segment(id), body, query_);
    }
    public JsonNode updateDeployment(String id, Object body) {
        return updateDeployment(id, body, null);
    }

    /** Update workflow. [PUT /api/ai/workflows/{id}] */
    public JsonNode updateWorkflow(String id, Object body, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("PUT", "/api/ai/workflows/" + HiokClient.segment(id), body, query_);
    }
    public JsonNode updateWorkflow(String id, Object body) {
        return updateWorkflow(id, body, null);
    }

    /** Upload dataset. [POST /api/ai/datasets] */
    public JsonNode uploadDataset(Map<String, String> form, Map<String, HiokClient.FilePart> files, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.sendMultipart("POST", "/api/ai/datasets", form, files, query_);
    }
    public JsonNode uploadDataset(Map<String, String> form, Map<String, HiokClient.FilePart> files) {
        return uploadDataset(form, files, null);
    }

    /** Workflow run. [GET /api/ai/workflow-runs/{id}] */
    public JsonNode workflowRun(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/workflow-runs/" + HiokClient.segment(id), null, query_);
    }
    public JsonNode workflowRun(String id) {
        return workflowRun(id, null);
    }

    /** Workflow runs. [GET /api/ai/workflows/{id}/runs] */
    public JsonNode workflowRuns(String id, Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/workflows/" + HiokClient.segment(id) + "/runs", null, query_);
    }
    public JsonNode workflowRuns(String id) {
        return workflowRuns(id, null);
    }

    /** Workflows. [GET /api/ai/workflows] */
    public JsonNode workflows(Object suiteId) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("suiteId", suiteId);
        return c.send("GET", "/api/ai/workflows", null, query_);
    }
    public JsonNode workflows() {
        return workflows(null);
    }
}
