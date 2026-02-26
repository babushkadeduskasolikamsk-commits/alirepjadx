package th0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: th0.g */
/* loaded from: classes6.dex */
public final class C21868g {

    /* renamed from: a */
    public final String f64952a;

    /* renamed from: b */
    public final String f64953b;

    /* renamed from: c */
    public final InterfaceC21869h f64954c;

    public C21868g(String method, String url, InterfaceC21869h interfaceC21869h) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f64952a = method;
        this.f64953b = url;
        this.f64954c = interfaceC21869h;
    }

    /* renamed from: a */
    public final InterfaceC21869h m69891a() {
        return this.f64954c;
    }

    /* renamed from: b */
    public final String m69892b() {
        return this.f64952a;
    }

    /* renamed from: c */
    public final String m69893c() {
        return this.f64953b;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21868g(String url, InterfaceC21869h interfaceC21869h) {
        this(interfaceC21869h == null ? "GET" : "POST", url, interfaceC21869h);
        Intrinsics.checkNotNullParameter(url, "url");
    }
}
