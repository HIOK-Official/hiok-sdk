// Generated from the HIOK API's OpenAPI document. Do not edit: run hiok-sdk/generator/generate.py.
package com.hiokcloud.api;

import com.hiokcloud.HiokClient;
import com.fasterxml.jackson.databind.JsonNode;
import java.util.LinkedHashMap;
import java.util.Map;

/** PhotosApp operations. */
public final class PhotosAppApi {
    private final HiokClient c;
    public PhotosAppApi(HiokClient client) { this.c = client; }

    /** Add to album. [POST /api/photos/albums/{id}/add] */
    public JsonNode addToAlbum(String id, Object body) {
        return c.send("POST", "/api/photos/albums/" + HiokClient.segment(id) + "/add", body, null);
    }

    /** Ask zip. [POST /api/photos/zip] */
    public JsonNode askZip(Object body) {
        return c.send("POST", "/api/photos/zip", body, null);
    }

    /** Changes. [GET /api/photos/changes] */
    public JsonNode changes(Object since) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("since", since);
        return c.send("GET", "/api/photos/changes", null, query_);
    }
    public JsonNode changes() {
        return changes(null);
    }

    /** Close. [POST /api/photos/close] */
    public JsonNode close(Object body) {
        return c.send("POST", "/api/photos/close", body, null);
    }

    /** Contacts. [GET /api/photos/contacts] */
    public JsonNode contacts(Object trashed) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("trashed", trashed);
        return c.send("GET", "/api/photos/contacts", null, query_);
    }
    public JsonNode contacts() {
        return contacts(null);
    }

    /** Create album. [POST /api/photos/albums] */
    public JsonNode createAlbum(Object body) {
        return c.send("POST", "/api/photos/albums", body, null);
    }

    /** Create share. [POST /api/photos/shares] */
    public JsonNode createShare(Object body) {
        return c.send("POST", "/api/photos/shares", body, null);
    }

    /** Delete. [POST /api/photos/items/delete] */
    public JsonNode delete(Object body) {
        return c.send("POST", "/api/photos/items/delete", body, null);
    }

    /** Delete album. [DELETE /api/photos/albums/{id}] */
    public JsonNode deleteAlbum(String id) {
        return c.send("DELETE", "/api/photos/albums/" + HiokClient.segment(id), null, null);
    }

    /** Edit. [POST /api/photos/items/edit] */
    public JsonNode edit(Object body) {
        return c.send("POST", "/api/photos/items/edit", body, null);
    }

    /** Empty trash. [POST /api/photos/trash/empty] */
    public JsonNode emptyTrash() {
        return c.send("POST", "/api/photos/trash/empty", null, null);
    }

    /** End share. [DELETE /api/photos/shares/{id}] */
    public JsonNode endShare(String id) {
        return c.send("DELETE", "/api/photos/shares/" + HiokClient.segment(id), null, null);
    }

    /** Finish. [POST /api/photos/uploads/{id}/finish] */
    public JsonNode finish(String id) {
        return c.send("POST", "/api/photos/uploads/" + HiokClient.segment(id) + "/finish", null, null);
    }

    /** Get file. [GET /api/photos/items/{id}/file] */
    public JsonNode getFile(String id, Object save) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("save", save);
        return c.send("GET", "/api/photos/items/" + HiokClient.segment(id) + "/file", null, query_);
    }
    public JsonNode getFile(String id) {
        return getFile(id, null);
    }

    /** Get file head. [HEAD /api/photos/items/{id}/file] */
    public JsonNode getFileHead(String id, Object save) {
        Map<String, Object> query_ = new LinkedHashMap<>();
        query_.put("save", save);
        return c.send("HEAD", "/api/photos/items/" + HiokClient.segment(id) + "/file", null, query_);
    }
    public JsonNode getFileHead(String id) {
        return getFileHead(id, null);
    }

    /** Get picture. [GET /api/photos/items/{id}/{part}] */
    public JsonNode getPicture(String id, String part) {
        return c.send("GET", "/api/photos/items/" + HiokClient.segment(id) + "/" + HiokClient.segment(part), null, null);
    }

    /** Get zip. [GET /api/photos/zip/{ticket}] */
    public JsonNode getZip(String ticket) {
        return c.send("GET", "/api/photos/zip/" + HiokClient.segment(ticket), null, null);
    }

    /** Gone. [POST /api/photos/gone] */
    public JsonNode gone(Object body) {
        return c.send("POST", "/api/photos/gone", body, null);
    }

    /** Known. [POST /api/photos/known] */
    public JsonNode known(Object body) {
        return c.send("POST", "/api/photos/known", body, null);
    }

    /** Me. [GET /api/photos/me] */
    public JsonNode me() {
        return c.send("GET", "/api/photos/me", null, null);
    }

    /** Move contacts. [POST /api/photos/contacts/{where}] */
    public JsonNode moveContacts(String where, Object body) {
        return c.send("POST", "/api/photos/contacts/" + HiokClient.segment(where), body, null);
    }

    /** Older contacts. [GET /api/photos/contacts/{id}/older] */
    public JsonNode olderContacts(String id) {
        return c.send("GET", "/api/photos/contacts/" + HiokClient.segment(id) + "/older", null, null);
    }

    /** Part. [PUT /api/photos/uploads/{id}/parts/{number}] */
    public JsonNode part(String id, String number) {
        return c.send("PUT", "/api/photos/uploads/" + HiokClient.segment(id) + "/parts/" + HiokClient.segment(number), null, null);
    }

    /** Remove device. [DELETE /api/photos/devices/{id}] */
    public JsonNode removeDevice(String id) {
        return c.send("DELETE", "/api/photos/devices/" + HiokClient.segment(id), null, null);
    }

    /** Restore. [POST /api/photos/items/restore] */
    public JsonNode restore(Object body) {
        return c.send("POST", "/api/photos/items/restore", body, null);
    }

    /** Save album. [PUT /api/photos/albums/{id}] */
    public JsonNode saveAlbum(String id, Object body) {
        return c.send("PUT", "/api/photos/albums/" + HiokClient.segment(id), body, null);
    }

    /** Save contacts. [POST /api/photos/contacts] */
    public JsonNode saveContacts(Object body) {
        return c.send("POST", "/api/photos/contacts", body, null);
    }

    /** Save device. [PUT /api/photos/devices/{id}] */
    public JsonNode saveDevice(String id, Object body) {
        return c.send("PUT", "/api/photos/devices/" + HiokClient.segment(id), body, null);
    }

    /** Send picture. [PUT /api/photos/uploads/{id}/{part}] */
    public JsonNode sendPicture(String id, String part) {
        return c.send("PUT", "/api/photos/uploads/" + HiokClient.segment(id) + "/" + HiokClient.segment(part), null, null);
    }

    /** Send picture put. [PUT /api/photos/items/{id}/{part}] */
    public JsonNode sendPicturePut(String id, String part) {
        return c.send("PUT", "/api/photos/items/" + HiokClient.segment(id) + "/" + HiokClient.segment(part), null, null);
    }

    /** Shares. [GET /api/photos/shares] */
    public JsonNode shares() {
        return c.send("GET", "/api/photos/shares", null, null);
    }

    /** Sign in. [POST /api/photos/sign-in] */
    public JsonNode signIn(Object body) {
        return c.send("POST", "/api/photos/sign-in", body, null);
    }

    /** Sign out here. [POST /api/photos/sign-out] */
    public JsonNode signOutHere() {
        return c.send("POST", "/api/photos/sign-out", null, null);
    }

    /** Start. [GET /api/photos/start] */
    public JsonNode start() {
        return c.send("GET", "/api/photos/start", null, null);
    }

    /** Start upload. [POST /api/photos/uploads] */
    public JsonNode startUpload(Object body) {
        return c.send("POST", "/api/photos/uploads", body, null);
    }

    /** Take from album. [POST /api/photos/albums/{id}/remove] */
    public JsonNode takeFromAlbum(String id, Object body) {
        return c.send("POST", "/api/photos/albums/" + HiokClient.segment(id) + "/remove", body, null);
    }

    /** Trash. [POST /api/photos/items/trash] */
    public JsonNode trash(Object body) {
        return c.send("POST", "/api/photos/items/trash", body, null);
    }
}
