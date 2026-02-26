package ne0;

import com.fusion.InterfaceC8554b;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kw.C18792b;
import p400lw.C18987a;
import p400lw.InterfaceC18988b;

/* renamed from: ne0.k */
/* loaded from: classes3.dex */
public final class C19442k implements InterfaceC18988b {

    /* renamed from: a */
    public final C18987a f57053a = new C18987a();

    /* renamed from: b */
    public final C18792b f57054b = new C18792b();

    @Override // p400lw.InterfaceC18988b
    /* renamed from: a */
    public Object mo60911a(List path, InterfaceC8554b context) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f57054b.m60467b(context.mo32414e());
        return this.f57053a.m60901g(path);
    }

    /* renamed from: b */
    public final void m62355b(InterfaceC8554b context, List path, Object obj) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        this.f57053a.m60908n(context, obj, path);
        this.f57054b.m60469d();
    }
}
