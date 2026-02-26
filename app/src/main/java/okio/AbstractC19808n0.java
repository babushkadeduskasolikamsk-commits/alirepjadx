package okio;

import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: okio.n0 */
/* loaded from: classes3.dex */
public abstract class AbstractC19808n0 {
    /* renamed from: a */
    public static final byte[] m63986a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        return bytes;
    }

    /* renamed from: b */
    public static final ReentrantLock m63987b() {
        return new ReentrantLock();
    }

    /* renamed from: c */
    public static final String m63988c(byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return new String(bArr, Charsets.UTF_8);
    }
}
