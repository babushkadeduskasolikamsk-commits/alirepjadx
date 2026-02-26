package androidx.datastore.preferences.protobuf;

import java.nio.Buffer;

/* renamed from: androidx.datastore.preferences.protobuf.y */
/* loaded from: classes3.dex */
public abstract class AbstractC1937y {
    /* renamed from: a */
    public static void m9095a(Buffer buffer, int i11) {
        buffer.limit(i11);
    }

    /* renamed from: b */
    public static void m9096b(Buffer buffer) {
        buffer.mark();
    }

    /* renamed from: c */
    public static void m9097c(Buffer buffer, int i11) {
        buffer.position(i11);
    }

    /* renamed from: d */
    public static void m9098d(Buffer buffer) {
        buffer.reset();
    }
}
