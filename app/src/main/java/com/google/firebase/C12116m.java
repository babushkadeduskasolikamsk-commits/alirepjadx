package com.google.firebase;

import android.content.Context;
import android.text.TextUtils;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import d00.C13916o;
import n00.AbstractC19283q;

/* renamed from: com.google.firebase.m */
/* loaded from: classes.dex */
public final class C12116m {

    /* renamed from: a */
    public final String f36532a;

    /* renamed from: b */
    public final String f36533b;

    /* renamed from: c */
    public final String f36534c;

    /* renamed from: d */
    public final String f36535d;

    /* renamed from: e */
    public final String f36536e;

    /* renamed from: f */
    public final String f36537f;

    /* renamed from: g */
    public final String f36538g;

    /* renamed from: com.google.firebase.m$b */
    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a */
        public String f36539a;

        /* renamed from: b */
        public String f36540b;

        /* renamed from: c */
        public String f36541c;

        /* renamed from: d */
        public String f36542d;

        /* renamed from: e */
        public String f36543e;

        /* renamed from: f */
        public String f36544f;

        /* renamed from: g */
        public String f36545g;

        /* renamed from: a */
        public C12116m m43631a() {
            return new C12116m(this.f36540b, this.f36539a, this.f36541c, this.f36542d, this.f36543e, this.f36544f, this.f36545g);
        }

        /* renamed from: b */
        public b m43632b(String str) {
            this.f36539a = AbstractC13910m.m49330g(str, "ApiKey must be set.");
            return this;
        }

        /* renamed from: c */
        public b m43633c(String str) {
            this.f36540b = AbstractC13910m.m49330g(str, "ApplicationId must be set.");
            return this;
        }

        /* renamed from: d */
        public b m43634d(String str) {
            this.f36543e = str;
            return this;
        }

        /* renamed from: e */
        public b m43635e(String str) {
            this.f36545g = str;
            return this;
        }
    }

    /* renamed from: a */
    public static C12116m m43626a(Context context) {
        C13916o c13916o = new C13916o(context);
        String strM49349a = c13916o.m49349a("google_app_id");
        if (TextUtils.isEmpty(strM49349a)) {
            return null;
        }
        return new C12116m(strM49349a, c13916o.m49349a("google_api_key"), c13916o.m49349a("firebase_database_url"), c13916o.m49349a("ga_trackingId"), c13916o.m49349a("gcm_defaultSenderId"), c13916o.m49349a("google_storage_bucket"), c13916o.m49349a("project_id"));
    }

    /* renamed from: b */
    public String m43627b() {
        return this.f36532a;
    }

    /* renamed from: c */
    public String m43628c() {
        return this.f36533b;
    }

    /* renamed from: d */
    public String m43629d() {
        return this.f36536e;
    }

    /* renamed from: e */
    public String m43630e() {
        return this.f36538g;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C12116m)) {
            return false;
        }
        C12116m c12116m = (C12116m) obj;
        return AbstractC13904k.m49313a(this.f36533b, c12116m.f36533b) && AbstractC13904k.m49313a(this.f36532a, c12116m.f36532a) && AbstractC13904k.m49313a(this.f36534c, c12116m.f36534c) && AbstractC13904k.m49313a(this.f36535d, c12116m.f36535d) && AbstractC13904k.m49313a(this.f36536e, c12116m.f36536e) && AbstractC13904k.m49313a(this.f36537f, c12116m.f36537f) && AbstractC13904k.m49313a(this.f36538g, c12116m.f36538g);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f36533b, this.f36532a, this.f36534c, this.f36535d, this.f36536e, this.f36537f, this.f36538g);
    }

    public String toString() {
        return AbstractC13904k.m49315c(this).m49316a("applicationId", this.f36533b).m49316a("apiKey", this.f36532a).m49316a("databaseUrl", this.f36534c).m49316a("gcmSenderId", this.f36536e).m49316a("storageBucket", this.f36537f).m49316a("projectId", this.f36538g).toString();
    }

    public C12116m(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        AbstractC13910m.m49340q(!AbstractC19283q.m61944a(str), "ApplicationId must be set.");
        this.f36533b = str;
        this.f36532a = str2;
        this.f36534c = str3;
        this.f36535d = str4;
        this.f36536e = str5;
        this.f36537f = str6;
        this.f36538g = str7;
    }
}
