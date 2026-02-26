package p275hp;

import android.content.Context;
import android.content.SharedPreferences;
import com.fusion.functions.InterfaceC8684c;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18803m;
import kw.C18800j;
import kw.InterfaceC18801k;

/* renamed from: hp.c */
/* loaded from: classes.dex */
public final class C15189c implements InterfaceC8684c {

    /* renamed from: a */
    public final Context f44884a;

    /* renamed from: b */
    public final String f44885b;

    public C15189c(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f44884a = context;
        this.f44885b = "getPreferencesValue";
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18800j c18800j = interfaceC18801kM32886e instanceof C18800j ? (C18800j) interfaceC18801kM32886e : null;
        InterfaceC18801k interfaceC18801kM32886e2 = args.m32886e(1);
        C18800j c18800j2 = interfaceC18801kM32886e2 instanceof C18800j ? (C18800j) interfaceC18801kM32886e2 : null;
        if (c18800j2 == null) {
            return null;
        }
        String strM60492c = c18800j2.m60492c();
        SharedPreferences sharedPreferencesM52989a = AbstractC15190d.m52989a(this.f44884a, c18800j != null ? c18800j.m60492c() : null);
        try {
            Result.Companion companion = Result.INSTANCE;
            Object obj = sharedPreferencesM52989a.getAll().get(strM60492c);
            objM74317constructorimpl = Result.m74317constructorimpl(obj != null ? AbstractC18803m.m60500a(obj) : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return (InterfaceC18801k) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f44885b;
    }
}
