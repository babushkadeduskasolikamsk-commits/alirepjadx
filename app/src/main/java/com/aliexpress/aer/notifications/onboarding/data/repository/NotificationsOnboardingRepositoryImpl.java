package com.aliexpress.aer.notifications.onboarding.data.repository;

import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.notifications.onboarding.data.model.AgreementInfo;
import com.aliexpress.aer.notifications.onboarding.data.request.NewSaveAgreementRequest;
import com.aliexpress.aer.notifications.onboarding.data.request.SaveAgreementRequest;
import com.aliexpress.aer.notifications.onboarding.domain.model.NotificationsOnboardingInfo;
import fm.InterfaceC14511a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;

/* loaded from: classes4.dex */
public final class NotificationsOnboardingRepositoryImpl implements InterfaceC14511a {

    /* renamed from: b */
    public final ClientCompat f22456b;

    public NotificationsOnboardingRepositoryImpl(ClientCompat client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.f22456b = client;
    }

    @Override // fm.InterfaceC14511a
    /* renamed from: a */
    public Object mo27204a(boolean z11, Continuation continuation) {
        if (C17759a.m57865t0()) {
            Object objM19228g = this.f22456b.m19228g(new NewSaveAgreementRequest(z11), continuation);
            return objM19228g == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19228g : Unit.INSTANCE;
        }
        Object objM19231j = this.f22456b.m19231j(new SaveAgreementRequest(z11, null, 2, 0 == true ? 1 : 0), continuation);
        return objM19231j == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM19231j : Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0050, code lost:
    
        if (r7 == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b9, code lost:
    
        if (r7 == r1) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [ed.a, kotlin.jvm.internal.DefaultConstructorMarker] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r5v12 */
    @Override // fm.InterfaceC14511a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo27205b(kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.notifications.onboarding.data.repository.NotificationsOnboardingRepositoryImpl.mo27205b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: c */
    public final NotificationsOnboardingInfo m27206c(AgreementInfo agreementInfo) {
        return new NotificationsOnboardingInfo(agreementInfo.getTitle(), agreementInfo.getSubtitle(), agreementInfo.getImage(), agreementInfo.getCheckboxTitle(), agreementInfo.getNextButtonTitle());
    }
}
