package com.google.crypto.tink;

import com.google.crypto.tink.shaded.protobuf.ByteString;
import j30.C17426x;

/* loaded from: classes.dex */
public final class KeyTemplate {

    /* renamed from: a */
    public final C17426x f35760a;

    public enum OutputPrefixType {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    /* renamed from: com.google.crypto.tink.KeyTemplate$a */
    public static /* synthetic */ class C11778a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35761a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f35762b;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f35762b = iArr;
            try {
                iArr[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35762b[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35762b[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35762b[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[com.google.crypto.tink.proto.OutputPrefixType.values().length];
            f35761a = iArr2;
            try {
                iArr2[com.google.crypto.tink.proto.OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35761a[com.google.crypto.tink.proto.OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35761a[com.google.crypto.tink.proto.OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35761a[com.google.crypto.tink.proto.OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public KeyTemplate(C17426x c17426x) {
        this.f35760a = c17426x;
    }

    /* renamed from: a */
    public static KeyTemplate m41932a(String str, byte[] bArr, OutputPrefixType outputPrefixType) {
        return new KeyTemplate((C17426x) C17426x.m56923P().m56932z(str).m56930A(ByteString.copyFrom(bArr)).m56931y(m41933c(outputPrefixType)).m42182m());
    }

    /* renamed from: c */
    public static com.google.crypto.tink.proto.OutputPrefixType m41933c(OutputPrefixType outputPrefixType) {
        int i11 = C11778a.f35762b[outputPrefixType.ordinal()];
        if (i11 == 1) {
            return com.google.crypto.tink.proto.OutputPrefixType.TINK;
        }
        if (i11 == 2) {
            return com.google.crypto.tink.proto.OutputPrefixType.LEGACY;
        }
        if (i11 == 3) {
            return com.google.crypto.tink.proto.OutputPrefixType.RAW;
        }
        if (i11 == 4) {
            return com.google.crypto.tink.proto.OutputPrefixType.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    /* renamed from: b */
    public C17426x m41934b() {
        return this.f35760a;
    }
}
