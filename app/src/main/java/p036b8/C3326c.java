package p036b8;

import android.content.Context;
import android.util.SparseArray;
import p054c8.C3628e;
import p197ev.InterfaceC14304h;

/* renamed from: b8.c */
/* loaded from: classes4.dex */
public class C3326c extends AbstractC3324a {

    /* renamed from: a */
    public static C3326c f11821a = new C3326c();

    /* renamed from: b */
    public static SparseArray f11822b = new SparseArray();

    /* renamed from: c */
    public static C3326c m15052c() {
        return f11821a;
    }

    @Override // p036b8.AbstractC3324a
    /* renamed from: b */
    public InterfaceC14304h mo15050b(Context context) {
        return m15053d(-1);
    }

    /* renamed from: d */
    public InterfaceC14304h m15053d(int i11) {
        if (i11 < 0) {
            i11 = -1;
        }
        C3628e c3628e = (C3628e) f11822b.get(i11);
        if (c3628e != null) {
            return c3628e;
        }
        C3628e c3628e2 = new C3628e(i11);
        f11822b.put(i11, c3628e2);
        return c3628e2;
    }
}
