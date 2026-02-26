package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import com.p125uc.webview.export.cyclone.UCLoader;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13182bh;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bm */
/* loaded from: classes5.dex */
final class CallableC13187bm implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ C13182bh.a f39281a;

    public CallableC13187bm(C13182bh.a aVar) {
        this.f39281a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C13194bt c13194bt = this.f39281a.f39295e;
        Pair<String, String> pair = c13194bt.sdkShellModule;
        this.f39281a.f39295e.mSdkShellClassLoader = new UCLoader((String) pair.first, (String) pair.second, c13194bt.soDirPath, C13182bh.class.getClassLoader());
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
