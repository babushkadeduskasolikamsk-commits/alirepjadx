package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.aliexpress.module.share.service.ShareConstants;
import io.appmetrica.analytics.coreapi.internal.executors.ICommonExecutor;
import io.appmetrica.analytics.networktasks.internal.NetworkServiceLocator;
import io.appmetrica.analytics.networktasks.internal.NetworkTask;
import java.util.concurrent.TimeUnit;

/* renamed from: io.appmetrica.analytics.impl.Th */
/* loaded from: classes6.dex */
public final class C15966Th extends C16590sm {

    /* renamed from: e */
    public final RunnableC15942Sh f46893e;

    /* renamed from: f */
    public final ICommonExecutor f46894f;

    public C15966Th(@NonNull C16348j5 c16348j5, @NonNull InterfaceC15969Tk interfaceC15969Tk, @NonNull ICommonExecutor iCommonExecutor) {
        super(c16348j5, interfaceC15969Tk);
        this.f46893e = new RunnableC15942Sh(this);
        this.f46894f = iCommonExecutor;
    }

    @Override // io.appmetrica.analytics.impl.C16590sm
    /* renamed from: a */
    public final void mo54294a() {
        this.f46894f.remove(this.f46893e);
    }

    @Override // io.appmetrica.analytics.impl.C16590sm
    /* renamed from: f */
    public final void mo54295f() {
        this.f48592d.mo54299a();
        C15798Mg c15798Mg = (C15798Mg) ((C16348j5) this.f48589a).f47963l.m55468a();
        if (c15798Mg.f46529l.mo53898a(c15798Mg.f46528k)) {
            String str = c15798Mg.f46531n;
            if (TextUtils.isEmpty(str) || ShareConstants.PARAMS_INVALID.equals(str)) {
                return;
            }
            try {
                NetworkTask networkTaskM55374a = C16581sd.m55374a((C16348j5) this.f48589a);
                C16278ga.f47728C.getClass();
                NetworkServiceLocator.getInstance().getNetworkCore().startTask(networkTaskM55374a);
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: g */
    public final void m54296g() {
        synchronized (this.f48590b) {
            try {
                if (!this.f48591c) {
                    this.f46894f.remove(this.f46893e);
                    m54297h();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: h */
    public final void m54297h() {
        if (((C15798Mg) ((C16348j5) this.f48589a).f47963l.m55468a()).f46525h > 0) {
            this.f46894f.executeDelayed(this.f46893e, TimeUnit.SECONDS.toMillis(((C15798Mg) ((C16348j5) this.f48589a).f47963l.m55468a()).f46525h));
        }
    }
}
