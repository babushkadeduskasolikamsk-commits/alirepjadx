package com.aliexpress.aer.adultSettings.useCase;

import com.aliexpress.aer.adultSettings.getAdultInfoHandler.InterfaceC4574a;
import com.aliexpress.aer.adultSettings.getAdultInfoHandler.UserSettingsGetAdultInfoHandlerResponseData;
import com.aliexpress.aer.adultSettings.localStorage.InterfaceC4577a;
import com.aliexpress.aer.adultSettings.userSettingsUpdateHandler.InterfaceC4583c;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;

/* loaded from: classes4.dex */
public final class SetupAuthorizedUserAdultInfoUseCase {

    /* renamed from: a */
    public final InterfaceC4574a f16649a;

    /* renamed from: b */
    public final InterfaceC4583c f16650b;

    /* renamed from: c */
    public final InterfaceC4577a f16651c;

    /* renamed from: com.aliexpress.aer.adultSettings.useCase.SetupAuthorizedUserAdultInfoUseCase$a */
    public /* synthetic */ class C4579a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f16652a;

        static {
            int[] iArr = new int[UserSettingsGetAdultInfoHandlerResponseData.AdultStatus.values().length];
            try {
                iArr[UserSettingsGetAdultInfoHandlerResponseData.AdultStatus.ADULT_STATUS_ADULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserSettingsGetAdultInfoHandlerResponseData.AdultStatus.ADULT_STATUS_UNDERAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UserSettingsGetAdultInfoHandlerResponseData.AdultStatus.ADULT_STATUS_UNSPECIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16652a = iArr;
        }
    }

    public SetupAuthorizedUserAdultInfoUseCase(InterfaceC4574a userSettingsGetAdultInfoHandler, InterfaceC4583c userSettingsUpdateHandler, InterfaceC4577a userAdultInfoLocalStorage) {
        Intrinsics.checkNotNullParameter(userSettingsGetAdultInfoHandler, "userSettingsGetAdultInfoHandler");
        Intrinsics.checkNotNullParameter(userSettingsUpdateHandler, "userSettingsUpdateHandler");
        Intrinsics.checkNotNullParameter(userAdultInfoLocalStorage, "userAdultInfoLocalStorage");
        this.f16649a = userSettingsGetAdultInfoHandler;
        this.f16650b = userSettingsUpdateHandler;
        this.f16651c = userAdultInfoLocalStorage;
    }

    /* renamed from: e */
    public final Object m19179e(Continuation continuation) {
        Object objM58946g = AbstractC18380h.m58946g(C18527z0.m59437b(), new SetupAuthorizedUserAdultInfoUseCase$execute$2(this, null), continuation);
        return objM58946g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM58946g : Unit.INSTANCE;
    }

    /* renamed from: f */
    public final Boolean m19180f(UserSettingsGetAdultInfoHandlerResponseData.AdultStatus adultStatus) {
        int i11 = C4579a.f16652a[adultStatus.ordinal()];
        if (i11 == 1) {
            return Boolean.TRUE;
        }
        if (i11 == 2) {
            return Boolean.FALSE;
        }
        if (i11 == 3) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
