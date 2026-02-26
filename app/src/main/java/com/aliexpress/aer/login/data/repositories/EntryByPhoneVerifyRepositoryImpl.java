package com.aliexpress.aer.login.data.repositories;

import com.aliexpress.aer.login.data.repositories.InterfaceC5697o;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class EntryByPhoneVerifyRepositoryImpl implements InterfaceC5697o {

    /* renamed from: a */
    public final InterfaceC23407a f19336a;

    public EntryByPhoneVerifyRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19336a = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0070, code lost:
    
        if (r12 == r1) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x010a, code lost:
    
        if (r12 == r1) goto L66;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.data.repositories.InterfaceC5697o
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo22838a(java.lang.String r10, com.aliexpress.aer.login.data.models.ConfirmCodeParams r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.EntryByPhoneVerifyRepositoryImpl.mo22838a(java.lang.String, com.aliexpress.aer.login.data.models.ConfirmCodeParams, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    public final InterfaceC5697o.a.AbstractC23597a m22839b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1421414571:
                    if (str.equals("INVALID_CODE")) {
                        return new InterfaceC5697o.a.AbstractC23597a.AbstractC23598a.d(str2);
                    }
                    break;
                case -639121434:
                    if (str.equals("FLOW_STATE_EXPIRED")) {
                        return new InterfaceC5697o.a.AbstractC23597a.AbstractC23598a.C23599a(str2);
                    }
                    break;
                case 877773415:
                    if (str.equals("INCORRECT_CODE")) {
                        return new InterfaceC5697o.a.AbstractC23597a.AbstractC23598a.b(str2);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC5697o.a.AbstractC23597a.AbstractC23598a.c(str2);
                    }
                    break;
                case 1141576252:
                    if (str.equals("SESSION_EXPIRED")) {
                        return new InterfaceC5697o.a.AbstractC23597a.AbstractC23598a.e(str2);
                    }
                    break;
            }
        }
        return new InterfaceC5697o.a.AbstractC23597a.c(str2);
    }
}
