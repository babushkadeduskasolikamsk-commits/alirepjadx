package com.google.android.gms.internal.mlkit_vision_common;

import java.util.Iterator;
import java.util.Set;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.b */
/* loaded from: classes5.dex */
public abstract class AbstractC10034b {
    /* renamed from: a */
    public static int m36483a(Set set) {
        Iterator it = set.iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object next = it.next();
            iHashCode += next != null ? next.hashCode() : 0;
        }
        return iHashCode;
    }
}
