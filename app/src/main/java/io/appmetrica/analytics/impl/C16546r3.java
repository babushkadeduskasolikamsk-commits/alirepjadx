package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.billinginterface.internal.BillingType;
import io.appmetrica.analytics.billinginterface.internal.monitor.BillingMonitor;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoSender;
import io.appmetrica.analytics.billinginterface.internal.storage.BillingInfoStorage;
import io.appmetrica.analytics.billingv6.internal.BillingLibraryMonitor;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationState;
import io.appmetrica.analytics.coreapi.internal.servicecomponents.applicationstate.ApplicationStateProvider;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.concurrent.Executor;

/* renamed from: io.appmetrica.analytics.impl.r3 */
/* loaded from: classes6.dex */
public final class C16546r3 implements InterfaceC16664vl {

    /* renamed from: a */
    public BillingMonitor f48456a;

    /* renamed from: b */
    public final Context f48457b;

    /* renamed from: c */
    public final Executor f48458c;

    /* renamed from: d */
    public final Executor f48459d;

    /* renamed from: e */
    public final BillingType f48460e;

    /* renamed from: f */
    public final BillingInfoStorage f48461f;

    /* renamed from: g */
    public final BillingInfoSender f48462g;

    /* renamed from: h */
    public final ApplicationStateProvider f48463h;

    /* renamed from: i */
    public final C16496p3 f48464i;

    public C16546r3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull BillingType billingType, @NonNull BillingInfoStorage billingInfoStorage, @NonNull BillingInfoSender billingInfoSender) {
        this(context, executor, executor2, billingType, billingInfoStorage, billingInfoSender, C16278ga.m54855h().m54859c(), new C16496p3());
    }

    /* renamed from: a */
    public final void m55301a(@NonNull C16539ql c16539ql, @Nullable Boolean bool) {
        BillingMonitor c15932s7;
        if (((Boolean) WrapUtils.getOrDefault(bool, Boolean.TRUE)).booleanValue()) {
            synchronized (this) {
                try {
                    C16496p3 c16496p3 = this.f48464i;
                    Context context = this.f48457b;
                    Executor executor = this.f48458c;
                    Executor executor2 = this.f48459d;
                    BillingType billingType = this.f48460e;
                    BillingInfoStorage billingInfoStorage = this.f48461f;
                    BillingInfoSender billingInfoSender = this.f48462g;
                    c16496p3.getClass();
                    if (AbstractC16471o3.f48255a[billingType.ordinal()] == 1) {
                        c15932s7 = new BillingLibraryMonitor(context, executor, executor2, billingInfoStorage, billingInfoSender, null, null, 96, null);
                    } else {
                        c15932s7 = new C15932S7();
                    }
                    this.f48456a = c15932s7;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c15932s7.onBillingConfigChanged(c16539ql.f48439x);
            if (this.f48463h.registerStickyObserver(new C16521q3(this)) == ApplicationState.VISIBLE) {
                try {
                    BillingMonitor billingMonitor = this.f48456a;
                    if (billingMonitor != null) {
                        billingMonitor.onSessionResumed();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public C16546r3(@NonNull Context context, @NonNull Executor executor, @NonNull Executor executor2, @NonNull BillingType billingType, @NonNull BillingInfoStorage billingInfoStorage, @NonNull BillingInfoSender billingInfoSender, @NonNull ApplicationStateProvider applicationStateProvider, @NonNull C16496p3 c16496p3) {
        this.f48457b = context;
        this.f48458c = executor;
        this.f48459d = executor2;
        this.f48460e = billingType;
        this.f48461f = billingInfoStorage;
        this.f48462g = billingInfoSender;
        this.f48463h = applicationStateProvider;
        this.f48464i = c16496p3;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC16664vl
    /* renamed from: a */
    public final synchronized void mo53935a(@NonNull C16539ql c16539ql) {
        BillingMonitor billingMonitor;
        synchronized (this) {
            billingMonitor = this.f48456a;
        }
        if (billingMonitor != null) {
            billingMonitor.onBillingConfigChanged(c16539ql.f48439x);
        }
    }
}
