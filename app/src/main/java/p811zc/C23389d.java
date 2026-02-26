package p811zc;

import android.content.Context;
import com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerImpl;
import com.aliexpress.aer.adultSettings.localStorage.C4578b;
import com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a;
import com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase;
import com.aliexpress.aer.adultSettings.useCase.SetupUserAdultInfoOnAppStartUseCase;
import com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.UserSettingsUpdateHandlerImpl;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p461oh.C19668d;
import p815zg.InterfaceC23407a;

/* renamed from: zc.d */
/* loaded from: classes.dex */
public final class C23389d {

    /* renamed from: a */
    public static final C23389d f69684a = new C23389d();

    /* renamed from: b */
    public static final Lazy f69685b = LazyKt.lazy(new Function0() { // from class: zc.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C23389d.m74019g();
        }
    });

    /* renamed from: c */
    public static final Lazy f69686c = LazyKt.lazy(new Function0() { // from class: zc.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C23389d.m74021l();
        }
    });

    /* renamed from: d */
    public static final Lazy f69687d = LazyKt.lazy(new Function0() { // from class: zc.c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C23389d.m74020k();
        }
    });

    /* renamed from: g */
    public static final InterfaceC23407a m74019g() {
        return C19668d.f57656a.m62792c();
    }

    /* renamed from: k */
    public static final SetupAuthorizedUserAdultInfoUseCase m74020k() {
        C23389d c23389d = f69684a;
        return new SetupAuthorizedUserAdultInfoUseCase(new UserSettingsGetAdultInfoHandlerImpl(c23389d.m74022d()), new UserSettingsUpdateHandlerImpl(c23389d.m74022d()), c23389d.m74024f());
    }

    /* renamed from: l */
    public static final C4578b m74021l() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        return new C4578b(contextM30717b);
    }

    /* renamed from: d */
    public final InterfaceC23407a m74022d() {
        return (InterfaceC23407a) f69685b.getValue();
    }

    /* renamed from: e */
    public final SetupAuthorizedUserAdultInfoUseCase m74023e() {
        return (SetupAuthorizedUserAdultInfoUseCase) f69687d.getValue();
    }

    /* renamed from: f */
    public final InterfaceC4577a m74024f() {
        return (InterfaceC4577a) f69686c.getValue();
    }

    /* renamed from: h */
    public final SetupUserAdultInfoOnAppStartUseCase m74025h() {
        return new SetupUserAdultInfoOnAppStartUseCase(m74023e(), m74024f(), null, 4, null);
    }

    /* renamed from: i */
    public final SetupAuthorizedUserAdultInfoUseCase m74026i() {
        return m74023e();
    }

    /* renamed from: j */
    public final InterfaceC4577a m74027j() {
        return m74024f();
    }
}
