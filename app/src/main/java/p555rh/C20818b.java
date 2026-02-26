package p555rh;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rh.b */
/* loaded from: classes.dex */
public final class C20818b {

    /* renamed from: a */
    public final LinkedHashSet f61582a = new LinkedHashSet();

    /* renamed from: a */
    public final Set m66666a() {
        return this.f61582a;
    }

    /* renamed from: b */
    public final void m66667b(AerInterceptor aerInterceptor) {
        Intrinsics.checkNotNullParameter(aerInterceptor, "<this>");
        this.f61582a.add(aerInterceptor);
    }
}
