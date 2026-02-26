package okhttp3;

import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: okhttp3.n */
/* loaded from: classes6.dex */
public final class C19724n {

    /* renamed from: a */
    public static final C19724n f58139a = new C19724n();

    /* renamed from: a */
    public static final String m63216a(String username, String password, Charset charset) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(password, "password");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return "Basic " + ByteString.INSTANCE.m63697c(username + ':' + password, charset).base64();
    }
}
