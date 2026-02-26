package com.aliexpress.aer.login.tools;

import android.content.Context;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.aer.login.tools.data.repositories.C5765j;
import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5759d;
import com.aliexpress.aer.login.tools.data.repositories.LoginConfigRepositoryImpl;
import com.aliexpress.aer.login.tools.data.repositories.LogoutRepositoryImpl;
import com.aliexpress.aer.login.tools.usecase.C5786a;
import com.aliexpress.aer.login.tools.usecase.C5787b;
import com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase;
import com.aliexpress.aer.login.tools.usecase.LogoutUseCase;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.jvm.internal.Intrinsics;
import p367kl.C17799b;
import p811zc.C23389d;

/* renamed from: com.aliexpress.aer.login.tools.d */
/* loaded from: classes.dex */
public final class C5753d {

    /* renamed from: a */
    public static final C5753d f19763a = new C5753d();

    /* renamed from: a */
    public static final AntiAttackEventHandlerImpl m23199a() {
        return new AntiAttackEventHandlerImpl(m23202d());
    }

    /* renamed from: b */
    public static final ClearLocalUserDataUseCase m23200b() {
        return new ClearLocalUserDataUseCase();
    }

    /* renamed from: c */
    public static final InterfaceC5759d m23201c() {
        return new LoginConfigRepositoryImpl(C4603d.f16735t.m19293p());
    }

    /* renamed from: d */
    public static final LogoutUseCase m23202d() {
        return new LogoutUseCase(m23200b(), C4855e.f17346a.m20250g(), new LogoutRepositoryImpl(), C23389d.f69684a.m74027j());
    }

    /* renamed from: f */
    public static final AuthorizationEventHandlerImpl m23203f() {
        return new AuthorizationEventHandlerImpl(m23202d(), m23200b(), C4855e.f17346a.m20250g());
    }

    /* renamed from: h */
    public static final C5777h m23204h() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return new C5777h(contextM30717b);
    }

    /* renamed from: e */
    public final C5786a m23205e() {
        return new C5786a(new C17799b(), new C5765j());
    }

    /* renamed from: g */
    public final C5787b m23206g() {
        return new C5787b(new C17799b(), new C5765j());
    }
}
