package sg0;

import android.util.Base64;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sg0.a */
/* loaded from: classes6.dex */
public final class C21544a {

    /* renamed from: a */
    public static final C21544a f63837a = new C21544a();

    /* renamed from: a */
    public final String m69152a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        byte[] bArrDecode = Base64.decode(str, 0);
        Intrinsics.checkNotNullExpressionValue(bArrDecode, "decode(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        return new String(bArrDecode, UTF_8);
    }
}
