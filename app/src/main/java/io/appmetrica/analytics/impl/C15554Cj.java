package io.appmetrica.analytics.impl;

import android.util.SparseArray;
import com.alibaba.wireless.security.SecExceptionCode;

/* renamed from: io.appmetrica.analytics.impl.Cj */
/* loaded from: classes6.dex */
public final class C15554Cj extends AbstractC16605tc {

    /* renamed from: a */
    public final C16691wn f45969a;

    public C15554Cj() {
        this(C16278ga.m54855h().m54881z().m53696b());
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16605tc
    /* renamed from: a */
    public final void mo53713a(int i11) {
        C16691wn c16691wn = this.f45969a;
        synchronized (c16691wn) {
            C16766zn c16766zn = c16691wn.f48834a;
            c16766zn.m55624a(c16766zn.m55623a().put("last_migration_api_level", i11));
        }
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16605tc
    /* renamed from: b */
    public final int mo53714b() {
        int iOptInt;
        C16691wn c16691wn = this.f45969a;
        synchronized (c16691wn) {
            iOptInt = c16691wn.f48834a.m55623a().optInt("last_migration_api_level", -1);
        }
        return iOptInt;
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16605tc
    /* renamed from: c */
    public final SparseArray<C15579Dj> mo53715c() {
        SparseArray<C15579Dj> sparseArray = new SparseArray<>(1);
        sparseArray.put(SecExceptionCode.SEC_ERROR_INIT_LOAD_INTERFACE_NOT_EXISTED, new C15579Dj(this.f45969a));
        return sparseArray;
    }

    public C15554Cj(C16691wn c16691wn) {
        this.f45969a = c16691wn;
    }
}
