package p500px;

import com.adjust.sdk.Constants;
import java.net.URLEncoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: px.d */
/* loaded from: classes.dex */
public abstract class AbstractC20300d {
    /* renamed from: a */
    public static final String m64983a(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return URLEncoder.encode(string, Constants.ENCODING);
    }
}
