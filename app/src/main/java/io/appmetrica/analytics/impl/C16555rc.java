package io.appmetrica.analytics.impl;

import android.util.SparseArray;

/* renamed from: io.appmetrica.analytics.impl.rc */
/* loaded from: classes6.dex */
public final class C16555rc {

    /* renamed from: c */
    public static final SparseArray f48474c;

    /* renamed from: a */
    public final String f48475a;

    /* renamed from: b */
    public final String f48476b;

    static {
        SparseArray sparseArray = new SparseArray();
        f48474c = sparseArray;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        sparseArray.put(5891, new C16555rc("jvm", "binder"));
        sparseArray.put(5890, new C16555rc("jvm", "intent"));
        sparseArray.put(5889, new C16555rc("jvm", "file"));
        sparseArray.put(5897, new C16555rc("jni_native", "file"));
        sparseArray.put(5898, new C16555rc("jni_native", "file"));
    }

    public C16555rc(String str, String str2) {
        this.f48475a = str;
        this.f48476b = str2;
    }
}
