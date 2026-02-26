package io.appmetrica.analytics.impl;

import android.app.Activity;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;

/* renamed from: io.appmetrica.analytics.impl.nm */
/* loaded from: classes6.dex */
public final class C16465nm implements FunctionWithThrowable {

    /* renamed from: a */
    public static final C16465nm f48248a = new C16465nm();

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        return ((Activity) obj).getIntent();
    }
}
