package com.google.android.gms.internal.mlkit_common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.mlkit_common.j */
/* loaded from: classes5.dex */
public abstract class AbstractC9780j extends AbstractC9795k {

    /* renamed from: a */
    public Object[] f29875a = new Object[4];

    /* renamed from: b */
    public int f29876b = 0;

    /* renamed from: c */
    public boolean f29877c;

    public AbstractC9780j(int i11) {
    }

    /* renamed from: b */
    public final AbstractC9780j m36350b(Object obj) {
        obj.getClass();
        m36351c(this.f29876b + 1);
        Object[] objArr = this.f29875a;
        int i11 = this.f29876b;
        this.f29876b = i11 + 1;
        objArr[i11] = obj;
        return this;
    }

    /* renamed from: c */
    public final void m36351c(int i11) {
        Object[] objArr = this.f29875a;
        int length = objArr.length;
        if (length < i11) {
            this.f29875a = Arrays.copyOf(objArr, AbstractC9795k.m36353a(length, i11));
            this.f29877c = false;
        } else if (this.f29877c) {
            this.f29875a = (Object[]) objArr.clone();
            this.f29877c = false;
        }
    }
}
