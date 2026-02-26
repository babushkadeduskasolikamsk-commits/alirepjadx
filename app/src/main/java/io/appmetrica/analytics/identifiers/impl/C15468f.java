package io.appmetrica.analytics.identifiers.impl;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import kotlin.jvm.functions.Function1;
import org.jetbrains.kotlin.konan.util.DependencyDownloader;

/* renamed from: io.appmetrica.analytics.identifiers.impl.f */
/* loaded from: classes5.dex */
public final class C15468f {

    /* renamed from: a */
    public final ServiceConnectionC15467e f45839a;

    /* renamed from: b */
    public final Function1 f45840b;

    /* renamed from: c */
    public final String f45841c;

    /* renamed from: d */
    public final SafePackageManager f45842d;

    public C15468f(ServiceConnectionC15467e serviceConnectionC15467e, Function1 function1, String str, SafePackageManager safePackageManager) {
        this.f45839a = serviceConnectionC15467e;
        this.f45840b = function1;
        this.f45841c = str;
        this.f45842d = safePackageManager;
    }

    /* renamed from: a */
    public final Object m53606a(Context context) throws C15469g {
        IBinder iBinder;
        ServiceConnectionC15467e serviceConnectionC15467e;
        if (this.f45842d.resolveService(context, this.f45839a.f45836a, 0) == null) {
            throw new C15474l("could not resolve " + this.f45841c + " services");
        }
        try {
            serviceConnectionC15467e = this.f45839a;
        } catch (Throwable unused) {
        }
        if (context.bindService(serviceConnectionC15467e.f45836a, serviceConnectionC15467e, 1)) {
            ServiceConnectionC15467e serviceConnectionC15467e2 = this.f45839a;
            if (serviceConnectionC15467e2.f45837b == null) {
                synchronized (serviceConnectionC15467e2.f45838c) {
                    if (serviceConnectionC15467e2.f45837b == null) {
                        try {
                            serviceConnectionC15467e2.f45838c.wait(DependencyDownloader.DEFAULT_ATTEMPT_INTERVAL_MS);
                        } catch (InterruptedException unused2) {
                        }
                    }
                }
            }
            iBinder = serviceConnectionC15467e2.f45837b;
        } else {
            iBinder = null;
        }
        if (iBinder != null) {
            return this.f45840b.invoke(iBinder);
        }
        throw new C15469g("could not bind to " + this.f45841c + " services");
    }

    /* renamed from: b */
    public final void m53607b(Context context) {
        try {
            this.f45839a.m53605a(context);
        } catch (Throwable unused) {
        }
    }

    public C15468f(Intent intent, Function1 function1, String str) {
        this(new ServiceConnectionC15467e(intent, str), function1, str, new SafePackageManager());
    }
}
