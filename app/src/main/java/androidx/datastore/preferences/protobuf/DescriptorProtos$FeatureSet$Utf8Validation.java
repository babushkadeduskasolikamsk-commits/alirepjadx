package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$Utf8Validation implements AbstractC1933w.a {
    UTF8_VALIDATION_UNKNOWN(0),
    VERIFY(2),
    NONE(3);

    public static final int NONE_VALUE = 3;
    public static final int UTF8_VALIDATION_UNKNOWN_VALUE = 0;
    public static final int VERIFY_VALUE = 2;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$Utf8Validation.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$Utf8Validation$b */
    public static final class C1830b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6664a = new C1830b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FeatureSet$Utf8Validation.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FeatureSet$Utf8Validation(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FeatureSet$Utf8Validation forNumber(int i11) {
        if (i11 == 0) {
            return UTF8_VALIDATION_UNKNOWN;
        }
        if (i11 == 2) {
            return VERIFY;
        }
        if (i11 != 3) {
            return null;
        }
        return NONE;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1830b.f6664a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$Utf8Validation valueOf(int i11) {
        return forNumber(i11);
    }
}
