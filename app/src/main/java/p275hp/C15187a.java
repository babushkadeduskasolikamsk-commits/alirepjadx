package p275hp;

import android.content.Context;
import com.fusion.functions.InterfaceC8684c;
import kotlin.jvm.internal.Intrinsics;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: hp.a */
/* loaded from: classes.dex */
public final class C15187a implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f44880a;

    /* renamed from: b */
    public final String f44881b;

    public C15187a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44880a = context;
        this.f44881b = "clearPreferences";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        AbstractC15190d.m52989a(this.f44880a, c18800j != null ? c18800j.m60492c() : null).edit().clear().apply();
        return null;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f44881b;
    }
}
