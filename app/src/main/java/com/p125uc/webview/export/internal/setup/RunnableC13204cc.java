package com.p125uc.webview.export.internal.setup;

import android.util.Pair;
import android.webkit.ValueCallback;
import com.p125uc.webview.export.internal.utility.C13258j;
import com.p125uc.webview.export.internal.utility.C13264p;
import com.p125uc.webview.export.internal.utility.Log;

/* renamed from: com.uc.webview.export.internal.setup.cc */
/* loaded from: classes5.dex */
final class RunnableC13204cc implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C13191bq f39312a;

    /* renamed from: b */
    final /* synthetic */ ValueCallback f39313b;

    /* renamed from: c */
    final /* synthetic */ Pair f39314c;

    /* renamed from: d */
    final /* synthetic */ C13199by f39315d;

    public RunnableC13204cc(C13199by c13199by, C13191bq c13191bq, ValueCallback valueCallback, Pair pair) {
        this.f39315d = c13199by;
        this.f39312a = c13191bq;
        this.f39313b = valueCallback;
        this.f39314c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (this.f39312a.m47075a()) {
                String strM47327d = C13258j.m47327d(this.f39315d.getContext().getApplicationContext());
                Log.m47241d(C13199by.f39298d, ".shareCoreWaitTimeout localDir:" + strM47327d + " isWaitting:" + this.f39312a.m47075a());
                if (!C13264p.m47395a(strM47327d) && this.f39312a.m47075a()) {
                    this.f39315d.f39300b = strM47327d;
                    this.f39313b.onReceiveValue(this.f39315d);
                    this.f39312a.m47074a(8, null);
                    return;
                }
                if (this.f39312a.m47075a()) {
                    String strM47328e = C13258j.m47328e(this.f39315d.getContext().getApplicationContext());
                    Log.m47241d(C13199by.f39298d, ".shareCoreWaitTimeout decFile:" + strM47328e + " isWaitting:" + this.f39312a.m47075a());
                    if (C13264p.m47395a(strM47328e) || !this.f39312a.m47075a()) {
                        if (((Integer) this.f39314c.first).intValue() != 1) {
                            this.f39312a.m47074a(((Integer) this.f39314c.first).intValue(), this.f39314c.second);
                        }
                    } else {
                        this.f39315d.f39301c = strM47328e;
                        this.f39313b.onReceiveValue(this.f39315d);
                        this.f39312a.m47074a(8, null);
                    }
                }
            }
        } catch (Throwable th2) {
            Log.m47242d(C13199by.f39298d, ".shareCoreWaitTimeout Thread ", th2);
            if (((Integer) this.f39314c.first).intValue() != 1) {
                this.f39312a.m47074a(((Integer) this.f39314c.first).intValue(), this.f39314c.second);
            }
        }
    }
}
