package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FieldOptions$JSType implements AbstractC1933w.a {
    JS_NORMAL(0),
    JS_STRING(1),
    JS_NUMBER(2);

    public static final int JS_NORMAL_VALUE = 0;
    public static final int JS_NUMBER_VALUE = 2;
    public static final int JS_STRING_VALUE = 1;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$JSType.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FieldOptions$JSType$b */
    public static final class C1838b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6668a = new C1838b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FieldOptions$JSType.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FieldOptions$JSType(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FieldOptions$JSType forNumber(int i11) {
        if (i11 == 0) {
            return JS_NORMAL;
        }
        if (i11 == 1) {
            return JS_STRING;
        }
        if (i11 != 2) {
            return null;
        }
        return JS_NUMBER;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1838b.f6668a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$JSType valueOf(int i11) {
        return forNumber(i11);
    }
}
