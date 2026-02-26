package ac0;

import java.io.Closeable;
import java.io.IOException;

/* renamed from: ac0.b */
/* loaded from: classes6.dex */
public abstract class AbstractC0179b {
    /* renamed from: a */
    public static void m600a(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m601b(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH");
    }
}
