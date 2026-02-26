package b00;

import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import i10.C15270j;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import p315j$.util.DesugarCollections;

/* renamed from: b00.x */
/* loaded from: classes5.dex */
public final class C3222x {

    /* renamed from: a */
    public final Map f11610a = DesugarCollections.synchronizedMap(new WeakHashMap());

    /* renamed from: b */
    public final Map f11611b = DesugarCollections.synchronizedMap(new WeakHashMap());

    /* renamed from: a */
    public final void m14877a(BasePendingResult basePendingResult, boolean z11) {
        this.f11610a.put(basePendingResult, Boolean.valueOf(z11));
        basePendingResult.mo34067b(new C3221w2(this, basePendingResult));
    }

    /* renamed from: b */
    public final void m14878b(C15270j c15270j, boolean z11) {
        this.f11611b.put(c15270j, Boolean.valueOf(z11));
        c15270j.m53167a().mo37719c(new C3225x2(this, c15270j));
    }

    /* renamed from: c */
    public final boolean m14879c() {
        return (this.f11610a.isEmpty() && this.f11611b.isEmpty()) ? false : true;
    }

    /* renamed from: d */
    public final void m14880d() {
        m14884h(false, C3150f.f11406p);
    }

    /* renamed from: e */
    public final void m14881e(int i11, String str) {
        StringBuilder sb2 = new StringBuilder("The connection to Google Play services was lost");
        if (i11 == 1) {
            sb2.append(" due to service disconnection.");
        } else if (i11 == 3) {
            sb2.append(" due to dead object exception.");
        }
        if (str != null) {
            sb2.append(" Last reason for disconnect: ");
            sb2.append(str);
        }
        m14884h(true, new Status(20, sb2.toString()));
    }

    /* renamed from: f */
    public final /* synthetic */ Map m14882f() {
        return this.f11610a;
    }

    /* renamed from: g */
    public final /* synthetic */ Map m14883g() {
        return this.f11611b;
    }

    /* renamed from: h */
    public final void m14884h(boolean z11, Status status) {
        HashMap map;
        HashMap map2;
        Map map3 = this.f11610a;
        synchronized (map3) {
            map = new HashMap(map3);
        }
        Map map4 = this.f11611b;
        synchronized (map4) {
            map2 = new HashMap(map4);
        }
        for (Map.Entry entry : map.entrySet()) {
            if (z11 || ((Boolean) entry.getValue()).booleanValue()) {
                ((BasePendingResult) entry.getKey()).m34073f(status);
            }
        }
        for (Map.Entry entry2 : map2.entrySet()) {
            if (z11 || ((Boolean) entry2.getValue()).booleanValue()) {
                ((C15270j) entry2.getKey()).m53170d(new ApiException(status));
            }
        }
    }
}
