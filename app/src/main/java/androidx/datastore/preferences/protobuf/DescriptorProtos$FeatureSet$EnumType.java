package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$EnumType implements AbstractC1933w.a {
    ENUM_TYPE_UNKNOWN(0),
    OPEN(1),
    CLOSED(2);

    public static final int CLOSED_VALUE = 2;
    public static final int ENUM_TYPE_UNKNOWN_VALUE = 0;
    public static final int OPEN_VALUE = 1;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$EnumType.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$EnumType$b */
    public static final class C1820b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6659a = new C1820b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FeatureSet$EnumType.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FeatureSet$EnumType(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FeatureSet$EnumType forNumber(int i11) {
        if (i11 == 0) {
            return ENUM_TYPE_UNKNOWN;
        }
        if (i11 == 1) {
            return OPEN;
        }
        if (i11 != 2) {
            return null;
        }
        return CLOSED;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1820b.f6659a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$EnumType valueOf(int i11) {
        return forNumber(i11);
    }
}
