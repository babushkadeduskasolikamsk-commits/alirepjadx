package com.p130vk.api.sdk.chain;

import com.p130vk.api.sdk.VKApiManager;
import com.p130vk.api.sdk.exceptions.VKApiExecutionException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.vk.api.sdk.chain.d */
/* loaded from: classes5.dex */
public final class C13310d extends AbstractC13308b {

    /* renamed from: b */
    public final AbstractC13308b f39653b;

    /* renamed from: c */
    public final int f39654c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13310d(VKApiManager manager, AbstractC13308b chain, int i11) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(chain, "chain");
        this.f39653b = chain;
        this.f39654c = i11;
    }

    @Override // com.p130vk.api.sdk.chain.AbstractC13308b
    /* renamed from: a */
    public Object mo47515a(C13307a args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return m47533e(args, 0);
    }

    /* renamed from: e */
    public final Object m47533e(C13307a c13307a, int i11) throws VKApiExecutionException {
        try {
            return this.f39653b.mo47515a(c13307a);
        } catch (VKApiExecutionException e11) {
            if (e11.isInvalidCredentialsError()) {
                int i12 = this.f39654c;
                if (i12 > 0 && i11 < i12) {
                    String accessToken = e11.getAccessToken();
                    String strM47625g = m47530b().m47501g().m47625g();
                    String strM47630l = m47530b().m47501g().m47630l();
                    boolean zAreEqual = Intrinsics.areEqual(accessToken, strM47625g);
                    boolean z11 = strM47630l != null && Intrinsics.areEqual(accessToken, strM47630l);
                    if (accessToken != null && (!zAreEqual || z11)) {
                        return m47533e(c13307a, i11 + 1);
                    }
                }
                if (e11.getCode() == 3610) {
                    m47530b().m47502h();
                } else {
                    m47530b().m47502h();
                }
            }
            throw e11;
        }
    }
}
