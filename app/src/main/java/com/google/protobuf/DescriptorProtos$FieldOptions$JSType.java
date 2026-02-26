package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum DescriptorProtos$FieldOptions$JSType implements AbstractC12579v.a {
    JS_NORMAL(0),
    JS_STRING(1),
    JS_NUMBER(2);

    public static final int JS_NORMAL_VALUE = 0;
    public static final int JS_NUMBER_VALUE = 2;
    public static final int JS_STRING_VALUE = 1;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.protobuf.DescriptorProtos$FieldOptions$JSType.a
    };
    private final int value;

    /* renamed from: com.google.protobuf.DescriptorProtos$FieldOptions$JSType$b */
    public static final class C12494b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37498a = new C12494b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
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

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12494b.f37498a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$JSType valueOf(int i11) {
        return forNumber(i11);
    }
}
