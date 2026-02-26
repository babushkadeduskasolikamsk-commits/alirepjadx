package com.aliexpress.aer.module.reviews.gallery.viewmodel;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.module.reviews.gallery.data.repository.InterfaceC7057b;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: com.aliexpress.aer.module.reviews.gallery.viewmodel.e */
/* loaded from: classes4.dex */
public final class C7120e implements C2169q0.b {

    /* renamed from: a */
    public final Long f22424a;

    /* renamed from: b */
    public final Long f22425b;

    /* renamed from: c */
    public final int f22426c;

    /* renamed from: d */
    public final int f22427d;

    /* renamed from: e */
    public final int f22428e;

    /* renamed from: f */
    public final String f22429f;

    public C7120e(Long l11, Long l12, int i11, int i12, int i13, String mediaData) {
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        this.f22424a = l11;
        this.f22425b = l12;
        this.f22426c = i11;
        this.f22427d = i12;
        this.f22428e = i13;
        this.f22429f = mediaData;
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public AbstractC2165o0 create(Class modelClass) {
        InterfaceC7057b interfaceC7057bM26927a;
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!modelClass.isAssignableFrom(C7119d.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
        AERNetworkClient aERNetworkClientM19289l = C4603d.f16735t.m19289l();
        if (this.f22424a != null) {
            InterfaceC7057b.a aVar = InterfaceC7057b.f22220a;
            long jLongValue = this.f22424a.longValue();
            Long l11 = this.f22425b;
            interfaceC7057bM26927a = aVar.m26927a(jLongValue, l11 != null ? l11.longValue() : 0L, this.f22427d, AbstractC4595a.m19235a(aERNetworkClientM19289l));
        } else {
            interfaceC7057bM26927a = null;
        }
        return new C7119d(this.f22426c, this.f22427d, this.f22428e, this.f22429f, interfaceC7057bM26927a);
    }
}
