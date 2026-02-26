package pa0;

import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pa0.c */
/* loaded from: classes6.dex */
public final class C20117c implements InterfaceC20119e {

    /* renamed from: a */
    public final String f59042a;

    public C20117c(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        this.f59042a = string;
    }

    @Override // pa0.InterfaceC20119e
    /* renamed from: a */
    public void mo64516a(Object obj, Appendable builder, boolean z11) throws IOException {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.append(this.f59042a);
    }
}
