package mc0;

import hc0.AbstractC15098b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okio.ByteString;

/* renamed from: mc0.c */
/* loaded from: classes3.dex */
public final class C19092c {

    /* renamed from: d */
    public static final String[] f55623d;

    /* renamed from: e */
    public static final C19092c f55624e = new C19092c();

    /* renamed from: a */
    public static final ByteString f55620a = ByteString.INSTANCE.m63698d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    /* renamed from: b */
    public static final String[] f55621b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    /* renamed from: c */
    public static final String[] f55622c = new String[64];

    static {
        String[] strArr = new String[256];
        for (int i11 = 0; i11 < 256; i11++) {
            String binaryString = Integer.toBinaryString(i11);
            Intrinsics.checkNotNullExpressionValue(binaryString, "Integer.toBinaryString(it)");
            strArr[i11] = StringsKt.replace$default(AbstractC15098b.m52769q("%8s", binaryString), ' ', '0', false, 4, (Object) null);
        }
        f55623d = strArr;
        String[] strArr2 = f55622c;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i12 = iArr[0];
        strArr2[i12 | 8] = Intrinsics.stringPlus(strArr2[i12], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i13 = 0; i13 < 3; i13++) {
            int i14 = iArr2[i13];
            int i15 = iArr[0];
            String[] strArr3 = f55622c;
            int i16 = i15 | i14;
            strArr3[i16] = strArr3[i15] + "|" + strArr3[i14];
            strArr3[i16 | 8] = strArr3[i15] + "|" + strArr3[i14] + "|PADDED";
        }
        int length = f55622c.length;
        for (int i17 = 0; i17 < length; i17++) {
            String[] strArr4 = f55622c;
            if (strArr4[i17] == null) {
                strArr4[i17] = f55623d[i17];
            }
        }
    }

    /* renamed from: a */
    public final String m61246a(int i11, int i12) {
        String str;
        if (i12 == 0) {
            return "";
        }
        if (i11 != 2 && i11 != 3) {
            if (i11 == 4 || i11 == 6) {
                return i12 == 1 ? "ACK" : f55623d[i12];
            }
            if (i11 != 7 && i11 != 8) {
                String[] strArr = f55622c;
                if (i12 < strArr.length) {
                    str = strArr[i12];
                    Intrinsics.checkNotNull(str);
                } else {
                    str = f55623d[i12];
                }
                String str2 = str;
                return (i11 != 5 || (i12 & 4) == 0) ? (i11 != 0 || (i12 & 32) == 0) ? str2 : StringsKt.replace$default(str2, "PRIORITY", "COMPRESSED", false, 4, (Object) null) : StringsKt.replace$default(str2, "HEADERS", "PUSH_PROMISE", false, 4, (Object) null);
            }
        }
        return f55623d[i12];
    }

    /* renamed from: b */
    public final String m61247b(int i11) {
        String[] strArr = f55621b;
        return i11 < strArr.length ? strArr[i11] : AbstractC15098b.m52769q("0x%02x", Integer.valueOf(i11));
    }

    /* renamed from: c */
    public final String m61248c(boolean z11, int i11, int i12, int i13, int i14) {
        return AbstractC15098b.m52769q("%s 0x%08x %5d %-13s %s", z11 ? "<<" : ">>", Integer.valueOf(i11), Integer.valueOf(i12), m61247b(i13), m61246a(i13, i14));
    }
}
