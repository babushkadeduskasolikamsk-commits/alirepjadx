package io.appmetrica.analytics.impl;

import android.app.ActivityManager;
import io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable;

/* renamed from: io.appmetrica.analytics.impl.J2 */
/* loaded from: classes6.dex */
public final class C15712J2 implements FunctionWithThrowable {

    /* renamed from: a */
    public static final C15712J2 f46305a = new C15712J2();

    @Override // io.appmetrica.analytics.coreapi.internal.backport.FunctionWithThrowable
    public final Object apply(Object obj) {
        return Boolean.valueOf(((ActivityManager) obj).isBackgroundRestricted());
    }
}
