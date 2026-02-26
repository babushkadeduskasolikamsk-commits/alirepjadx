package com.aliexpress.aer.binding.platform.unified.verifyBindedCredential;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22256a;

/* loaded from: classes4.dex */
public final class BindingVerifyAttemptRepositoryImpl implements InterfaceC22256a {

    /* renamed from: a */
    public final InterfaceC23407a f16852a;

    public BindingVerifyAttemptRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f16852a = networkClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uk.InterfaceC22256a
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19408a(java.lang.String r6, java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.binding.platform.unified.verifyBindedCredential.BindingVerifyAttemptRepositoryImpl.mo19408a(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    public final InterfaceC22256a.a.AbstractC23832a m19409b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1564453265:
                    if (str.equals("PHONE_OCCUPIED")) {
                        return new InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.e(str2);
                    }
                    break;
                case -648962167:
                    if (str.equals("ATTEMPT_LIMIT")) {
                        return new InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.C23834a(str2);
                    }
                    break;
                case -258253823:
                    if (str.equals("EMAIL_OCCUPIED")) {
                        return new InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.b(str2);
                    }
                    break;
                case 877773415:
                    if (str.equals("INCORRECT_CODE")) {
                        return new InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.c(str2);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.d(str2);
                    }
                    break;
                case 1141576252:
                    if (str.equals("SESSION_EXPIRED")) {
                        return new InterfaceC22256a.a.AbstractC23832a.AbstractC23833a.f(str2);
                    }
                    break;
            }
        }
        return new InterfaceC22256a.a.AbstractC23832a.c(str2);
    }
}
