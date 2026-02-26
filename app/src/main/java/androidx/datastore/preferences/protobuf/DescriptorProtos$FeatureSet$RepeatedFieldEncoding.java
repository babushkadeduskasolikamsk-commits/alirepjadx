package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$RepeatedFieldEncoding implements AbstractC1933w.a {
    REPEATED_FIELD_ENCODING_UNKNOWN(0),
    PACKED(1),
    EXPANDED(2);

    public static final int EXPANDED_VALUE = 2;
    public static final int PACKED_VALUE = 1;
    public static final int REPEATED_FIELD_ENCODING_UNKNOWN_VALUE = 0;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$RepeatedFieldEncoding.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$RepeatedFieldEncoding$b */
    public static final class C1828b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6663a = new C1828b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FeatureSet$RepeatedFieldEncoding.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FeatureSet$RepeatedFieldEncoding(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FeatureSet$RepeatedFieldEncoding forNumber(int i11) {
        if (i11 == 0) {
            return REPEATED_FIELD_ENCODING_UNKNOWN;
        }
        if (i11 == 1) {
            return PACKED;
        }
        if (i11 != 2) {
            return null;
        }
        return EXPANDED;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1828b.f6663a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$RepeatedFieldEncoding valueOf(int i11) {
        return forNumber(i11);
    }
}
