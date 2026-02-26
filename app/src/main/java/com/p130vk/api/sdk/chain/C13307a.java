package com.p130vk.api.sdk.chain;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.a */
/* loaded from: classes5.dex */
public final class C13307a {

    /* renamed from: a */
    public String f39647a = "";

    /* renamed from: b */
    public String f39648b = "";

    /* renamed from: c */
    public boolean f39649c;

    /* renamed from: a */
    public final String m47523a() {
        return this.f39648b;
    }

    /* renamed from: b */
    public final String m47524b() {
        return this.f39647a;
    }

    /* renamed from: c */
    public final boolean m47525c() {
        return this.f39649c;
    }

    /* renamed from: d */
    public final boolean m47526d() {
        return this.f39647a.length() > 0 && this.f39648b.length() > 0;
    }

    /* renamed from: e */
    public final void m47527e(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f39648b = str;
    }

    /* renamed from: f */
    public final void m47528f(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f39647a = str;
    }

    /* renamed from: g */
    public final void m47529g(boolean z11) {
        this.f39649c = z11;
    }
}
