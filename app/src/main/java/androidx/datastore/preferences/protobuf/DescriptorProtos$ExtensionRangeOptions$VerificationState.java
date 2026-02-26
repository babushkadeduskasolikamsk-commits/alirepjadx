package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$ExtensionRangeOptions$VerificationState implements AbstractC1933w.a {
    DECLARATION(0),
    UNVERIFIED(1);

    public static final int DECLARATION_VALUE = 0;
    public static final int UNVERIFIED_VALUE = 1;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$ExtensionRangeOptions$VerificationState.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$ExtensionRangeOptions$VerificationState$b */
    public static final class C1818b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6658a = new C1818b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$ExtensionRangeOptions$VerificationState.forNumber(i11) != null;
        }
    }

    DescriptorProtos$ExtensionRangeOptions$VerificationState(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$ExtensionRangeOptions$VerificationState forNumber(int i11) {
        if (i11 == 0) {
            return DECLARATION;
        }
        if (i11 != 1) {
            return null;
        }
        return UNVERIFIED;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1818b.f6658a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$ExtensionRangeOptions$VerificationState valueOf(int i11) {
        return forNumber(i11);
    }
}
