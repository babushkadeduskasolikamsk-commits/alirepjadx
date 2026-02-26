package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum Field$Cardinality implements AbstractC1933w.a {
    CARDINALITY_UNKNOWN(0),
    CARDINALITY_OPTIONAL(1),
    CARDINALITY_REQUIRED(2),
    CARDINALITY_REPEATED(3),
    UNRECOGNIZED(-1);

    public static final int CARDINALITY_OPTIONAL_VALUE = 1;
    public static final int CARDINALITY_REPEATED_VALUE = 3;
    public static final int CARDINALITY_REQUIRED_VALUE = 2;
    public static final int CARDINALITY_UNKNOWN_VALUE = 0;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.Field$Cardinality.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.Field$Cardinality$b */
    public static final class C1850b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6674a = new C1850b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return Field$Cardinality.forNumber(i11) != null;
        }
    }

    Field$Cardinality(int i11) {
        this.value = i11;
    }

    public static Field$Cardinality forNumber(int i11) {
        if (i11 == 0) {
            return CARDINALITY_UNKNOWN;
        }
        if (i11 == 1) {
            return CARDINALITY_OPTIONAL;
        }
        if (i11 == 2) {
            return CARDINALITY_REQUIRED;
        }
        if (i11 != 3) {
            return null;
        }
        return CARDINALITY_REPEATED;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1850b.f6674a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static Field$Cardinality valueOf(int i11) {
        return forNumber(i11);
    }
}
