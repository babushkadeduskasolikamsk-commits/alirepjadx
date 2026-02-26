package com.aliexpress.aer.login.data.repositories;

import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;
import uk.InterfaceC22261f;

/* loaded from: classes4.dex */
public final class PasswordRecoveryVerifyCodeRepositoryImpl implements InterfaceC22261f {

    /* renamed from: a */
    public final InterfaceC23407a f19350a;

    public PasswordRecoveryVerifyCodeRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19350a = networkClient;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    private final InterfaceC22261f.b.a m22869b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -1421414571:
                    if (str.equals("INVALID_CODE")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.f(str2);
                    }
                    break;
                case -953334800:
                    if (str.equals("NOT_AER_ACCOUNT")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.g(str2);
                    }
                    break;
                case -648962167:
                    if (str.equals("ATTEMPT_LIMIT")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.C23845b(str2);
                    }
                    break;
                case 85443364:
                    if (str.equals("ACCOUNT_NOT_FOUND")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.C23844a(str2);
                    }
                    break;
                case 877773415:
                    if (str.equals("INCORRECT_CODE")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.d(str2);
                    }
                    break;
                case 896955301:
                    if (str.equals("INVALID_ACCOUNT")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.e(str2);
                    }
                    break;
                case 1141576252:
                    if (str.equals("SESSION_EXPIRED")) {
                        return new InterfaceC22261f.b.a.AbstractC23843a.i(str2);
                    }
                    break;
            }
        }
        return new InterfaceC22261f.b.a.c(str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        if (r12 == r1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0115, code lost:
    
        if (r12 == r1) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // uk.InterfaceC22261f
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo19465a(java.lang.String r8, java.lang.String r9, java.lang.String r10, com.aliexpress.aer.login.tools.dto.VerificationChannel r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.data.repositories.PasswordRecoveryVerifyCodeRepositoryImpl.mo19465a(java.lang.String, java.lang.String, java.lang.String, com.aliexpress.aer.login.tools.dto.VerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
