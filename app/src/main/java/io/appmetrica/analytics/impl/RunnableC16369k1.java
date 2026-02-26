package io.appmetrica.analytics.impl;

/* renamed from: io.appmetrica.analytics.impl.k1 */
/* loaded from: classes6.dex */
public final class RunnableC16369k1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f48028a;

    /* renamed from: b */
    public final /* synthetic */ String f48029b;

    /* renamed from: c */
    public final /* synthetic */ C16444n1 f48030c;

    public RunnableC16369k1(C16444n1 c16444n1, String str, String str2) {
        this.f48030c = c16444n1;
        this.f48028a = str;
        this.f48029b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f48030c).reportEvent(this.f48028a, this.f48029b);
    }
}
