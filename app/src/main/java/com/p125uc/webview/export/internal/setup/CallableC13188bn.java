package com.p125uc.webview.export.internal.setup;

import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13182bh;
import java.util.concurrent.Callable;

/* renamed from: com.uc.webview.export.internal.setup.bn */
/* loaded from: classes5.dex */
final class CallableC13188bn implements Callable<Object> {

    /* renamed from: a */
    final /* synthetic */ C13182bh.a f39282a;

    public CallableC13188bn(C13182bh.a aVar) {
        this.f39282a = aVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Exception {
        C13233b.m47169a(29);
        C13182bh.a aVar = this.f39282a;
        C13208g.m47098a(aVar.f39295e.mSdkShellClassLoader, (String) aVar.f39296f.getOption("core_ver_excludes"), (String) this.f39282a.f39296f.getOption("sdk_ver_excludes"));
        C13233b.m47169a(213);
        C13182bh.a aVar2 = this.f39282a;
        C13194bt c13194bt = aVar2.f39295e;
        C13208g.m47096a(c13194bt, C13153af.f39139a, c13194bt.mSdkShellClassLoader, aVar2.f39296f.mOptions);
        return Integer.valueOf(C13152ae.e.f39135c);
    }
}
