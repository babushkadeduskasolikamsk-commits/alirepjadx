package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FieldOptions$OptionRetention implements AbstractC1933w.a {
    RETENTION_UNKNOWN(0),
    RETENTION_RUNTIME(1),
    RETENTION_SOURCE(2);

    public static final int RETENTION_RUNTIME_VALUE = 1;
    public static final int RETENTION_SOURCE_VALUE = 2;
    public static final int RETENTION_UNKNOWN_VALUE = 0;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$OptionRetention.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$OptionRetention$b */
    public static final class C1840b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6669a = new C1840b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FieldOptions$OptionRetention.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FieldOptions$OptionRetention(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FieldOptions$OptionRetention forNumber(int i11) {
        if (i11 == 0) {
            return RETENTION_UNKNOWN;
        }
        if (i11 == 1) {
            return RETENTION_RUNTIME;
        }
        if (i11 != 2) {
            return null;
        }
        return RETENTION_SOURCE;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1840b.f6669a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$OptionRetention valueOf(int i11) {
        return forNumber(i11);
    }
}
