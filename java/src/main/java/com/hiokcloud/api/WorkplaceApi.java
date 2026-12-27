// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** Workplace operations. */
public final class WorkplaceApi {
    private final HiokClient c;
    public WorkplaceApi(HiokClient client) { this.c = client; }

    /** Accept. [POST /api/workplace/invitations/{invitationId}/accept] */
    public JsonNode accept(String invitationId) {
        return c.send("POST", "/api/workplace/invitations/" + HiokClient.segment(invitationId) + "/accept", null, null);
    }

    /** Create. [POST /api/workplace/{id}/mailboxes] */
    public JsonNode create(String id, Object body) {
        return c.send("POST", "/api/workplace/" + HiokClient.segment(id) + "/mailboxes", body, null);
    }

    /** Invitations. [GET /api/workplace/invitations] */
    public JsonNode invitations() {
        return c.send("GET", "/api/workplace/invitations", null, null);
    }

    /** Invite member. [POST /api/workplace/{id}/mailboxes/{accountId}/invitations] */
    public JsonNode inviteMember(String id, String accountId, Object body) {
        return c.send("POST", "/api/workplace/" + HiokClient.segment(id) + "/mailboxes/" + HiokClient.segment(accountId) + "/invitations", body, null);
    }

    /** Mailboxes. [GET /api/workplace/{id}/mailboxes] */
    public JsonNode mailboxes(String id) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(id) + "/mailboxes", null, null);
    }

    /** Members. [GET /api/workplace/{id}/mailboxes/{accountId}/members] */
    public JsonNode members(String id, String accountId) {
        return c.send("GET", "/api/workplace/" + HiokClient.segment(id) + "/mailboxes/" + HiokClient.segment(accountId) + "/members", null, null);
    }

    /** Plan. [GET /api/workplace/plan] */
    public JsonNode plan() {
        return c.send("GET", "/api/workplace/plan", null, null);
    }

    /** Revoke. [DELETE /api/workplace/{id}/mailboxes/{accountId}/members/{memberId}] */
    public JsonNode revoke(String id, String accountId, String memberId) {
        return c.send("DELETE", "/api/workplace/" + HiokClient.segment(id) + "/mailboxes/" + HiokClient.segment(accountId) + "/members/" + HiokClient.segment(memberId), null, null);
    }
}
