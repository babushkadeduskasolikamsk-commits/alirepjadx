package kd0;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: kd0.i */
/* loaded from: classes6.dex */
public final class C17750i implements InterfaceC17746e {

    /* renamed from: a */
    public final String f52635a;

    /* renamed from: b */
    public final C17749h f52636b;

    public C17750i(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.f52635a = pageName;
        this.f52636b = AbstractC17751j.m57778a(this);
    }

    @Override // kd0.InterfaceC17746e
    /* renamed from: c */
    public C17749h mo20556c() {
        return this.f52636b;
    }

    @Override // kd0.InterfaceC17746e
    public String getPageName() {
        return this.f52635a;
    }
}
