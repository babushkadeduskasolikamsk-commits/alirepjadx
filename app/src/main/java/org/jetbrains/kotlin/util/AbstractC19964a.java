package org.jetbrains.kotlin.util;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: org.jetbrains.kotlin.util.a */
/* loaded from: classes6.dex */
public abstract /* synthetic */ class AbstractC19964a {
    /* renamed from: a */
    public static void m64209a(Logger logger, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        logger.warning(message);
    }
}
