package io.appmetrica.analytics.impl;

import android.content.Context;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import io.appmetrica.analytics.AppMetricaConfig;
import io.appmetrica.analytics.ReporterConfig;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Ih */
/* loaded from: classes6.dex */
public final class C15702Ih implements InterfaceC15768La {

    /* renamed from: a */
    public final Context f46252a;

    /* renamed from: b */
    public final C16035We f46253b;

    /* renamed from: c */
    public final C15990Uh f46254c;

    /* renamed from: d */
    public final Handler f46255d;

    /* renamed from: e */
    public final C16065Xk f46256e;

    /* renamed from: f */
    public final HashMap f46257f;

    /* renamed from: g */
    public final C15582Dm f46258g;

    /* renamed from: h */
    public final List f46259h;

    public C15702Ih(@NonNull Context context, @NonNull C16035We c16035We, @NonNull C15990Uh c15990Uh, @NonNull Handler handler, @NonNull C16065Xk c16065Xk) {
        HashMap map = new HashMap();
        this.f46257f = map;
        this.f46258g = new C15582Dm(new C15751Kh(map));
        this.f46259h = Arrays.asList("20799a27-fa80-4b36-b2db-0f8141f24180", "0e5e9c33-f8c3-4568-86c5-2e4f57523f72");
        this.f46252a = context;
        this.f46253b = c16035We;
        this.f46254c = c15990Uh;
        this.f46255d = handler;
        this.f46256e = c16065Xk;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La, io.appmetrica.analytics.impl.InterfaceC15792Ma
    @NonNull
    /* renamed from: a */
    public final InterfaceC15768La mo53900a() {
        return this;
    }

    @NonNull
    /* renamed from: b */
    public final C15702Ih m53903b() {
        return this;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    @NonNull
    @WorkerThread
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C16056Xb mo53899a(@NonNull AppMetricaConfig appMetricaConfig, boolean z11) {
        this.f46258g.mo53754a(appMetricaConfig.apiKey);
        C16056Xb c16056Xb = new C16056Xb(this.f46252a, this.f46253b, appMetricaConfig, this.f46254c, this.f46256e, new C16019Vm(this, "20799a27-fa80-4b36-b2db-0f8141f24180"), new C16019Vm(this, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"));
        c16056Xb.f47173i = new C16204db(this.f46255d, c16056Xb);
        C16065Xk c16065Xk = this.f46256e;
        C16285gh c16285gh = c16056Xb.f47166b;
        if (c16065Xk != null) {
            c16285gh.f47799b.setUuid(c16065Xk.m54473g());
        } else {
            c16285gh.getClass();
        }
        if (z11) {
            c16056Xb.clearAppEnvironment();
        }
        c16056Xb.m54499a(appMetricaConfig.appEnvironment);
        c16056Xb.m54501b(appMetricaConfig.errorEnvironment);
        c16056Xb.m54505j();
        this.f46254c.f46941f.f48586c = new C15677Hh(c16056Xb);
        this.f46257f.put(appMetricaConfig.apiKey, c16056Xb);
        return c16056Xb;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    /* renamed from: a */
    public final synchronized void mo53902a(@NonNull ReporterConfig reporterConfig) {
        try {
            if (this.f46257f.containsKey(reporterConfig.apiKey)) {
                C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(reporterConfig.apiKey);
                if (c16408lfM54012a.f46585b) {
                    c16408lfM54012a.m54081a(5, "Reporter with apiKey=%s already exists.", reporterConfig.apiKey);
                }
            } else {
                mo53904b(reporterConfig);
                AbstractC16391kn.m55068a(reporterConfig.apiKey);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    @NonNull
    /* renamed from: a */
    public final synchronized InterfaceC15816Na mo53901a(@NonNull AppMetricaConfig appMetricaConfig) {
        InterfaceC15744Ka interfaceC15744Ka;
        try {
            interfaceC15744Ka = (InterfaceC15744Ka) this.f46257f.get(appMetricaConfig.apiKey);
            if (interfaceC15744Ka == null) {
                Context context = this.f46252a;
                C16499p6 c16499p6 = new C16499p6(context, this.f46253b, appMetricaConfig, this.f46254c, new C15644G9(context));
                c16499p6.f47173i = new C16204db(this.f46255d, c16499p6);
                C16065Xk c16065Xk = this.f46256e;
                C16285gh c16285gh = c16499p6.f47166b;
                if (c16065Xk != null) {
                    c16285gh.f47799b.setUuid(c16065Xk.m54473g());
                } else {
                    c16285gh.getClass();
                }
                c16499p6.m54501b(appMetricaConfig.errorEnvironment);
                c16499p6.m54505j();
                interfaceC15744Ka = c16499p6;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC15744Ka;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15768La
    @NonNull
    /* renamed from: b */
    public final synchronized InterfaceC15744Ka mo53904b(@NonNull ReporterConfig reporterConfig) {
        InterfaceC15744Ka interfaceC15744Ka;
        try {
            InterfaceC15744Ka interfaceC15744Ka2 = (InterfaceC15744Ka) this.f46257f.get(reporterConfig.apiKey);
            interfaceC15744Ka = interfaceC15744Ka2;
            if (interfaceC15744Ka2 == null) {
                if (!this.f46259h.contains(reporterConfig.apiKey)) {
                    this.f46256e.m54475i();
                }
                Context context = this.f46252a;
                C16355jc c16355jc = new C16355jc(context, this.f46253b, reporterConfig, this.f46254c, new C15644G9(context));
                c16355jc.f47173i = new C16204db(this.f46255d, c16355jc);
                C16065Xk c16065Xk = this.f46256e;
                C16285gh c16285gh = c16355jc.f47166b;
                if (c16065Xk != null) {
                    c16285gh.f47799b.setUuid(c16065Xk.m54473g());
                } else {
                    c16285gh.getClass();
                }
                c16355jc.m54505j();
                this.f46257f.put(reporterConfig.apiKey, c16355jc);
                interfaceC15744Ka = c16355jc;
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return interfaceC15744Ka;
    }
}
