package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$FieldPresence implements AbstractC1933w.a {
    FIELD_PRESENCE_UNKNOWN(0),
    EXPLICIT(1),
    IMPLICIT(2),
    LEGACY_REQUIRED(3);

    public static final int EXPLICIT_VALUE = 1;
    public static final int FIELD_PRESENCE_UNKNOWN_VALUE = 0;
    public static final int IMPLICIT_VALUE = 2;
    public static final int LEGACY_REQUIRED_VALUE = 3;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$FieldPresence.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$FieldPresence$b */
    public static final class C1822b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6660a = new C1822b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FeatureSet$FieldPresence.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FeatureSet$FieldPresence(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FeatureSet$FieldPresence forNumber(int i11) {
        if (i11 == 0) {
            return FIELD_PRESENCE_UNKNOWN;
        }
        if (i11 == 1) {
            return EXPLICIT;
        }
        if (i11 == 2) {
            return IMPLICIT;
        }
        if (i11 != 3) {
            return null;
        }
        return LEGACY_REQUIRED;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1822b.f6660a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$FieldPresence valueOf(int i11) {
        return forNumber(i11);
    }
}
