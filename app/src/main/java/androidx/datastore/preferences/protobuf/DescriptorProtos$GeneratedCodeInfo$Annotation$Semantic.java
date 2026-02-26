package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic implements AbstractC1933w.a {
    NONE(0),
    SET(1),
    ALIAS(2);

    public static final int ALIAS_VALUE = 2;
    public static final int NONE_VALUE = 0;
    public static final int SET_VALUE = 1;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic$b */
    public static final class C1846b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6672a = new C1846b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic.forNumber(i11) != null;
        }
    }

    DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic forNumber(int i11) {
        if (i11 == 0) {
            return NONE;
        }
        if (i11 == 1) {
            return SET;
        }
        if (i11 != 2) {
            return null;
        }
        return ALIAS;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1846b.f6672a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$GeneratedCodeInfo$Annotation$Semantic valueOf(int i11) {
        return forNumber(i11);
    }
}
