package com.google.android.gms.internal.mlkit_common;

/* loaded from: classes5.dex */
public enum zzkl implements InterfaceC9978x {
    TYPE_UNKNOWN(0),
    CUSTOM(1),
    AUTOML_IMAGE_LABELING(2),
    BASE_TRANSLATE(3),
    CUSTOM_OBJECT_DETECTION(4),
    CUSTOM_IMAGE_LABELING(5),
    BASE_ENTITY_EXTRACTION(6),
    BASE_DIGITAL_INK(7),
    TOXICITY_DETECTION(8);

    private final int zzk;

    zzkl(int i11) {
        this.zzk = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_common.InterfaceC9978x
    public final int zza() {
        return this.zzk;
    }
}
