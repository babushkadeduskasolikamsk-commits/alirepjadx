package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Arrays;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.d8 */
/* loaded from: classes5.dex */
public abstract class AbstractC10070d8 extends AbstractC10084e9 {

    /* renamed from: a */
    public Object[] f30509a = new Object[4];

    /* renamed from: b */
    public int f30510b = 0;

    /* renamed from: c */
    public boolean f30511c;

    public AbstractC10070d8(int i11) {
    }

    /* renamed from: a */
    public final AbstractC10070d8 m36497a(Object obj) {
        obj.getClass();
        m36498b(this.f30510b + 1);
        Object[] objArr = this.f30509a;
        int i11 = this.f30510b;
        this.f30510b = i11 + 1;
        objArr[i11] = obj;
        return this;
    }

    /* renamed from: b */
    public final void m36498b(int i11) {
        Object[] objArr = this.f30509a;
        int length = objArr.length;
        if (length >= i11) {
            if (this.f30511c) {
                this.f30509a = (Object[]) objArr.clone();
                this.f30511c = false;
                return;
            }
            return;
        }
        int i12 = length + (length >> 1) + 1;
        if (i12 < i11) {
            int iHighestOneBit = Integer.highestOneBit(i11 - 1);
            i12 = iHighestOneBit + iHighestOneBit;
        }
        if (i12 < 0) {
            i12 = Integer.MAX_VALUE;
        }
        this.f30509a = Arrays.copyOf(objArr, i12);
        this.f30511c = false;
    }
}
