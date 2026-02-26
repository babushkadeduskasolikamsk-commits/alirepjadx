package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes5.dex */
public enum zzkm implements InterfaceC9978x {
    SOURCE_UNKNOWN(0),
    APP_ASSET(1),
    LOCAL(2),
    CLOUD(3),
    SDK_BUILT_IN(4),
    URI(5);

    private final int zzh;

    zzkm(int i11) {
        this.zzh = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9978x
    public final int zza() {
        return this.zzh;
    }
}
