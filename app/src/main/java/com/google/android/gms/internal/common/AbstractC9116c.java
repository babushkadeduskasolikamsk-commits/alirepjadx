package com.google.android.gms.internal.common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.common.c */
/* loaded from: classes5.dex */
public abstract class AbstractC9116c extends AbstractC9117d {

    /* renamed from: a */
    public Object[] f28794a = new Object[4];

    /* renamed from: b */
    public int f28795b = 0;

    /* renamed from: c */
    public boolean f28796c;

    public AbstractC9116c(int i11) {
    }

    /* renamed from: a */
    public final AbstractC9116c m34620a(Object obj) {
        int i11;
        obj.getClass();
        int length = this.f28794a.length;
        int i12 = this.f28795b;
        int i13 = i12 + 1;
        if (i13 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i13 <= length) {
            i11 = length;
        } else {
            i11 = (length >> 1) + length + 1;
            if (i11 < i13) {
                int iHighestOneBit = Integer.highestOneBit(i12);
                i11 = iHighestOneBit + iHighestOneBit;
            }
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
        }
        if (i11 > length || this.f28796c) {
            this.f28794a = Arrays.copyOf(this.f28794a, i11);
            this.f28796c = false;
        }
        Object[] objArr = this.f28794a;
        int i14 = this.f28795b;
        this.f28795b = i14 + 1;
        objArr[i14] = obj;
        return this;
    }
}
