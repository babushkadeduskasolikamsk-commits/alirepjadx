package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import com.google.firebase.remoteconfig.C12259m;
import com.google.firebase.remoteconfig.InterfaceC12258l;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.firebase.remoteconfig.internal.d */
/* loaded from: classes5.dex */
public class C12251d {

    /* renamed from: f */
    public static final Date f36821f = new Date(-1);

    /* renamed from: g */
    public static final Date f36822g = new Date(-1);

    /* renamed from: a */
    public final SharedPreferences f36823a;

    /* renamed from: b */
    public final Object f36824b = new Object();

    /* renamed from: c */
    public final Object f36825c = new Object();

    /* renamed from: d */
    public final Object f36826d = new Object();

    /* renamed from: e */
    public final Object f36827e = new Object();

    /* renamed from: com.google.firebase.remoteconfig.internal.d$a */
    public static class a {

        /* renamed from: a */
        public int f36828a;

        /* renamed from: b */
        public Date f36829b;

        public a(int i11, Date date) {
            this.f36828a = i11;
            this.f36829b = date;
        }

        /* renamed from: a */
        public Date m44265a() {
            return this.f36829b;
        }

        /* renamed from: b */
        public int m44266b() {
            return this.f36828a;
        }
    }

    /* renamed from: com.google.firebase.remoteconfig.internal.d$b */
    public static class b {

        /* renamed from: a */
        public int f36830a;

        /* renamed from: b */
        public Date f36831b;

        public b(int i11, Date date) {
            this.f36830a = i11;
            this.f36831b = date;
        }

        /* renamed from: a */
        public Date m44267a() {
            return this.f36831b;
        }

        /* renamed from: b */
        public int m44268b() {
            return this.f36830a;
        }
    }

    public C12251d(SharedPreferences sharedPreferences) {
        this.f36823a = sharedPreferences;
    }

    /* renamed from: a */
    public void m44246a() {
        synchronized (this.f36824b) {
            this.f36823a.edit().clear().commit();
        }
    }

    /* renamed from: b */
    public a m44247b() {
        a aVar;
        synchronized (this.f36825c) {
            aVar = new a(this.f36823a.getInt("num_failed_fetches", 0), new Date(this.f36823a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    /* renamed from: c */
    public Map m44248c() {
        try {
            JSONObject jSONObject = new JSONObject(this.f36823a.getString("customSignals", "{}"));
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.optString(next));
            }
            return map;
        } catch (JSONException unused) {
            return new HashMap();
        }
    }

    /* renamed from: d */
    public long m44249d() {
        return this.f36823a.getLong("fetch_timeout_in_seconds", 60L);
    }

    /* renamed from: e */
    public InterfaceC12258l m44250e() {
        C12252e c12252eM44271a;
        synchronized (this.f36824b) {
            long j11 = this.f36823a.getLong("last_fetch_time_in_millis", -1L);
            int i11 = this.f36823a.getInt("last_fetch_status", 0);
            c12252eM44271a = C12252e.m44269b().m44273c(i11).m44274d(j11).m44272b(new C12259m.b().m44306d(this.f36823a.getLong("fetch_timeout_in_seconds", 60L)).m44307e(this.f36823a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f36750j)).m44305c()).m44271a();
        }
        return c12252eM44271a;
    }

    /* renamed from: f */
    public String m44251f() {
        return this.f36823a.getString("last_fetch_etag", null);
    }

    /* renamed from: g */
    public Date m44252g() {
        return new Date(this.f36823a.getLong("last_fetch_time_in_millis", -1L));
    }

    /* renamed from: h */
    public long m44253h() {
        return this.f36823a.getLong("last_template_version", 0L);
    }

    /* renamed from: i */
    public long m44254i() {
        return this.f36823a.getLong("minimum_fetch_interval_in_seconds", ConfigFetchHandler.f36750j);
    }

    /* renamed from: j */
    public b m44255j() {
        b bVar;
        synchronized (this.f36826d) {
            bVar = new b(this.f36823a.getInt("num_failed_realtime_streams", 0), new Date(this.f36823a.getLong("realtime_backoff_end_time_in_millis", -1L)));
        }
        return bVar;
    }

    /* renamed from: k */
    public void m44256k() {
        m44258m(0, f36822g);
    }

    /* renamed from: l */
    public void m44257l() {
        m44261p(0, f36822g);
    }

    /* renamed from: m */
    public void m44258m(int i11, Date date) {
        synchronized (this.f36825c) {
            this.f36823a.edit().putInt("num_failed_fetches", i11).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* renamed from: n */
    public void m44259n(String str) {
        synchronized (this.f36824b) {
            this.f36823a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    /* renamed from: o */
    public void m44260o(long j11) {
        synchronized (this.f36824b) {
            this.f36823a.edit().putLong("last_template_version", j11).apply();
        }
    }

    /* renamed from: p */
    public void m44261p(int i11, Date date) {
        synchronized (this.f36826d) {
            this.f36823a.edit().putInt("num_failed_realtime_streams", i11).putLong("realtime_backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    /* renamed from: q */
    public void m44262q() {
        synchronized (this.f36824b) {
            this.f36823a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    /* renamed from: r */
    public void m44263r(Date date) {
        synchronized (this.f36824b) {
            this.f36823a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    /* renamed from: s */
    public void m44264s() {
        synchronized (this.f36824b) {
            this.f36823a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}
