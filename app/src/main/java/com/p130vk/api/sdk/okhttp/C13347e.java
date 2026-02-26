package com.p130vk.api.sdk.okhttp;

import com.p130vk.api.sdk.C13333o;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.vk.api.sdk.okhttp.e */
/* loaded from: classes5.dex */
public class C13347e {

    /* renamed from: a */
    public final String f39747a;

    /* renamed from: b */
    public final String f39748b;

    /* renamed from: c */
    public final String f39749c;

    /* renamed from: d */
    public final Map f39750d;

    /* renamed from: e */
    public final Object f39751e;

    /* renamed from: f */
    public final boolean f39752f;

    /* renamed from: g */
    public final int f39753g;

    /* renamed from: com.vk.api.sdk.okhttp.e$a */
    public static class a {

        /* renamed from: a */
        public String f39754a;

        /* renamed from: e */
        public Object f39758e;

        /* renamed from: f */
        public boolean f39759f;

        /* renamed from: b */
        public String f39755b = "";

        /* renamed from: c */
        public String f39756c = "";

        /* renamed from: d */
        public Map f39757d = new HashMap();

        /* renamed from: g */
        public int f39760g = 4;

        /* renamed from: a */
        public final a m47662a(boolean z11) {
            this.f39759f = z11;
            return this;
        }

        /* renamed from: b */
        public a m47663b(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            m47669h().put(key, value);
            return this;
        }

        /* renamed from: c */
        public a m47664c(Map args) {
            Intrinsics.checkNotNullParameter(args, "args");
            m47669h().putAll(args);
            return this;
        }

        /* renamed from: d */
        public final String m47665d(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return (String) this.f39757d.get(key);
        }

        /* renamed from: e */
        public C13347e m47666e() {
            return new C13347e(this);
        }

        /* renamed from: f */
        public a m47667f(C13333o call) {
            Intrinsics.checkNotNullParameter(call, "call");
            m47676o(call.m47578c());
            m47679r(call.m47582g());
            m47664c(call.m47577b());
            m47662a(call.m47576a());
            m47677p(call.m47580e());
            m47678q(call.m47579d());
            return this;
        }

        /* renamed from: g */
        public final boolean m47668g() {
            return this.f39759f;
        }

        /* renamed from: h */
        public final Map m47669h() {
            return this.f39757d;
        }

        /* renamed from: i */
        public final Object m47670i() {
            return this.f39758e;
        }

        /* renamed from: j */
        public final String m47671j() {
            return this.f39755b;
        }

        /* renamed from: k */
        public final String m47672k() {
            return this.f39754a;
        }

        /* renamed from: l */
        public final int m47673l() {
            return this.f39760g;
        }

        /* renamed from: m */
        public final AbstractC13348f m47674m() {
            return null;
        }

        /* renamed from: n */
        public final String m47675n() {
            return this.f39756c;
        }

        /* renamed from: o */
        public a m47676o(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f39755b = method;
            return this;
        }

        /* renamed from: p */
        public final a m47677p(int i11) {
            this.f39760g = i11;
            return this;
        }

        /* renamed from: q */
        public a m47678q(String str) {
            this.f39754a = str;
            return this;
        }

        /* renamed from: r */
        public a m47679r(String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            this.f39756c = version;
            return this;
        }
    }

    public C13347e(a b11) {
        Intrinsics.checkNotNullParameter(b11, "b");
        if (StringsKt.isBlank(b11.m47671j())) {
            throw new IllegalArgumentException("method is null or empty");
        }
        if (StringsKt.isBlank(b11.m47675n())) {
            throw new IllegalArgumentException("version is null or empty");
        }
        this.f39747a = b11.m47672k();
        this.f39748b = b11.m47671j();
        this.f39749c = b11.m47675n();
        this.f39750d = b11.m47669h();
        b11.m47674m();
        this.f39751e = b11.m47670i();
        this.f39752f = b11.m47668g();
        this.f39753g = b11.m47673l();
    }

    /* renamed from: a */
    public final Map m47655a() {
        return this.f39750d;
    }

    /* renamed from: b */
    public final Object m47656b() {
        return this.f39751e;
    }

    /* renamed from: c */
    public final String m47657c() {
        return this.f39748b;
    }

    /* renamed from: d */
    public final String m47658d() {
        return this.f39747a;
    }

    /* renamed from: e */
    public final AbstractC13348f m47659e() {
        return null;
    }

    /* renamed from: f */
    public final String m47660f() {
        return this.f39749c;
    }

    /* renamed from: g */
    public final boolean m47661g() {
        return Intrinsics.areEqual(this.f39750d.get("extended"), MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES) || Intrinsics.areEqual(this.f39750d.get("extended"), "1");
    }
}
