package com.aliexpress.app.navigation;

import android.app.Application;
import android.content.ComponentName;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import nd0.InterfaceC19430a;
import p364kf.C17759a;
import p518qg.InterfaceC20473a;
import sg.InterfaceC21534a;
import sg.InterfaceC21539f;

/* renamed from: com.aliexpress.app.navigation.a */
/* loaded from: classes.dex */
public final class C7798a implements InterfaceC21539f {

    /* renamed from: a */
    public final Application f23932a;

    public C7798a(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23932a = application;
    }

    @Override // sg.InterfaceC21539f
    /* renamed from: a */
    public void mo29383a(InterfaceC20473a coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        if (coordinator instanceof InterfaceC19430a) {
            Iterator it = ((InterfaceC19430a) coordinator).mo16853c().iterator();
            while (it.hasNext()) {
                m29387e((Class) it.next(), false);
            }
        }
    }

    @Override // sg.InterfaceC21539f
    /* renamed from: b */
    public void mo29384b(InterfaceC21534a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (interceptor instanceof InterfaceC19430a) {
            Iterator it = ((InterfaceC19430a) interceptor).mo16853c().iterator();
            while (it.hasNext()) {
                m29387e((Class) it.next(), true);
            }
        }
    }

    @Override // sg.InterfaceC21539f
    /* renamed from: c */
    public void mo29385c(InterfaceC21534a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (interceptor instanceof InterfaceC19430a) {
            Iterator it = ((InterfaceC19430a) interceptor).mo16853c().iterator();
            while (it.hasNext()) {
                m29387e((Class) it.next(), false);
            }
        }
    }

    @Override // sg.InterfaceC21539f
    /* renamed from: d */
    public void mo29386d(InterfaceC20473a coordinator) {
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        if (coordinator instanceof InterfaceC19430a) {
            Iterator it = ((InterfaceC19430a) coordinator).mo16853c().iterator();
            while (it.hasNext()) {
                m29387e((Class) it.next(), true);
            }
        }
    }

    /* renamed from: e */
    public final void m29387e(Class cls, boolean z11) {
        int i11;
        boolean zM57808F0 = C17759a.m57808F0();
        if (!zM57808F0) {
            if (zM57808F0) {
                throw new NoWhenBranchMatchedException();
            }
            z11 = !z11;
        }
        if (z11) {
            i11 = 1;
        } else {
            if (z11) {
                throw new NoWhenBranchMatchedException();
            }
            i11 = 2;
        }
        this.f23932a.getPackageManager().setComponentEnabledSetting(new ComponentName(this.f23932a, (Class<?>) cls), i11, 1);
    }
}
