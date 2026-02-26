package hk;

import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.login.data.repositories.PasswordRecoveryVerifyCodeRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl;
import uk.InterfaceC22261f;

/* renamed from: hk.m */
/* loaded from: classes4.dex */
public final class C15163m {

    /* renamed from: a */
    public static final C15163m f44855a = new C15163m();

    /* renamed from: a */
    public final InterfaceC22261f m52966a() {
        return new PasswordRecoveryVerifyCodeRepositoryImpl(C4603d.f16735t.m19293p());
    }

    /* renamed from: b */
    public final InterfaceC5769n m52967b() {
        return new VerificationResendCodeRepositoryImpl(C4603d.f16735t.m19293p());
    }
}
