package ga0;

import io.michaelrocks.libphonenumber.android.InterfaceC16842b;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: ga0.a */
/* loaded from: classes6.dex */
public final class C14805a implements InterfaceC16842b {

    /* renamed from: a */
    public static final Logger f43790a = Logger.getLogger(C14805a.class.getName());

    @Override // io.michaelrocks.libphonenumber.android.InterfaceC16842b
    /* renamed from: a */
    public InputStream mo52007a(String str) {
        InputStream resourceAsStream = C14805a.class.getResourceAsStream(str);
        if (resourceAsStream == null) {
            f43790a.log(Level.WARNING, String.format("File %s not found", str));
        }
        return resourceAsStream;
    }
}
