package com.google.android.gms.internal.mlkit_vision_common;

import android.os.SystemClock;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.xb */
/* loaded from: classes5.dex */
public abstract class AbstractC10333xb {
    /* renamed from: a */
    public static void m36596a(C10190mb c10190mb, int i11, int i12, long j11, int i13, int i14, int i15, int i16) {
        c10190mb.m36569c(m36597b(i11, i12, j11, i13, i14, i15, i16), zziv.INPUT_IMAGE_CONSTRUCTION);
    }

    /* renamed from: b */
    public static C10320wb m36597b(int i11, int i12, long j11, int i13, int i14, int i15, int i16) {
        return new C10320wb(i11, i12, i15, i13, i14, SystemClock.elapsedRealtime() - j11, i16);
    }
}
