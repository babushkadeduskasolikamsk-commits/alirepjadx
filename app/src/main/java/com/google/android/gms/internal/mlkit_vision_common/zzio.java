package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes5.dex */
public enum zzio implements InterfaceC10100g {
    SOURCE_UNKNOWN(0),
    BITMAP(1),
    BYTEARRAY(2),
    BYTEBUFFER(3),
    FILEPATH(4),
    ANDROID_MEDIA_IMAGE(5);

    private final int zzh;

    zzio(int i11) {
        this.zzh = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10100g
    public final int zza() {
        return this.zzh;
    }
}
