package p275hp;

import android.content.Context;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: hp.e */
/* loaded from: classes.dex */
public final class C15191e implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f44886a;

    /* renamed from: b */
    public final String f44887b;

    public C15191e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44886a = context;
        this.f44887b = "removePreferencesValue";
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
        AbstractC15190d.m52989a(this.f44886a, c18800j != null ? c18800j.m60492c() : null).edit().remove(c18800j2.m60492c()).apply();
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f44887b;
    }
}
