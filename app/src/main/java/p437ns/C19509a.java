package p437ns;

import com.aliexpress.service.utils.AbstractC8190i;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ns.a */
/* loaded from: classes.dex */
public final class C19509a {

    /* renamed from: a */
    public static final C19509a f57342a = new C19509a();

    /* renamed from: a */
    public final void m62528a(String tag, String message) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        AbstractC8190i.m30863a("Launcher:" + tag, message, new Object[0]);
    }
}
