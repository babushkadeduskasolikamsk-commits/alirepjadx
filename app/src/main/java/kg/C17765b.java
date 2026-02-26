package kg;

import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: kg.b */
/* loaded from: classes4.dex */
public final class C17765b implements InterfaceC8684c {

    /* renamed from: a */
    public final String f52754a;

    /* renamed from: b */
    public final String f52755b;

    public C17765b(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        this.f52754a = screenName;
        this.f52755b = "title_for_built_in_navbar";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        return new C18800j(this.f52754a);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f52755b;
    }
}
