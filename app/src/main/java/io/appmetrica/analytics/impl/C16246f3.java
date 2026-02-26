package io.appmetrica.analytics.impl;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.f3 */
/* loaded from: classes6.dex */
public final class C16246f3 implements InterfaceC15529Bj {

    /* renamed from: a */
    public final ArrayList f47641a;

    /* renamed from: b */
    public Intent f47642b;

    /* renamed from: c */
    public final Context f47643c;

    /* renamed from: d */
    public final C15763L5 f47644d;

    public C16246f3(@NonNull Context context, @NonNull ICommonExecutor iCommonExecutor) {
        this(context, iCommonExecutor, 0);
    }

    @Nullable
    /* renamed from: a */
    public final synchronized Intent m54782a(@NonNull Consumer<Intent> consumer) {
        this.f47641a.add(consumer);
        return this.f47642b;
    }

    /* renamed from: b */
    public final void m54783b() {
        this.f47642b = null;
        C15763L5 c15763l5 = this.f47644d;
        Context context = this.f47643c;
        synchronized (c15763l5) {
            if (c15763l5.f46429b) {
                try {
                    context.unregisterReceiver(c15763l5.f46428a);
                    c15763l5.f46429b = false;
                } catch (Throwable unused) {
                }
            }
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final synchronized void onCreate() {
        Intent intentM54781a = m54781a();
        this.f47642b = intentM54781a;
        Iterator it = this.f47641a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(intentM54781a);
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15529Bj
    public final synchronized void onDestroy() {
        this.f47642b = null;
        m54783b();
        Iterator it = this.f47641a.iterator();
        while (it.hasNext()) {
            ((Consumer) it.next()).consume(null);
        }
    }

    public C16246f3(Context context, ICommonExecutor iCommonExecutor, int i11) {
        this.f47641a = new ArrayList();
        this.f47642b = null;
        this.f47643c = context;
        this.f47644d = AbstractC15739K5.m53941a(new C15662H2(new C16221e3(this), iCommonExecutor));
    }

    /* renamed from: a */
    public final Intent m54781a() {
        Intent intentRegisterReceiver;
        IntentFilter intentFilter = new IntentFilter("android.intent.action.BATTERY_CHANGED");
        C15763L5 c15763l5 = this.f47644d;
        Context context = this.f47643c;
        synchronized (c15763l5) {
            try {
                intentRegisterReceiver = context.registerReceiver(c15763l5.f46428a, intentFilter);
                try {
                    c15763l5.f46429b = true;
                } catch (Throwable unused) {
                }
            } catch (Throwable unused2) {
                intentRegisterReceiver = null;
            }
        }
        return intentRegisterReceiver;
    }
}
