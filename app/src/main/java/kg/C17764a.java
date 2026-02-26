package kg;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18793c;
import kw.InterfaceC18801k;

/* renamed from: kg.a */
/* loaded from: classes.dex */
public final class C17764a implements InterfaceC8684c {

    /* renamed from: a */
    public final boolean f52752a;

    /* renamed from: b */
    public final String f52753b = "is_modal_built_in_navbar";

    public C17764a(boolean z11) {
        this.f52752a = z11;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return new C18793c(this.f52752a);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f52753b;
    }
}
