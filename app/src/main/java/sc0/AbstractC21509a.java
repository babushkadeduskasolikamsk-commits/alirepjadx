package sc0;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import okio.C19781e;

/* renamed from: sc0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21509a {
    /* renamed from: a */
    public static final boolean m69036a(C19781e isProbablyUtf8) {
        Intrinsics.checkNotNullParameter(isProbablyUtf8, "$this$isProbablyUtf8");
        try {
            C19781e c19781e = new C19781e();
            isProbablyUtf8.m63822j(c19781e, 0L, RangesKt.coerceAtMost(isProbablyUtf8.size(), 64L));
            for (int i11 = 0; i11 < 16; i11++) {
                if (c19781e.mo63811c1()) {
                    return true;
                }
                int iM63810c0 = c19781e.m63810c0();
                if (Character.isISOControl(iM63810c0) && !Character.isWhitespace(iM63810c0)) {
                    return false;
                }
            }
            return true;
        } catch (EOFException unused) {
            return false;
        }
    }
}
