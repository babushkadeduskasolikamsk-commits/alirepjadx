package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$JsonFormat implements AbstractC1933w.a {
    JSON_FORMAT_UNKNOWN(0),
    ALLOW(1),
    LEGACY_BEST_EFFORT(2);

    public static final int ALLOW_VALUE = 1;
    public static final int JSON_FORMAT_UNKNOWN_VALUE = 0;
    public static final int LEGACY_BEST_EFFORT_VALUE = 2;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$JsonFormat.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$JsonFormat$b */
    public static final class C1824b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6661a = new C1824b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FeatureSet$JsonFormat.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FeatureSet$JsonFormat(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FeatureSet$JsonFormat forNumber(int i11) {
        if (i11 == 0) {
            return JSON_FORMAT_UNKNOWN;
        }
        if (i11 == 1) {
            return ALLOW;
        }
        if (i11 != 2) {
            return null;
        }
        return LEGACY_BEST_EFFORT;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1824b.f6661a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$JsonFormat valueOf(int i11) {
        return forNumber(i11);
    }
}
