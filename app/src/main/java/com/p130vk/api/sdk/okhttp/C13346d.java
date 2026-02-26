package com.p130vk.api.sdk.okhttp;

import android.content.Context;
import com.p130vk.api.sdk.AbstractC13350p;
import com.p130vk.api.sdk.VKApiConfig;
import com.p130vk.api.sdk.internal.C13327c;
import com.p130vk.api.sdk.utils.log.Logger;
import f60.C14449c;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.okhttp.d */
/* loaded from: classes3.dex */
public final class C13346d {

    /* renamed from: a */
    public final VKApiConfig f39746a;

    public C13346d(VKApiConfig apiConfig) {
        Intrinsics.checkNotNullParameter(apiConfig, "apiConfig");
        this.f39746a = apiConfig;
        C13327c c13327c = C13327c.f39680a;
        c13327c.m47553b(m47646c());
        c13327c.m47552a(m47644a());
    }

    /* renamed from: a */
    public final String m47644a() {
        return (String) this.f39746a.m47468a().getValue();
    }

    /* renamed from: b */
    public final int m47645b() {
        return this.f39746a.m47471d();
    }

    /* renamed from: c */
    public final Context m47646c() {
        return this.f39746a.m47472e();
    }

    /* renamed from: d */
    public final String m47647d() {
        return (String) this.f39746a.m47473f().invoke();
    }

    /* renamed from: e */
    public final Function0 m47648e() {
        return this.f39746a.m47469b();
    }

    /* renamed from: f */
    public final boolean m47649f() {
        return this.f39746a.m47479l();
    }

    /* renamed from: g */
    public final Logger m47650g() {
        return this.f39746a.m47480m();
    }

    /* renamed from: h */
    public final InterfaceC13345c m47651h() {
        return this.f39746a.m47481n();
    }

    /* renamed from: i */
    public final AbstractC13350p m47652i() {
        return this.f39746a.m47482o();
    }

    /* renamed from: j */
    public final C14449c m47653j() {
        return this.f39746a.m47484q();
    }

    /* renamed from: k */
    public final String m47654k() {
        return (String) this.f39746a.m47486s().getValue();
    }

    public String toString() {
        return "OkHttpExecutorConfig(host='" + ((String) m47648e().invoke()) + "', accessToken='" + m47644a() + "', secret='" + ((Object) m47654k()) + "', logFilterCredentials=" + m47649f() + ')';
    }
}
