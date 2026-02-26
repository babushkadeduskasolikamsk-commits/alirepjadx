package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.PermissionChecker;
import com.google.common.base.AbstractC11267o;

/* renamed from: com.google.android.gms.internal.measurement.p8 */
/* loaded from: classes5.dex */
public final class C9473p8 implements InterfaceC9422m8 {

    /* renamed from: d */
    public static C9473p8 f29245d;

    /* renamed from: a */
    public final Context f29246a;

    /* renamed from: b */
    public final ContentObserver f29247b;

    /* renamed from: c */
    public boolean f29248c;

    public C9473p8() {
        this.f29248c = false;
        this.f29246a = null;
        this.f29247b = null;
    }

    /* renamed from: b */
    public static C9473p8 m35394b(Context context) {
        C9473p8 c9473p8;
        synchronized (C9473p8.class) {
            try {
                if (f29245d == null) {
                    f29245d = PermissionChecker.m6944b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C9473p8(context) : new C9473p8();
                }
                C9473p8 c9473p82 = f29245d;
                if (c9473p82 != null && c9473p82.f29247b != null && !c9473p82.f29248c) {
                    try {
                        context.getContentResolver().registerContentObserver(AbstractC9637z7.f29483a, true, f29245d.f29247b);
                        ((C9473p8) AbstractC11267o.m40615p(f29245d)).f29248c = true;
                    } catch (SecurityException e11) {
                        Log.e("GservicesLoader", "Unable to register Gservices content observer", e11);
                    }
                }
                c9473p8 = (C9473p8) AbstractC11267o.m40615p(f29245d);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c9473p8;
    }

    /* renamed from: d */
    public static synchronized void m35395d() {
        Context context;
        try {
            C9473p8 c9473p8 = f29245d;
            if (c9473p8 != null && (context = c9473p8.f29246a) != null && c9473p8.f29247b != null && c9473p8.f29248c) {
                context.getContentResolver().unregisterContentObserver(f29245d.f29247b);
            }
            f29245d = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9422m8
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String mo34957a(final String str) {
        Context context = this.f29246a;
        if (context != null && !AbstractC9287e8.m34888b(context)) {
            try {
                return (String) AbstractC9405l8.m35145a(new InterfaceC9388k8() { // from class: com.google.android.gms.internal.measurement.o8
                    @Override // com.google.android.gms.internal.measurement.InterfaceC9388k8
                    public final /* synthetic */ Object zza() {
                        return this.f29218a.m35397e(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e11) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(str), e11);
            }
        }
        return null;
    }

    /* renamed from: e */
    public final /* synthetic */ String m35397e(String str) {
        return AbstractC9621y7.m36186a(((Context) AbstractC11267o.m40615p(this.f29246a)).getContentResolver(), str, null);
    }

    public C9473p8(Context context) {
        this.f29248c = false;
        this.f29246a = context;
        this.f29247b = new C9439n8(this, null);
    }
}
