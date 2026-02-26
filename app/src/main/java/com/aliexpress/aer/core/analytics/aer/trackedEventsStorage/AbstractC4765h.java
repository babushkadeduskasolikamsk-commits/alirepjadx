package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import kotlin.jvm.internal.Intrinsics;
import pe.C20167d;
import pe.C20168e;

/* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.h */
/* loaded from: classes.dex */
public abstract class AbstractC4765h {
    /* renamed from: a */
    public static final C4758a m19922a(C20168e c20168e) {
        Intrinsics.checkNotNullParameter(c20168e, "<this>");
        C4758a c4758a = new C4758a(c20168e.getActionType(), C20167d.m75819getNameimpl(c20168e.m75833getPagerSyTqfU()));
        c4758a.m19910d(c20168e.getTimestamp());
        return c4758a;
    }
}
