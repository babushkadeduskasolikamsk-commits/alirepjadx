package e30;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.security.GeneralSecurityException;
import x20.AbstractC22883f;
import x20.AbstractC22894q;
import x20.C22896s;

/* renamed from: e30.e */
/* loaded from: classes.dex */
public final class C14129e extends AbstractC22883f {

    /* renamed from: a */
    public final C14136l f41788a;

    /* renamed from: e30.e$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f41789a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f41790b;

        static {
            int[] iArr = new int[KeyData.KeyMaterialType.values().length];
            f41790b = iArr;
            try {
                iArr[KeyData.KeyMaterialType.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f41790b[KeyData.KeyMaterialType.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[OutputPrefixType.values().length];
            f41789a = iArr2;
            try {
                iArr2[OutputPrefixType.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f41789a[OutputPrefixType.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f41789a[OutputPrefixType.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f41789a[OutputPrefixType.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* renamed from: e30.e$b */
    /* loaded from: classes5.dex */
    public static class b extends AbstractC22894q {

        /* renamed from: a */
        public final String f41791a;

        /* renamed from: b */
        public final OutputPrefixType f41792b;

        public /* synthetic */ b(String str, OutputPrefixType outputPrefixType, a aVar) {
            this(str, outputPrefixType);
        }

        /* renamed from: a */
        public static String m50016a(OutputPrefixType outputPrefixType) {
            int i11 = a.f41789a[outputPrefixType.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK";
        }

        public String toString() {
            return String.format("(typeUrl=%s, outputPrefixType=%s)", this.f41791a, m50016a(this.f41792b));
        }

        public b(String str, OutputPrefixType outputPrefixType) {
            this.f41791a = str;
            this.f41792b = outputPrefixType;
        }
    }

    public C14129e(C14136l c14136l, C22896s c22896s) throws GeneralSecurityException {
        m50014b(c14136l, c22896s);
        this.f41788a = c14136l;
    }

    /* renamed from: b */
    public static void m50014b(C14136l c14136l, C22896s c22896s) throws GeneralSecurityException {
        int i11 = a.f41790b[c14136l.m50041d().ordinal()];
        if (i11 == 1 || i11 == 2) {
            C22896s.m72548b(c22896s);
        }
    }

    @Override // x20.AbstractC22883f
    /* renamed from: a */
    public AbstractC22894q mo50780c() {
        return new b(this.f41788a.m50043f(), this.f41788a.m50042e(), null);
    }
}
