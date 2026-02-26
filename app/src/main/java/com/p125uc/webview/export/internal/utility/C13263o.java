package com.p125uc.webview.export.internal.utility;

import com.p125uc.webview.export.internal.utility.C13262n;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.lang.Thread;

/* renamed from: com.uc.webview.export.internal.utility.o */
/* loaded from: classes5.dex */
final class C13263o implements Thread.UncaughtExceptionHandler {

    /* renamed from: a */
    final /* synthetic */ String f39560a;

    /* renamed from: b */
    final /* synthetic */ C13262n.b f39561b;

    public C13263o(C13262n.b bVar, String str) {
        this.f39561b = bVar;
        this.f39560a = str;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        Log.m47241d(C13262n.f39556a, this.f39560a + " uncaughtException " + thread + AVFSCacheConstants.COMMA_SEP + C13264p.m47384a(th2));
    }
}
