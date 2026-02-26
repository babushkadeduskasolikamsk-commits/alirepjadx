package io.appmetrica.analytics.impl;

import android.content.Context;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.impl.Bf */
/* loaded from: classes6.dex */
public final class C15525Bf {

    /* renamed from: a */
    public final C15749Kf f45922a;

    /* renamed from: b */
    public final C16578sa f45923b;

    /* renamed from: c */
    public final C16012Vf f45924c;

    /* renamed from: d */
    public final Lazy f45925d = LazyKt.lazy(new C16733yf(this));

    /* renamed from: e */
    public final Lazy f45926e = LazyKt.lazy(new C16683wf(this));

    /* renamed from: f */
    public final Lazy f45927f = LazyKt.lazy(new C15500Af(this));

    /* renamed from: g */
    public final ArrayList f45928g = new ArrayList();

    public C15525Bf(C15749Kf c15749Kf, C15988Uf c15988Uf, C16578sa c16578sa, C16012Vf c16012Vf) {
        this.f45922a = c15749Kf;
        this.f45923b = c16578sa;
        this.f45924c = c16012Vf;
    }

    /* renamed from: a */
    public static final InterfaceC16608tf m53682a(C15525Bf c15525Bf) {
        return (InterfaceC16608tf) c15525Bf.f45925d.getValue();
    }

    /* renamed from: a */
    public static final void m53683a(C15525Bf c15525Bf, C15797Mf c15797Mf, InterfaceC16608tf interfaceC16608tf) {
        boolean zAreEqual;
        c15525Bf.f45928g.add(c15797Mf);
        C16012Vf c16012Vf = c15525Bf.f45924c;
        if (c15797Mf == null) {
            c16012Vf.getClass();
        } else {
            SafePackageManager safePackageManager = c16012Vf.f46973b;
            Context context = c16012Vf.f46972a;
            String installerPackageName = safePackageManager.getInstallerPackageName(context, context.getPackageName());
            int iOrdinal = c15797Mf.f46520d.ordinal();
            if (iOrdinal == 1) {
                zAreEqual = Intrinsics.areEqual(c16012Vf.f46977f, installerPackageName);
            } else if (iOrdinal == 2) {
                zAreEqual = Intrinsics.areEqual(c16012Vf.f46978g, installerPackageName);
            }
            if (zAreEqual) {
                c15525Bf.m53684a(c15797Mf);
                return;
            }
        }
        interfaceC16608tf.mo55445a();
    }

    /* renamed from: a */
    public final void m53684a(C15797Mf c15797Mf) {
        C15749Kf c15749Kf = this.f45922a;
        synchronized (c15749Kf) {
            c15749Kf.f46398b = c15797Mf;
            c15749Kf.f46399c = true;
            c15749Kf.f46400d.m55553a(c15797Mf);
            c15749Kf.f46400d.m55558d();
            c15749Kf.m53949a(c15749Kf.f46398b);
        }
    }
}
