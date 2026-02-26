package kotlinx.serialization.json.internal;

import com.alibaba.wireless.security.SecExceptionCode;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.text.Typography;

/* renamed from: kotlinx.serialization.json.internal.m */
/* loaded from: classes3.dex */
public final class C18693m {

    /* renamed from: a */
    public static final C18693m f54233a;

    /* renamed from: b */
    public static final char[] f54234b;

    /* renamed from: c */
    public static final byte[] f54235c;

    static {
        C18693m c18693m = new C18693m();
        f54233a = c18693m;
        f54234b = new char[SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET];
        f54235c = new byte[SecExceptionCode.SEC_ERROR_INIT_TARGET_FILE_ERROR];
        c18693m.m60170f();
        c18693m.m60169e();
    }

    /* renamed from: a */
    public final void m60165a(char c11, char c12) {
        m60166b(c11, c12);
    }

    /* renamed from: b */
    public final void m60166b(int i11, char c11) {
        if (c11 != 'u') {
            f54234b[c11] = (char) i11;
        }
    }

    /* renamed from: c */
    public final void m60167c(char c11, byte b11) {
        m60168d(c11, b11);
    }

    /* renamed from: d */
    public final void m60168d(int i11, byte b11) {
        f54235c[i11] = b11;
    }

    /* renamed from: e */
    public final void m60169e() {
        for (int i11 = 0; i11 < 33; i11++) {
            m60168d(i11, ByteCompanionObject.MAX_VALUE);
        }
        m60168d(9, (byte) 3);
        m60168d(10, (byte) 3);
        m60168d(13, (byte) 3);
        m60168d(32, (byte) 3);
        m60167c(',', (byte) 4);
        m60167c(':', (byte) 5);
        m60167c('{', (byte) 6);
        m60167c('}', (byte) 7);
        m60167c('[', (byte) 8);
        m60167c(']', (byte) 9);
        m60167c(Typography.quote, (byte) 1);
        m60167c('\\', (byte) 2);
    }

    /* renamed from: f */
    public final void m60170f() {
        for (int i11 = 0; i11 < 32; i11++) {
            m60166b(i11, 'u');
        }
        m60166b(8, 'b');
        m60166b(9, 't');
        m60166b(10, 'n');
        m60166b(12, 'f');
        m60166b(13, 'r');
        m60165a('/', '/');
        m60165a(Typography.quote, Typography.quote);
        m60165a('\\', '\\');
    }
}
