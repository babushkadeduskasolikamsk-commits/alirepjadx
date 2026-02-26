package androidx.datastore.preferences.protobuf;

import androidx.datastore.preferences.protobuf.AbstractC1933w;

/* loaded from: classes3.dex */
public enum DescriptorProtos$FileOptions$OptimizeMode implements AbstractC1933w.a {
    SPEED(1),
    CODE_SIZE(2),
    LITE_RUNTIME(3);

    public static final int CODE_SIZE_VALUE = 2;
    public static final int LITE_RUNTIME_VALUE = 3;
    public static final int SPEED_VALUE = 1;
    private static final AbstractC1933w.b internalValueMap = new AbstractC1933w.b() { // from class: androidx.datastore.preferences.protobuf.DescriptorProtos$FileOptions$OptimizeMode.a
    };
    private final int value;

    /* renamed from: androidx.datastore.preferences.protobuf.DescriptorProtos$FileOptions$OptimizeMode$b */
    public static final class C1844b implements AbstractC1933w.c {

        /* renamed from: a */
        public static final AbstractC1933w.c f6671a = new C1844b();

        @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.c
        /* renamed from: a */
        public boolean mo8265a(int i11) {
            return DescriptorProtos$FileOptions$OptimizeMode.forNumber(i11) != null;
        }
    }

    DescriptorProtos$FileOptions$OptimizeMode(int i11) {
        this.value = i11;
    }

    public static DescriptorProtos$FileOptions$OptimizeMode forNumber(int i11) {
        if (i11 == 1) {
            return SPEED;
        }
        if (i11 == 2) {
            return CODE_SIZE;
        }
        if (i11 != 3) {
            return null;
        }
        return LITE_RUNTIME;
    }

    public static AbstractC1933w.b internalGetValueMap() {
        return internalValueMap;
    }

    public static AbstractC1933w.c internalGetVerifier() {
        return C1844b.f6671a;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1933w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static DescriptorProtos$FileOptions$OptimizeMode valueOf(int i11) {
        return forNumber(i11);
    }
}
