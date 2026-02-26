package com.p130vk.api.sdk;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: com.vk.api.sdk.o */
/* loaded from: classes5.dex */
public class C13333o {

    /* renamed from: k */
    public static final b f39693k = new b(null);

    /* renamed from: a */
    public final String f39694a;

    /* renamed from: b */
    public final String f39695b;

    /* renamed from: c */
    public final String f39696c;

    /* renamed from: d */
    public final Map f39697d;

    /* renamed from: e */
    public final int f39698e;

    /* renamed from: f */
    public final boolean f39699f;

    /* renamed from: g */
    public final boolean f39700g;

    /* renamed from: h */
    public final boolean f39701h;

    /* renamed from: i */
    public final boolean f39702i;

    /* renamed from: j */
    public final int[] f39703j;

    /* renamed from: com.vk.api.sdk.o$a */
    public static class a {

        /* renamed from: a */
        public String f39704a;

        /* renamed from: b */
        public String f39705b = "";

        /* renamed from: c */
        public String f39706c = "";

        /* renamed from: d */
        public Map f39707d = new LinkedHashMap();

        /* renamed from: e */
        public int f39708e = 4;

        /* renamed from: f */
        public boolean f39709f;

        /* renamed from: g */
        public boolean f39710g;

        /* renamed from: h */
        public int[] f39711h;

        /* renamed from: i */
        public boolean f39712i;

        /* renamed from: j */
        public boolean f39713j;

        /* renamed from: a */
        public a m47583a(boolean z11) {
            this.f39712i = z11;
            return this;
        }

        /* renamed from: b */
        public a m47584b(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            m47588f().put(key, value);
            return this;
        }

        /* renamed from: c */
        public a m47585c(Map args) {
            Intrinsics.checkNotNullParameter(args, "args");
            m47588f().putAll(args);
            return this;
        }

        /* renamed from: d */
        public C13333o m47586d() {
            return new C13333o(this);
        }

        /* renamed from: e */
        public final boolean m47587e() {
            return this.f39712i;
        }

        /* renamed from: f */
        public final Map m47588f() {
            return this.f39707d;
        }

        /* renamed from: g */
        public final int[] m47589g() {
            return this.f39711h;
        }

        /* renamed from: h */
        public final String m47590h() {
            return this.f39705b;
        }

        /* renamed from: i */
        public final String m47591i() {
            return this.f39704a;
        }

        /* renamed from: j */
        public final int m47592j() {
            return this.f39708e;
        }

        /* renamed from: k */
        public final boolean m47593k() {
            return this.f39709f;
        }

        /* renamed from: l */
        public final String m47594l() {
            return this.f39706c;
        }

        /* renamed from: m */
        public final boolean m47595m() {
            return this.f39713j;
        }

        /* renamed from: n */
        public final boolean m47596n() {
            return this.f39710g;
        }

        /* renamed from: o */
        public a m47597o(String method) {
            Intrinsics.checkNotNullParameter(method, "method");
            this.f39705b = method;
            return this;
        }

        /* renamed from: p */
        public a m47598p(int i11) {
            this.f39708e = i11;
            return this;
        }

        /* renamed from: q */
        public a m47599q(boolean z11) {
            this.f39713j = z11;
            return this;
        }

        /* renamed from: r */
        public a m47600r(String version) {
            Intrinsics.checkNotNullParameter(version, "version");
            this.f39706c = version;
            return this;
        }
    }

    /* renamed from: com.vk.api.sdk.o$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public b() {
        }
    }

    public C13333o(a b11) {
        Intrinsics.checkNotNullParameter(b11, "b");
        if (StringsKt.isBlank(b11.m47590h())) {
            throw new IllegalArgumentException("method is null or empty");
        }
        if (StringsKt.isBlank(b11.m47594l())) {
            throw new IllegalArgumentException("version is null or empty");
        }
        this.f39694a = b11.m47591i();
        this.f39695b = b11.m47590h();
        this.f39696c = b11.m47594l();
        this.f39697d = b11.m47588f();
        this.f39698e = b11.m47592j();
        this.f39699f = b11.m47593k();
        this.f39700g = b11.m47596n();
        this.f39703j = b11.m47589g();
        this.f39701h = b11.m47587e();
        this.f39702i = b11.m47595m();
    }

    /* renamed from: a */
    public final boolean m47576a() {
        return this.f39701h;
    }

    /* renamed from: b */
    public final Map m47577b() {
        return this.f39697d;
    }

    /* renamed from: c */
    public final String m47578c() {
        return this.f39695b;
    }

    /* renamed from: d */
    public final String m47579d() {
        return this.f39694a;
    }

    /* renamed from: e */
    public final int m47580e() {
        return this.f39698e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(getClass(), obj == null ? null : obj.getClass())) {
            return false;
        }
        if (obj == null) {
            throw new NullPointerException("null cannot be cast to non-null type com.vk.api.sdk.VKMethodCall");
        }
        C13333o c13333o = (C13333o) obj;
        return Intrinsics.areEqual(this.f39695b, c13333o.f39695b) && Intrinsics.areEqual(this.f39697d, c13333o.f39697d);
    }

    /* renamed from: f */
    public final boolean m47581f() {
        return this.f39699f;
    }

    /* renamed from: g */
    public final String m47582g() {
        return this.f39696c;
    }

    public int hashCode() {
        return (this.f39695b.hashCode() * 31) + this.f39697d.hashCode();
    }

    public String toString() {
        return "VKMethodCall(method='" + this.f39695b + "', args=" + this.f39697d + ')';
    }
}
