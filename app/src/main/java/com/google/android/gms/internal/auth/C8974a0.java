package com.google.android.gms.internal.auth;

import android.content.Context;
import android.database.ContentObserver;
import android.util.Log;
import androidx.core.content.PermissionChecker;

/* renamed from: com.google.android.gms.internal.auth.a0 */
/* loaded from: classes5.dex */
public final class C8974a0 implements InterfaceC9099x {

    /* renamed from: c */
    public static C8974a0 f28584c;

    /* renamed from: a */
    public final Context f28585a;

    /* renamed from: b */
    public final ContentObserver f28586b;

    public C8974a0() {
        this.f28585a = null;
        this.f28586b = null;
    }

    /* renamed from: b */
    public static C8974a0 m34361b(Context context) {
        C8974a0 c8974a0;
        synchronized (C8974a0.class) {
            try {
                if (f28584c == null) {
                    f28584c = PermissionChecker.m6944b(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new C8974a0(context) : new C8974a0();
                }
                c8974a0 = f28584c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c8974a0;
    }

    /* renamed from: e */
    public static synchronized void m34362e() {
        Context context;
        try {
            C8974a0 c8974a0 = f28584c;
            if (c8974a0 != null && (context = c8974a0.f28585a) != null && c8974a0.f28586b != null) {
                context.getContentResolver().unregisterContentObserver(f28584c.f28586b);
            }
            f28584c = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC9099x
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final String mo34363a(final String str) {
        Context context = this.f28585a;
        if (context != null && !AbstractC9059p.m34473a(context)) {
            try {
                return (String) AbstractC9089v.m34585a(new InterfaceC9094w() { // from class: com.google.android.gms.internal.auth.y
                    @Override // com.google.android.gms.internal.auth.InterfaceC9094w
                    public final Object zza() {
                        return this.f28760a.m34365d(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException e11) {
                Log.e("GservicesLoader", "Unable to read GServices for: ".concat(String.valueOf(str)), e11);
            }
        }
        return null;
    }

    /* renamed from: d */
    public final /* synthetic */ String m34365d(String str) {
        return AbstractC9054o.m34466a(this.f28585a.getContentResolver(), str, null);
    }

    public C8974a0(Context context) {
        this.f28585a = context;
        C9109z c9109z = new C9109z(this, null);
        this.f28586b = c9109z;
        context.getContentResolver().registerContentObserver(AbstractC9054o.f28674a, true, c9109z);
    }
}
