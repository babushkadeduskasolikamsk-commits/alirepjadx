package com.yandex.pay.domain.usecases;

import android.content.Context;
import com.yandex.pay.domain.usecases.UpgradeAndSavePersonalizationTokenUseCase;
import dagger.internal.C13998d;
import dagger.internal.InterfaceC14000f;

/* renamed from: com.yandex.pay.domain.usecases.f */
/* loaded from: classes4.dex */
public final class C13747f implements UpgradeAndSavePersonalizationTokenUseCase.InterfaceC13741a {

    /* renamed from: a */
    public final C13746e f41007a;

    public C13747f(C13746e c13746e) {
        this.f41007a = c13746e;
    }

    /* renamed from: b */
    public static InterfaceC14000f m48898b(C13746e c13746e) {
        return C13998d.m49562a(new C13747f(c13746e));
    }

    @Override // com.yandex.pay.domain.usecases.UpgradeAndSavePersonalizationTokenUseCase.InterfaceC13741a
    /* renamed from: a */
    public UpgradeAndSavePersonalizationTokenUseCase mo48885a(Context context) {
        return this.f41007a.m48897b(context);
    }
}
