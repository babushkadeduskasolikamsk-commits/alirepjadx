package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FeatureSet$MessageEncoding implements AbstractC1933w.a {
    MESSAGE_ENCODING_UNKNOWN(0),
    LENGTH_PREFIXED(1),
    DELIMITED(2);

    public static final int DELIMITED_VALUE = 2;
    public static final int LENGTH_PREFIXED_VALUE = 1;
    public static final int MESSAGE_ENCODING_UNKNOWN_VALUE = 0;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$MessageEncoding.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FeatureSet$MessageEncoding$b */
    public static final class C1826b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6662a = new C1826b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FeatureSet$MessageEncoding.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FeatureSet$MessageEncoding(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FeatureSet$MessageEncoding forNumber(int i11) {
        if (i11 == 0) {
            return MESSAGE_ENCODING_UNKNOWN;
        }
        if (i11 == 1) {
            return LENGTH_PREFIXED;
        }
        if (i11 != 2) {
            return null;
        }
        return DELIMITED;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1826b.f6662a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FeatureSet$MessageEncoding valueOf(int i11) {
        return forNumber(i11);
    }
}
