package n00;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: n00.l */
/* loaded from: classes5.dex */
public abstract class AbstractC19278l {
    /* renamed from: a */
    public static void m61929a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
