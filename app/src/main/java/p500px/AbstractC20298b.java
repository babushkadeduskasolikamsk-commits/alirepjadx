package p500px;

import com.adjust.sdk.Constants;
import java.net.URLDecoder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: px.b */
/* loaded from: classes4.dex */
public abstract class AbstractC20298b {
    /* renamed from: a */
    public static final String m64981a(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return URLDecoder.decode(string, Constants.ENCODING);
    }
}
