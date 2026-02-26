package x20;

import com.google.crypto.tink.proto.C11817a;
import com.google.crypto.tink.proto.OutputPrefixType;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* renamed from: x20.c */
/* loaded from: classes.dex */
public abstract class AbstractC22880c {

    /* renamed from: a */
    public static final byte[] f67793a = new byte[0];

    /* renamed from: x20.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f67794a;

        static {
            int[] iArr = new int[OutputPrefixType.values().length];
            f67794a = iArr;
            try {
                iArr[OutputPrefixType.LEGACY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f67794a[OutputPrefixType.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f67794a[OutputPrefixType.TINK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f67794a[OutputPrefixType.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: a */
    public static byte[] m72521a(C11817a.c cVar) throws GeneralSecurityException {
        int i11 = a.f67794a[cVar.m42042O().ordinal()];
        if (i11 == 1 || i11 == 2) {
            return ByteBuffer.allocate(5).put((byte) 0).putInt(cVar.m42041N()).array();
        }
        if (i11 == 3) {
            return ByteBuffer.allocate(5).put((byte) 1).putInt(cVar.m42041N()).array();
        }
        if (i11 == 4) {
            return f67793a;
        }
        throw new GeneralSecurityException("unknown output prefix type");
    }
}
