package com.p130vk.api.sdk;

import android.content.Context;
import com.p130vk.api.sdk.InterfaceC13329k;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import com.p130vk.api.sdk.p131ui.VKCaptchaActivity;
import com.p130vk.api.sdk.p131ui.VKConfirmationActivity;
import com.p130vk.api.sdk.p131ui.VKWebViewAuthActivity;
import com.p130vk.api.sdk.utils.C13373j;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.l */
/* loaded from: classes.dex */
public class C13330l implements InterfaceC13329k {

    /* renamed from: a */
    public final Context f39690a;

    public C13330l(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f39690a = context;
    }

    @Override // com.p130vk.api.sdk.InterfaceC13329k
    /* renamed from: a */
    public void mo47555a(String validationUrl, InterfaceC13329k.a cb2) {
        Unit unit;
        Intrinsics.checkNotNullParameter(validationUrl, "validationUrl");
        Intrinsics.checkNotNullParameter(cb2, "cb");
        VKWebViewAuthActivity.Companion c13359a = VKWebViewAuthActivity.INSTANCE;
        c13359a.m47739c(null);
        c13359a.m47741e(this.f39690a, validationUrl);
        C13373j.f39822a.m47793a();
        InterfaceC13329k.b bVarM47738b = c13359a.m47738b();
        if (bVarM47738b == null) {
            unit = null;
        } else {
            cb2.m47561c(bVarM47738b);
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            cb2.m47559a();
        }
        c13359a.m47739c(null);
    }

    @Override // com.p130vk.api.sdk.InterfaceC13329k
    /* renamed from: b */
    public void mo47556b(String confirmationText, InterfaceC13329k.a cb2) {
        Intrinsics.checkNotNullParameter(confirmationText, "confirmationText");
        Intrinsics.checkNotNullParameter(cb2, "cb");
        VKConfirmationActivity.Companion companion = VKConfirmationActivity.INSTANCE;
        companion.m47719c(false);
        companion.m47720d(this.f39690a, confirmationText);
        C13373j.f39822a.m47793a();
        cb2.m47561c(Boolean.valueOf(companion.m47718b()));
        companion.m47719c(false);
    }

    @Override // com.p130vk.api.sdk.InterfaceC13329k
    /* renamed from: c */
    public void mo47557c(VKApiExecutionException vKApiExecutionException, VKApiManager vKApiManager) throws VKApiExecutionException {
        InterfaceC13329k.c.m47567a(this, vKApiExecutionException, vKApiManager);
    }

    @Override // com.p130vk.api.sdk.InterfaceC13329k
    /* renamed from: d */
    public void mo47558d(String img, InterfaceC13329k.a cb2) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(cb2, "cb");
        VKCaptchaActivity.INSTANCE.m47707c(this.f39690a, img);
        C13373j.f39822a.m47793a();
        m47571e(cb2);
    }

    /* renamed from: e */
    public final void m47571e(InterfaceC13329k.a aVar) {
        VKCaptchaActivity.Companion c13357a = VKCaptchaActivity.INSTANCE;
        if (c13357a.m47706b() == null) {
            aVar.m47559a();
            return;
        }
        String strM47706b = c13357a.m47706b();
        Intrinsics.checkNotNull(strM47706b);
        aVar.m47561c(strM47706b);
    }
}
