// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** AdminMail operations. */
public final class AdminMailApi {
    private final HiokClient c;
    public AdminMailApi(HiokClient client) { this.c = client; }

    /** Accounts. [GET /api/admin/mail/accounts] */
    public JsonNode accounts() {
        return c.send("GET", "/api/admin/mail/accounts", null, null);
    }

    /** Attachment. [GET /api/admin/mail/accounts/{accountId}/messages/{id}/attachments/{attachmentId}] */
    public JsonNode attachment(String accountId, String id, String attachmentId) {
        return c.send("GET", "/api/admin/mail/accounts/" + HiokClient.segment(accountId) + "/messages/" + HiokClient.segment(id) + "/attachments/" + HiokClient.segment(attachmentId), null, null);
    }

    /** Message. [GET /api/admin/mail/accounts/{accountId}/messages/{id}] */
    public JsonNode message(String accountId, String id) {
        return c.send("GET", "/api/admin/mail/accounts/" + HiokClient.segment(accountId) + "/messages/" + HiokClient.segment(id), null, null);
    }

    /** Messages. [GET /api/admin/mail/accounts/{accountId}/messages] */
    public JsonNode messages(String accountId, Object folderId, Object q, Object page, Object pageSize) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("folderId", folderId);
        query_.put("q", q);
        query_.put("page", page);
        query_.put("pageSize", pageSize);
        return c.send("GET", "/api/admin/mail/accounts/" + HiokClient.segment(accountId) + "/messages", null, query_);
    }
    public JsonNode messages(String accountId) {
        return messages(accountId, null, null, null, null);
    }
}
