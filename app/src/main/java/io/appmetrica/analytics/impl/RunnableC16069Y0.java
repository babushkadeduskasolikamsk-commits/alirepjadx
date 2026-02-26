package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.Y0 */
/* loaded from: classes6.dex */
public final class RunnableC16069Y0 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f47117a;

    /* renamed from: b */
    public final /* synthetic */ String f47118b;

    /* renamed from: c */
    public final /* synthetic */ C16444n1 f47119c;

    public RunnableC16069Y0(C16444n1 c16444n1, String str, String str2) {
        this.f47119c = c16444n1;
        this.f47117a = str;
        this.f47118b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f47119c).mo53675b(this.f47117a, this.f47118b);
    }
}
