package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufStateStorage;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.collection.CollectionUtils;
import io.appmetrica.analytics.coreutils.internal.system.SystemServiceUtils;
import java.util.Collections;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Dg */
/* loaded from: classes6.dex */
public final class C15576Dg extends AbstractC16534qg {

    /* renamed from: b */
    public final C15914Rd f46011b;

    /* renamed from: c */
    public final ProtobufStateStorage f46012c;

    /* renamed from: d */
    public final C15832O2 f46013d;

    /* renamed from: e */
    public final C16320i2 f46014e;

    /* renamed from: f */
    public final C15612F2 f46015f;

    public C15576Dg(C16348j5 c16348j5, C15914Rd c15914Rd) {
        this(c16348j5, c15914Rd, C16165bm.m54643a(C16094Z1.class).m54679a(c16348j5.getContext()), new C15832O2(c16348j5.getContext()), new C16320i2(), new C15612F2(c16348j5.getContext()));
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16534qg
    /* renamed from: a */
    public final boolean mo53706a(@NonNull C15954T5 c15954t5) {
        C16348j5 c16348j5 = this.f48404a;
        c16348j5.f47953b.toString();
        if (!c16348j5.f47973v.m55604c() || !c16348j5.m55011x()) {
            return false;
        }
        C16094Z1 c16094z1 = (C16094Z1) this.f46012c.read();
        List list = c16094z1.f47160a;
        C15808N2 c15808n2 = c16094z1.f47161b;
        C15832O2 c15832o2 = this.f46013d;
        c15832o2.getClass();
        C16094Z1 c16094z12 = null;
        C15808N2 c15808n2M53938a = AndroidUtils.isApiAchieved(28) ? C15736K2.m53938a(c15832o2.f46613a, c15832o2.f46614b) : null;
        List list2 = c16094z1.f47162c;
        List list3 = (List) SystemServiceUtils.accessSystemServiceSafelyOrDefault(this.f46015f.f46083a, "getting available providers", "location manager", Collections.EMPTY_LIST, new C15587E2());
        C15914Rd c15914Rd = this.f46011b;
        Context context = this.f48404a.f47952a;
        c15914Rd.getClass();
        List listM54194a = C15914Rd.m54194a(context, list);
        if (listM54194a != null || !AbstractC16391kn.m55073a(c15808n2, c15808n2M53938a) || !CollectionUtils.areCollectionsEqual(list2, list3)) {
            if (listM54194a != null) {
                list = listM54194a;
            }
            c16094z12 = new C16094Z1(list, c15808n2M53938a, list3);
        }
        if (c16094z12 != null) {
            C16327i9 c16327i9 = c16348j5.f47966o;
            C15954T5 c15954t5M54252a = C15954T5.m54252a(c15954t5, c16094z12.f47160a, c16094z12.f47161b, this.f46014e, c16094z12.f47162c);
            c16327i9.m54955a(c15954t5M54252a, C16064Xj.m54448a(c16327i9.f47893c.m54452b(c15954t5M54252a), c15954t5M54252a.f46875i));
            long jCurrentTimeSeconds = c16327i9.f47900j.currentTimeSeconds();
            c16327i9.f47902l = jCurrentTimeSeconds;
            c16327i9.f47891a.m55377a(jCurrentTimeSeconds).m55441b();
            this.f46012c.save(c16094z12);
            return false;
        }
        if (!c16348j5.m54987A()) {
            return false;
        }
        C16327i9 c16327i92 = c16348j5.f47966o;
        C15954T5 c15954t5M54252a2 = C15954T5.m54252a(c15954t5, c16094z1.f47160a, c16094z1.f47161b, this.f46014e, c16094z1.f47162c);
        c16327i92.m54955a(c15954t5M54252a2, C16064Xj.m54448a(c16327i92.f47893c.m54452b(c15954t5M54252a2), c15954t5M54252a2.f46875i));
        long jCurrentTimeSeconds2 = c16327i92.f47900j.currentTimeSeconds();
        c16327i92.f47902l = jCurrentTimeSeconds2;
        c16327i92.f47891a.m55377a(jCurrentTimeSeconds2).m55441b();
        return false;
    }

    public C15576Dg(C16348j5 c16348j5, C15914Rd c15914Rd, ProtobufStateStorage protobufStateStorage, C15832O2 c15832o2, C16320i2 c16320i2, C15612F2 c15612f2) {
        super(c16348j5);
        this.f46011b = c15914Rd;
        this.f46012c = protobufStateStorage;
        this.f46013d = c15832o2;
        this.f46014e = c16320i2;
        this.f46015f = c15612f2;
    }
}
