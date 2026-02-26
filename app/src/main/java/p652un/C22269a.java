package p652un;

import com.aliexpress.aer.core.security.C5271a;
import com.aliexpress.aer.tokenInfo.cache.C7473a;
import com.aliexpress.aer.tokenInfo.cache.PullAerTokensFromCache;
import com.aliexpress.aer.tokenInfo.cache.SaveAerTokenDataUseCase;
import com.aliexpress.aer.tokenInfo.memory.InterfaceC7476b;
import com.aliexpress.aer.tokenInfo.refresh.RefreshAerTokensUseCase;
import com.aliexpress.aer.tokenInfo.refresh.repositories.ConfirmAerRefreshTokenRepositoryImpl;
import com.aliexpress.aer.tokenInfo.refresh.repositories.InitAerRefreshTokenRepositoryImpl;
import com.aliexpress.aer.tokenInfo.refresh.repositories.InterfaceC7497a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: un.a */
/* loaded from: classes.dex */
public final class C22269a {

    /* renamed from: a */
    public static final C22269a f66101a = new C22269a();

    /* renamed from: b */
    public static final SaveAerTokenDataUseCase f66102b = new SaveAerTokenDataUseCase(C5271a.m21475b());

    /* renamed from: c */
    public static InterfaceC7497a f66103c;

    /* renamed from: d */
    public static InterfaceC7476b f66104d;

    /* renamed from: a */
    public final PullAerTokensFromCache m70923a() {
        return new PullAerTokensFromCache(C5271a.m21475b());
    }

    /* renamed from: b */
    public final RefreshAerTokensUseCase m70924b() {
        InterfaceC7497a interfaceC7497a = f66103c;
        InterfaceC7476b interfaceC7476b = null;
        if (interfaceC7497a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshAerTokenNetworkRepository");
            interfaceC7497a = null;
        }
        InitAerRefreshTokenRepositoryImpl initAerRefreshTokenRepositoryImpl = new InitAerRefreshTokenRepositoryImpl(interfaceC7497a);
        InterfaceC7497a interfaceC7497a2 = f66103c;
        if (interfaceC7497a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("refreshAerTokenNetworkRepository");
            interfaceC7497a2 = null;
        }
        ConfirmAerRefreshTokenRepositoryImpl confirmAerRefreshTokenRepositoryImpl = new ConfirmAerRefreshTokenRepositoryImpl(interfaceC7497a2);
        InterfaceC7476b interfaceC7476b2 = f66104d;
        if (interfaceC7476b2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("analytics");
        } else {
            interfaceC7476b = interfaceC7476b2;
        }
        return new RefreshAerTokensUseCase(initAerRefreshTokenRepositoryImpl, confirmAerRefreshTokenRepositoryImpl, interfaceC7476b);
    }

    /* renamed from: c */
    public final void m70925c(InterfaceC7497a refreshAerTokenNetworkRepository, InterfaceC7476b analytics) {
        Intrinsics.checkNotNullParameter(refreshAerTokenNetworkRepository, "refreshAerTokenNetworkRepository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        f66103c = refreshAerTokenNetworkRepository;
        f66104d = analytics;
    }

    /* renamed from: d */
    public final InterfaceC7476b m70926d() {
        InterfaceC7476b interfaceC7476b = f66104d;
        if (interfaceC7476b != null) {
            return interfaceC7476b;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analytics");
        return null;
    }

    /* renamed from: e */
    public final C7473a m70927e() {
        return new C7473a(C5271a.m21475b());
    }

    /* renamed from: f */
    public final SaveAerTokenDataUseCase m70928f() {
        return f66102b;
    }
}
