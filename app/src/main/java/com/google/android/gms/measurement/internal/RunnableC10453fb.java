package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.InterfaceC9599x1;
import d00.AbstractC13910m;
import java.util.List;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.fb */
/* loaded from: classes5.dex */
public final class RunnableC10453fb implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ String f31671a;

    /* renamed from: b */
    public final /* synthetic */ String f31672b;

    /* renamed from: c */
    public final /* synthetic */ zzr f31673c;

    /* renamed from: d */
    public final /* synthetic */ boolean f31674d;

    /* renamed from: e */
    public final /* synthetic */ InterfaceC9599x1 f31675e;

    /* renamed from: f */
    public final /* synthetic */ C10598oc f31676f;

    public RunnableC10453fb(C10598oc c10598oc, String str, String str2, zzr zzrVar, boolean z11, InterfaceC9599x1 interfaceC9599x1) {
        this.f31671a = str;
        this.f31672b = str2;
        this.f31673c = zzrVar;
        this.f31674d = z11;
        this.f31675e = interfaceC9599x1;
        Objects.requireNonNull(c10598oc);
        this.f31676f = c10598oc;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        Bundle bundle;
        RemoteException e11;
        Bundle bundle2 = new Bundle();
        try {
            C10598oc c10598oc = this.f31676f;
            InterfaceC10383b5 interfaceC10383b5M37356N = c10598oc.m37356N();
            if (interfaceC10383b5M37356N == null) {
                C10433e7 c10433e7 = c10598oc.f31753a;
                c10433e7.mo36887a().m37580o().m37558c("Failed to get user properties; not connected to service", this.f31671a, this.f31672b);
                c10433e7.m36874C().m37432f0(this.f31675e, bundle2);
                return;
            }
            zzr zzrVar = this.f31673c;
            AbstractC13910m.m49335l(zzrVar);
            List<zzpk> listMo36737l2 = interfaceC10383b5M37356N.mo36737l2(this.f31671a, this.f31672b, this.f31674d, zzrVar);
            String[] strArr = C10616pe.f32048i;
            bundle = new Bundle();
            if (listMo36737l2 != null) {
                for (zzpk zzpkVar : listMo36737l2) {
                    String str = zzpkVar.f32572e;
                    if (str != null) {
                        bundle.putString(zzpkVar.f32569b, str);
                    } else {
                        Long l11 = zzpkVar.f32571d;
                        if (l11 != null) {
                            bundle.putLong(zzpkVar.f32569b, l11.longValue());
                        } else {
                            Double d11 = zzpkVar.f32574g;
                            if (d11 != null) {
                                bundle.putDouble(zzpkVar.f32569b, d11.doubleValue());
                            }
                        }
                    }
                }
            }
            try {
                try {
                    c10598oc.m37352J();
                    C10433e7 c10433e72 = c10598oc.f31753a;
                    c10433e72.m36874C().m37432f0(this.f31675e, bundle);
                } catch (Throwable th2) {
                    th = th2;
                    bundle2 = bundle;
                    C10598oc c10598oc2 = this.f31676f;
                    c10598oc2.f31753a.m36874C().m37432f0(this.f31675e, bundle2);
                    throw th;
                }
            } catch (RemoteException e12) {
                e11 = e12;
                this.f31676f.f31753a.mo36887a().m37580o().m37558c("Failed to get user properties; remote exception", this.f31671a, e11);
                C10598oc c10598oc3 = this.f31676f;
                c10598oc3.f31753a.m36874C().m37432f0(this.f31675e, bundle);
            }
        } catch (RemoteException e13) {
            bundle = bundle2;
            e11 = e13;
        } catch (Throwable th3) {
            th = th3;
            C10598oc c10598oc22 = this.f31676f;
            c10598oc22.f31753a.m36874C().m37432f0(this.f31675e, bundle2);
            throw th;
        }
    }
}
