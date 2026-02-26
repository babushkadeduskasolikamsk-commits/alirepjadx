package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum DescriptorProtos$FieldOptions$CType implements AbstractC12579v.a {
    STRING(0),
    CORD(1),
    STRING_PIECE(2);

    public static final int CORD_VALUE = 1;
    public static final int STRING_PIECE_VALUE = 2;
    public static final int STRING_VALUE = 0;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.protobuf.DescriptorProtos$FieldOptions$CType.a
    };
    private final int value;

    /* renamed from: com.google.protobuf.DescriptorProtos$FieldOptions$CType$b */
    public static final class C12492b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37497a = new C12492b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return DescriptorProtos$FieldOptions$CType.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FieldOptions$CType(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FieldOptions$CType forNumber(int i11) {
        if (i11 == 0) {
            return STRING;
        }
        if (i11 == 1) {
            return CORD;
        }
        if (i11 != 2) {
            return null;
        }
        return STRING_PIECE;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12492b.f37497a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldOptions$CType valueOf(int i11) {
        return forNumber(i11);
    }
}
