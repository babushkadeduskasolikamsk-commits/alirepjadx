package coil.util;

import java.io.IOException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.InterfaceC18443m;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19693e;
import okhttp3.InterfaceC19694f;

/* renamed from: coil.util.k */
/* loaded from: classes3.dex */
public final class C3827k implements InterfaceC19694f, Function1 {

    /* renamed from: a */
    public final InterfaceC19693e f13116a;

    /* renamed from: b */
    public final InterfaceC18443m f13117b;

    public C3827k(InterfaceC19693e interfaceC19693e, InterfaceC18443m interfaceC18443m) {
        this.f13116a = interfaceC19693e;
        this.f13117b = interfaceC18443m;
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: a */
    public void mo15947a(InterfaceC19693e interfaceC19693e, IOException iOException) {
        if (interfaceC19693e.mo62954t()) {
            return;
        }
        InterfaceC18443m interfaceC18443m = this.f13117b;
        Result.Companion companion = Result.INSTANCE;
        interfaceC18443m.resumeWith(Result.m74317constructorimpl(ResultKt.createFailure(iOException)));
    }

    @Override // okhttp3.InterfaceC19694f
    /* renamed from: b */
    public void mo15948b(InterfaceC19693e interfaceC19693e, C19687a0 c19687a0) {
        this.f13117b.resumeWith(Result.m74317constructorimpl(c19687a0));
    }

    /* renamed from: c */
    public void m16555c(Throwable th2) {
        try {
            this.f13116a.cancel();
        } catch (Throwable unused) {
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m16555c((Throwable) obj);
        return Unit.INSTANCE;
    }
}
