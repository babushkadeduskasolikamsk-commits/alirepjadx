package p275hp;

import android.content.Context;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: hp.f */
/* loaded from: classes.dex */
public final class C15192f implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f44888a;

    /* renamed from: b */
    public final String f44889b;

    public C15192f(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44888a = context;
        this.f44889b = "setPreferencesValue";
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
        InterfaceC18801k interfaceC18801kM32886e3 = args.m32886e(2);
        AbstractC15190d.m52989a(this.f44888a, c18800j != null ? c18800j.m60492c() : null).edit().putString(c18800j2.m60492c(), AbstractC18807q.m60513h(interfaceC18801kM32886e3 != null ? interfaceC18801kM32886e3.mo60471b() : null)).apply();
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f44889b;
    }
}
