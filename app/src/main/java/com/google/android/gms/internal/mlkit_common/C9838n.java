package com.google.android.gms.internal.mlkit_common;

/* renamed from: com.google.android.gms.internal.mlkit_common.n */
/* loaded from: classes5.dex */
public final class C9838n {

    /* renamed from: a */
    public final Object f30022a;

    /* renamed from: b */
    public final Object f30023b;

    /* renamed from: c */
    public final Object f30024c;

    public C9838n(Object obj, Object obj2, Object obj3) {
        this.f30022a = obj;
        this.f30023b = obj2;
        this.f30024c = obj3;
    }

    /* renamed from: a */
    public final IllegalArgumentException m36361a() {
        return new IllegalArgumentException("Multiple entries with same key: " + this.f30022a + "=" + this.f30023b + " and " + this.f30022a + "=" + this.f30024c);
    }
}
