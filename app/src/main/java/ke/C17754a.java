package ke;

import al.InterfaceC0248a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import uk.InterfaceC22261f;

/* renamed from: ke.a */
/* loaded from: classes4.dex */
public final class C17754a implements InterfaceC0248a {

    /* renamed from: a */
    public final InterfaceC22261f f52638a;

    /* renamed from: b */
    public final InterfaceC22261f f52639b;

    public C17754a(InterfaceC22261f oldVerifyCodeRepository, InterfaceC22261f newVerifyCodeRepository) {
        Intrinsics.checkNotNullParameter(oldVerifyCodeRepository, "oldVerifyCodeRepository");
        Intrinsics.checkNotNullParameter(newVerifyCodeRepository, "newVerifyCodeRepository");
        this.f52638a = oldVerifyCodeRepository;
        this.f52639b = newVerifyCodeRepository;
    }

    @Override // al.InterfaceC0248a
    /* renamed from: a */
    public Object mo795a(boolean z11, String str, String str2, Continuation continuation) {
        return z11 ? InterfaceC22261f.a.m70916a(this.f52638a, str, str2, null, null, continuation, 12, null) : InterfaceC22261f.a.m70916a(this.f52639b, str, str2, null, null, continuation, 12, null);
    }
}
