package com.google.android.gms.measurement.internal;

import androidx.collection.C1377a;
import com.google.android.gms.internal.measurement.C9218a7;
import com.google.android.gms.internal.measurement.C9235b7;
import com.google.android.gms.internal.measurement.C9252c7;
import com.google.android.gms.internal.measurement.C9269d7;
import com.google.android.gms.internal.measurement.C9336h6;
import com.google.android.gms.internal.measurement.C9353i6;
import com.google.android.gms.internal.measurement.C9444nd;
import com.google.android.gms.internal.measurement.C9603x5;
import com.google.android.gms.internal.measurement.C9619y5;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.we */
/* loaded from: classes5.dex */
public final class C10728we {

    /* renamed from: a */
    public String f32303a;

    /* renamed from: b */
    public boolean f32304b;

    /* renamed from: c */
    public C9235b7 f32305c;

    /* renamed from: d */
    public BitSet f32306d;

    /* renamed from: e */
    public BitSet f32307e;

    /* renamed from: f */
    public Map f32308f;

    /* renamed from: g */
    public Map f32309g;

    /* renamed from: h */
    public final /* synthetic */ C10425e f32310h;

    public /* synthetic */ C10728we(C10425e c10425e, String str, C9235b7 c9235b7, BitSet bitSet, BitSet bitSet2, Map map, Map map2, byte[] bArr) {
        Objects.requireNonNull(c10425e);
        this.f32310h = c10425e;
        this.f32303a = str;
        this.f32306d = bitSet;
        this.f32307e = bitSet2;
        this.f32308f = map;
        this.f32309g = new C1377a();
        for (Integer num : map2.keySet()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add((Long) map2.get(num));
            this.f32309g.put(num, arrayList);
        }
        this.f32304b = false;
        this.f32305c = c9235b7;
    }

    /* renamed from: a */
    public final void m37677a(AbstractC10393c abstractC10393c) {
        int iMo36713a = abstractC10393c.mo36713a();
        if (abstractC10393c.f31517c != null) {
            this.f32307e.set(iMo36713a, true);
        }
        Boolean bool = abstractC10393c.f31518d;
        if (bool != null) {
            this.f32306d.set(iMo36713a, bool.booleanValue());
        }
        if (abstractC10393c.f31519e != null) {
            Map map = this.f32308f;
            Integer numValueOf = Integer.valueOf(iMo36713a);
            Long l11 = (Long) map.get(numValueOf);
            long jLongValue = abstractC10393c.f31519e.longValue() / 1000;
            if (l11 == null || jLongValue > l11.longValue()) {
                this.f32308f.put(numValueOf, Long.valueOf(jLongValue));
            }
        }
        if (abstractC10393c.f31520f != null) {
            Map map2 = this.f32309g;
            Integer numValueOf2 = Integer.valueOf(iMo36713a);
            List arrayList = (List) map2.get(numValueOf2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f32309g.put(numValueOf2, arrayList);
            }
            if (abstractC10393c.mo36714b()) {
                arrayList.clear();
            }
            C9444nd.m35263a();
            C10433e7 c10433e7 = this.f32310h.f31753a;
            C10521k c10521kM36904w = c10433e7.m36904w();
            String str = this.f32303a;
            C10718w4 c10718w4 = AbstractC10734x4.f32333G0;
            if (c10521kM36904w.m37142H(str, c10718w4) && abstractC10393c.mo36715c()) {
                arrayList.clear();
            }
            C9444nd.m35263a();
            if (!c10433e7.m36904w().m37142H(this.f32303a, c10718w4)) {
                arrayList.add(Long.valueOf(abstractC10393c.f31520f.longValue() / 1000));
                return;
            }
            Long lValueOf = Long.valueOf(abstractC10393c.f31520f.longValue() / 1000);
            if (arrayList.contains(lValueOf)) {
                return;
            }
            arrayList.add(lValueOf);
        }
    }

    /* renamed from: b */
    public final C9619y5 m37678b(int i11) {
        ArrayList arrayList;
        List list;
        C9603x5 c9603x5M36173J = C9619y5.m36173J();
        c9603x5M36173J.m36145v(i11);
        c9603x5M36173J.m36148y(this.f32304b);
        C9235b7 c9235b7 = this.f32305c;
        if (c9235b7 != null) {
            c9603x5M36173J.m36147x(c9235b7);
        }
        C9218a7 c9218a7M34764K = C9235b7.m34764K();
        c9218a7M34764K.m34722x(C10552le.m37218Q(this.f32306d));
        c9218a7M34764K.m34720v(C10552le.m37218Q(this.f32307e));
        Map map = this.f32308f;
        if (map == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(map.size());
            for (Integer num : this.f32308f.keySet()) {
                int iIntValue = num.intValue();
                Long l11 = (Long) this.f32308f.get(num);
                if (l11 != null) {
                    C9336h6 c9336h6M35022G = C9353i6.m35022G();
                    c9336h6M35022G.m34985v(iIntValue);
                    c9336h6M35022G.m34986w(l11.longValue());
                    arrayList2.add((C9353i6) c9336h6M35022G.m35209r());
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList != null) {
            c9218a7M34764K.m34724z(arrayList);
        }
        Map map2 = this.f32309g;
        if (map2 == null) {
            list = Collections.EMPTY_LIST;
        } else {
            ArrayList arrayList3 = new ArrayList(map2.size());
            for (Integer num2 : this.f32309g.keySet()) {
                C9252c7 c9252c7M34860H = C9269d7.m34860H();
                c9252c7M34860H.m34828v(num2.intValue());
                List list2 = (List) this.f32309g.get(num2);
                if (list2 != null) {
                    Collections.sort(list2);
                    c9252c7M34860H.m34829w(list2);
                }
                arrayList3.add((C9269d7) c9252c7M34860H.m35209r());
            }
            list = arrayList3;
        }
        c9218a7M34764K.m34718B(list);
        c9603x5M36173J.m36146w(c9218a7M34764K);
        return (C9619y5) c9603x5M36173J.m35209r();
    }

    /* renamed from: c */
    public final /* synthetic */ BitSet m37679c() {
        return this.f32306d;
    }

    public /* synthetic */ C10728we(C10425e c10425e, String str, byte[] bArr) {
        Objects.requireNonNull(c10425e);
        this.f32310h = c10425e;
        this.f32303a = str;
        this.f32304b = true;
        this.f32306d = new BitSet();
        this.f32307e = new BitSet();
        this.f32308f = new C1377a();
        this.f32309g = new C1377a();
    }
}
