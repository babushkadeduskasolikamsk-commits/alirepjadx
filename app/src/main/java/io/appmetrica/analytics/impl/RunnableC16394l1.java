package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.l1 */
/* loaded from: classes6.dex */
public final class RunnableC16394l1 implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f48075a;

    /* renamed from: b */
    public final /* synthetic */ List f48076b;

    /* renamed from: c */
    public final /* synthetic */ C16444n1 f48077c;

    public RunnableC16394l1(C16444n1 c16444n1, String str, List list) {
        this.f48077c = c16444n1;
        this.f48075a = str;
        this.f48076b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C16444n1.m55112a(this.f48077c).reportEvent(this.f48075a, CollectionUtils.getMapFromList(this.f48076b));
    }
}
