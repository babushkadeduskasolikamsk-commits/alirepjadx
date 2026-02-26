package com.aliexpress.aer.adultSettings.useCase;

import com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a;
import com.aliexpress.aer.adultSettings.localStorage.LocalUserAdultInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.aer.login.user.data.InterfaceC7034a;
import java.util.Calendar;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;

/* loaded from: classes4.dex */
public final class SetupUserAdultInfoOnAppStartUseCase {

    /* renamed from: a */
    public final SetupAuthorizedUserAdultInfoUseCase f16653a;

    /* renamed from: b */
    public final InterfaceC4577a f16654b;

    /* renamed from: c */
    public final InterfaceC7034a f16655c;

    public SetupUserAdultInfoOnAppStartUseCase(SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, InterfaceC4577a userAdultInfoLocalStorage, InterfaceC7034a user) {
        Intrinsics.checkNotNullParameter(setupAuthorizedUserAdultInfoUseCase, "setupAuthorizedUserAdultInfoUseCase");
        Intrinsics.checkNotNullParameter(userAdultInfoLocalStorage, "userAdultInfoLocalStorage");
        Intrinsics.checkNotNullParameter(user, "user");
        this.f16653a = setupAuthorizedUserAdultInfoUseCase;
        this.f16654b = userAdultInfoLocalStorage;
        this.f16655c = user;
    }

    /* renamed from: a */
    public final Object m19181a(Continuation continuation) {
        if (this.f16655c.mo26839a()) {
            Object objM19179e = this.f16653a.m19179e(continuation);
            return objM19179e == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19179e : Unit.INSTANCE;
        }
        m19183c();
        return Unit.INSTANCE;
    }

    /* renamed from: b */
    public final void m19182b() {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new SetupUserAdultInfoOnAppStartUseCase$executeAsync$1(this, null), 3, null);
    }

    /* renamed from: c */
    public final void m19183c() {
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        Long lM19170a = this.f16654b.mo19173a().m19170a();
        long jLongValue = timeInMillis - (lM19170a != null ? lM19170a.longValue() : 0L);
        Duration.Companion companion = Duration.INSTANCE;
        if (jLongValue <= Duration.m75667getInWholeMillisecondsimpl(DurationKt.toDuration(24L, DurationUnit.HOURS))) {
            return;
        }
        this.f16654b.mo19174b(LocalUserAdultInfo.Status.UNKNOWN);
    }

    public /* synthetic */ SetupUserAdultInfoOnAppStartUseCase(SetupAuthorizedUserAdultInfoUseCase setupAuthorizedUserAdultInfoUseCase, InterfaceC4577a interfaceC4577a, InterfaceC7034a interfaceC7034a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(setupAuthorizedUserAdultInfoUseCase, interfaceC4577a, (i11 & 4) != 0 ? C7039f.f22165a : interfaceC7034a);
    }
}
