package com.google.android.gms.measurement.internal;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import p315j$.util.Objects;

/* renamed from: com.google.android.gms.measurement.internal.ke */
/* loaded from: classes5.dex */
public abstract /* synthetic */ class AbstractC10536ke {
    /* renamed from: a */
    public static /* synthetic */ Set m37170a(Object[] objArr) {
        HashSet hashSet = new HashSet(objArr.length);
        for (Object obj : objArr) {
            Objects.requireNonNull(obj);
            if (!hashSet.add(obj)) {
                throw new IllegalArgumentException("duplicate element: " + obj);
            }
        }
        return Collections.unmodifiableSet(hashSet);
    }
}
