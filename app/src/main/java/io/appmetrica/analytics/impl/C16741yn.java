package io.appmetrica.analytics.impl;

import org.json.JSONObject;

/* renamed from: io.appmetrica.analytics.impl.yn */
/* loaded from: classes6.dex */
public final class C16741yn {

    /* renamed from: a */
    public final C16766zn f48915a;

    public C16741yn(C16582se c16582se, C16006V9 c16006v9, String str) {
        this.f48915a = new C16766zn(c16582se, c16006v9, C16716xn.f48879a);
    }

    /* renamed from: a */
    public final synchronized void m55598a(JSONObject jSONObject) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("numbers_of_type", jSONObject));
    }

    /* renamed from: b */
    public final synchronized void m55601b(long j11) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("global_number", j11));
    }

    /* renamed from: c */
    public final synchronized boolean m55604c() {
        return this.f48915a.m55623a().optBoolean("first_event_done", false);
    }

    /* renamed from: d */
    public final synchronized boolean m55605d() {
        return this.f48915a.m55623a().optBoolean("init_event_done", false);
    }

    /* renamed from: a */
    public final synchronized int m55595a() {
        return this.f48915a.m55623a().optInt("attribution_id", 1);
    }

    /* renamed from: b */
    public final synchronized int m55599b() {
        return this.f48915a.m55623a().optInt("open_id", 1);
    }

    /* renamed from: c */
    public final synchronized void m55603c(long j11) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("session_id", j11));
    }

    /* renamed from: a */
    public final synchronized void m55596a(int i11) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("attribution_id", i11));
    }

    /* renamed from: b */
    public final synchronized void m55600b(int i11) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("last_migration_api_level", i11));
    }

    /* renamed from: c */
    public final synchronized void m55602c(int i11) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("open_id", i11));
    }

    /* renamed from: a */
    public final synchronized void m55597a(long j11) {
        C16766zn c16766zn = this.f48915a;
        c16766zn.m55624a(c16766zn.m55623a().put("external_attribution_window_start", j11));
    }
}
