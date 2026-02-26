package org.jetbrains.kotlin.buildtools.api;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.kotlin.buildtools.api.b */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19889b {
    /* renamed from: a */
    public static void m64122a(KotlinLogger kotlinLogger, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        kotlinLogger.warn(msg, null);
    }

    /* renamed from: b */
    public static /* synthetic */ void m64123b(KotlinLogger kotlinLogger, String str, Throwable th2, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        kotlinLogger.error(str, th2);
    }
}
