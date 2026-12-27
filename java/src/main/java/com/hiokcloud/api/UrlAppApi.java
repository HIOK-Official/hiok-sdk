// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** UrlApp operations. */
public final class UrlAppApi {
    private final HiokClient c;
    public UrlAppApi(HiokClient client) { this.c = client; }

    /** Bulk. [POST /api/url/links/bulk] */
    public JsonNode bulk(Object body) {
        return c.send("POST", "/api/url/links/bulk", body, null);
    }

    /** Change. [PUT /api/url/links/{id}] */
    public JsonNode change(String id, Object body) {
        return c.send("PUT", "/api/url/links/" + HiokClient.segment(id), body, null);
    }

    /** Check domain. [POST /api/url/domains/{code}/check] */
    public JsonNode checkDomain(String code) {
        return c.send("POST", "/api/url/domains/" + HiokClient.segment(code) + "/check", null, null);
    }

    /** Choose. [POST /api/url/plan] */
    public JsonNode choose(Object body) {
        return c.send("POST", "/api/url/plan", body, null);
    }

    /** Close. [POST /api/url/close] */
    public JsonNode close(Object body) {
        return c.send("POST", "/api/url/close", body, null);
    }

    /** Delete key. [DELETE /api/url/keys/{id}] */
    public JsonNode deleteKey(String id) {
        return c.send("DELETE", "/api/url/keys/" + HiokClient.segment(id), null, null);
    }

    /** Domain home. [PUT /api/url/domains/{code}] */
    public JsonNode domainHome(String code, Object body) {
        return c.send("PUT", "/api/url/domains/" + HiokClient.segment(code), body, null);
    }

    /** Domains. [GET /api/url/domains] */
    public JsonNode domains() {
        return c.send("GET", "/api/url/domains", null, null);
    }

    /** Export. [GET /api/url/stats/clicks.csv] */
    public JsonNode export(Object link, Object from, Object to, Object zone) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("link", link);
        query_.put("from", from);
        query_.put("to", to);
        query_.put("zone", zone);
        return c.send("GET", "/api/url/stats/clicks.csv", null, query_);
    }
    public JsonNode export() {
        return export(null, null, null, null);
    }

    /** Identity. [GET /api/url/identity] */
    public JsonNode identity() {
        return c.send("GET", "/api/url/identity", null, null);
    }

    /** Keys. [GET /api/url/keys] */
    public JsonNode keys() {
        return c.send("GET", "/api/url/keys", null, null);
    }

    /** Link. [GET /api/url/links/{id}] */
    public JsonNode link(String id) {
        return c.send("GET", "/api/url/links/" + HiokClient.segment(id), null, null);
    }

    /** Links. [GET /api/url/links] */
    public JsonNode links(Object search, Object tag, Object archived, Object before, Object take) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("search", search);
        query_.put("tag", tag);
        query_.put("archived", archived);
        query_.put("before", before);
        query_.put("take", take);
        return c.send("GET", "/api/url/links", null, query_);
    }
    public JsonNode links() {
        return links(null, null, null, null, null);
    }

    /** Me. [GET /api/url/me] */
    public JsonNode me() {
        return c.send("GET", "/api/url/me", null, null);
    }

    /** Name. [GET /api/url/names/{name}] */
    public JsonNode name(String name, Object domain) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("domain", domain);
        return c.send("GET", "/api/url/names/" + HiokClient.segment(name), null, query_);
    }
    public JsonNode name(String name) {
        return name(name, null);
    }

    /** New. [POST /api/url/links] */
    public JsonNode new_(Object body) {
        return c.send("POST", "/api/url/links", body, null);
    }

    /** New domain. [POST /api/url/domains] */
    public JsonNode newDomain(Object body) {
        return c.send("POST", "/api/url/domains", body, null);
    }

    /** New key. [POST /api/url/keys] */
    public JsonNode newKey(Object body) {
        return c.send("POST", "/api/url/keys", body, null);
    }

    /** Offer. [GET /api/url/plan/offer] */
    public JsonNode offer(Object plan, Object yearly) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("plan", plan);
        query_.put("yearly", yearly);
        return c.send("GET", "/api/url/plan/offer", null, query_);
    }
    public JsonNode offer() {
        return offer(null, null);
    }

    /** Qr. [POST /api/url/qr] */
    public JsonNode qr(Object body) {
        return c.send("POST", "/api/url/qr", body, null);
    }

    /** Qr of. [GET /api/url/links/{id}/qr.svg] */
    public JsonNode qrOf(String id) {
        return c.send("GET", "/api/url/links/" + HiokClient.segment(id) + "/qr.svg", null, null);
    }

    /** Remove. [DELETE /api/url/links/{id}] */
    public JsonNode remove(String id) {
        return c.send("DELETE", "/api/url/links/" + HiokClient.segment(id), null, null);
    }

    /** Remove domain. [DELETE /api/url/domains/{code}] */
    public JsonNode removeDomain(String code) {
        return c.send("DELETE", "/api/url/domains/" + HiokClient.segment(code), null, null);
    }

    /** Report. [POST /api/url/report] */
    public JsonNode report(Object body) {
        return c.send("POST", "/api/url/report", body, null);
    }

    /** Show identity. [POST /api/url/identity] */
    public JsonNode showIdentity() {
        return c.send("POST", "/api/url/identity", null, null);
    }

    /** Sign in. [POST /api/url/sign-in] */
    public JsonNode signIn(Object body) {
        return c.send("POST", "/api/url/sign-in", body, null);
    }

    /** Sign out here. [POST /api/url/sign-out] */
    public JsonNode signOutHere() {
        return c.send("POST", "/api/url/sign-out", null, null);
    }

    /** Start. [GET /api/url/start] */
    public JsonNode start() {
        return c.send("GET", "/api/url/start", null, null);
    }

    /** Stats. [GET /api/url/stats] */
    public JsonNode stats(Object link, Object from, Object to, Object zone) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("link", link);
        query_.put("from", from);
        query_.put("to", to);
        query_.put("zone", zone);
        return c.send("GET", "/api/url/stats", null, query_);
    }
    public JsonNode stats() {
        return stats(null, null, null, null);
    }

    /** Tags. [GET /api/url/tags] */
    public JsonNode tags() {
        return c.send("GET", "/api/url/tags", null, null);
    }

    /** Track. [PUT /api/url/tracking] */
    public JsonNode track(Object body) {
        return c.send("PUT", "/api/url/tracking", body, null);
    }
}
