package com.airbnb.lottie;

import android.support.v4.media.AbstractC0272a;
import androidx.collection.C1379b;
import androidx.core.util.C1610e;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import p669v6.C22415h;

/* renamed from: com.airbnb.lottie.q0 */
/* loaded from: classes3.dex */
public class C4016q0 {

    /* renamed from: a */
    public boolean f13582a = false;

    /* renamed from: b */
    public final Set f13583b = new C1379b();

    /* renamed from: c */
    public final Map f13584c = new HashMap();

    /* renamed from: d */
    public final Comparator f13585d = new a();

    /* renamed from: com.airbnb.lottie.q0$a */
    public class a implements Comparator {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(C1610e c1610e, C1610e c1610e2) {
            float fFloatValue = ((Float) c1610e.f6276b).floatValue();
            float fFloatValue2 = ((Float) c1610e2.f6276b).floatValue();
            if (fFloatValue2 > fFloatValue) {
                return 1;
            }
            return fFloatValue > fFloatValue2 ? -1 : 0;
        }
    }

    /* renamed from: a */
    public void m16811a(String str, float f11) {
        if (this.f13582a) {
            C22415h c22415h = (C22415h) this.f13584c.get(str);
            if (c22415h == null) {
                c22415h = new C22415h();
                this.f13584c.put(str, c22415h);
            }
            c22415h.m71507a(f11);
            if (str.equals("__container")) {
                Iterator it = this.f13583b.iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
            }
        }
    }

    /* renamed from: b */
    public void m16812b(boolean z11) {
        this.f13582a = z11;
    }
}
