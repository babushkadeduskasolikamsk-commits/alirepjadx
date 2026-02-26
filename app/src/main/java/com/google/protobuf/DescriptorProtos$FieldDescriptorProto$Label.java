package com.google.protobuf;

import com.google.protobuf.AbstractC12579v;

/* loaded from: classes5.dex */
public enum DescriptorProtos$FieldDescriptorProto$Label implements AbstractC12579v.a {
    LABEL_OPTIONAL(1),
    LABEL_REQUIRED(2),
    LABEL_REPEATED(3);

    public static final int LABEL_OPTIONAL_VALUE = 1;
    public static final int LABEL_REPEATED_VALUE = 3;
    public static final int LABEL_REQUIRED_VALUE = 2;
    private static final AbstractC12579v.b internalValueMap = new AbstractC12579v.b() { // from class: com.google.protobuf.DescriptorProtos$FieldDescriptorProto$Label.a
    };
    private final int value;

    /* renamed from: com.google.protobuf.DescriptorProtos$FieldDescriptorProto$Label$b */
    public static final class C12488b implements AbstractC12579v.c {

        /* renamed from: a */
        public static final AbstractC12579v.c f37495a = new C12488b();

        @Override // com.google.protobuf.AbstractC12579v.c
        /* renamed from: a */
        public boolean mo40530a(int i11) {
            return DescriptorProtos$FieldDescriptorProto$Label.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FieldDescriptorProto$Label(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FieldDescriptorProto$Label forNumber(int i11) {
        if (i11 == 1) {
            return LABEL_OPTIONAL;
        }
        if (i11 == 2) {
            return LABEL_REQUIRED;
        }
        if (i11 != 3) {
            return null;
        }
        return LABEL_REPEATED;
    }

    public static AbstractC12579v.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC12579v.c internalGetVerifier() {
        return C12488b.f37495a;
    }

    @Override // com.google.protobuf.AbstractC12579v.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FieldDescriptorProto$Label valueOf(int i11) {
        return forNumber(i11);
    }
}
