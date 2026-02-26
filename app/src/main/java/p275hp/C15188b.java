package p275hp;

import android.content.Context;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: hp.b */
/* loaded from: classes.dex */
public final class C15188b implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f44882a;

    /* renamed from: b */
    public final String f44883b;

    public C15188b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44882a = context;
        this.f44883b = "containsPreferencesValue";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        if (c18800j2 == null) {
            return null;
        }
        return AbstractC18803m.m60500a(Boolean.valueOf(AbstractC15190d.m52989a(this.f44882a, c18800j != null ? c18800j.m60492c() : null).contains(c18800j2.m60492c())));
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f44883b;
    }
}
