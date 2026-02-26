package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Eh */
/* loaded from: classes6.dex */
public final class RunnableC15602Eh implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f46063a;

    /* renamed from: b */
    public final /* synthetic */ List f46064b;

    /* renamed from: c */
    public final /* synthetic */ C15627Fh f46065c;

    public RunnableC15602Eh(C15627Fh c15627Fh, String str, List list) {
        this.f46065c = c15627Fh;
        this.f46063a = str;
        this.f46064b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C15627Fh c15627Fh = this.f46065c;
        C15627Fh.m53804a(c15627Fh.f46110a, c15627Fh.f46113d, c15627Fh.f46114e).reportEvent(this.f46063a, CollectionUtils.getMapFromList(this.f46064b));
    }
}
