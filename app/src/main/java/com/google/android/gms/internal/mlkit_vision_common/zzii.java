package com.google.android.gms.internal.mlkit_vision_common;

/* loaded from: classes5.dex */
public enum zzii implements InterfaceC10100g {
    UNKNOWN_FORMAT(0),
    NV16(1),
    NV21(2),
    YV12(3),
    YUV_420_888(7),
    JPEG(8),
    BITMAP(4),
    CM_SAMPLE_BUFFER_REF(5),
    UI_IMAGE(6),
    CV_PIXEL_BUFFER_REF(9);

    private final int zzl;

    zzii(int i11) {
        this.zzl = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.InterfaceC10100g
    public final int zza() {
        return this.zzl;
    }
}
