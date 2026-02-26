package com.google.android.gms.internal.mlkit_vision_common;

import p315j$.util.Objects;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.f7 */
/* loaded from: classes5.dex */
public abstract class AbstractC10095f7 {
    /* renamed from: a */
    public static void m36533a(Object obj, Object obj2) {
        if (obj == null) {
            Objects.toString(obj2);
            throw new NullPointerException("null key in entry: null=".concat(String.valueOf(obj2)));
        }
        if (obj2 != null) {
            return;
        }
        throw new NullPointerException("null value in entry: " + obj + "=null");
    }
}
