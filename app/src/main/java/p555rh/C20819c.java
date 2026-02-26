package p555rh;

import com.aliexpress.aer.core.network.model.request.parts.Options;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: rh.c */
/* loaded from: classes.dex */
public final class C20819c {

    /* renamed from: a */
    public final Set f61583a = new LinkedHashSet();

    /* renamed from: a */
    public final Set m66668a() {
        return this.f61583a;
    }

    /* renamed from: b */
    public final void m66669b(Options options) {
        Intrinsics.checkNotNullParameter(options, "<this>");
        this.f61583a.add(options);
    }
}
