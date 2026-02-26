package com.aliexpress.aer.tokenInfo.memory;

import com.aliexpress.aer.tokenInfo.AerTokenData;

/* renamed from: com.aliexpress.aer.tokenInfo.memory.q */
/* loaded from: classes.dex */
public interface InterfaceC7491q {

    /* renamed from: com.aliexpress.aer.tokenInfo.memory.q$a */
    /* loaded from: classes4.dex */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ void m28440a(InterfaceC7491q interfaceC7491q, AerTokenData aerTokenData, boolean z11, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTokens");
            }
            if ((i11 & 2) != 0) {
                z11 = true;
            }
            interfaceC7491q.mo28423a(aerTokenData, z11);
        }
    }

    /* renamed from: a */
    void mo28423a(AerTokenData aerTokenData, boolean z11);
}
