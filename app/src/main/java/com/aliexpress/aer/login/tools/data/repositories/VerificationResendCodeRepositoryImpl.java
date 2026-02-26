package com.aliexpress.aer.login.tools.data.repositories;

import com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n;
import kotlin.jvm.internal.Intrinsics;
import p815zg.InterfaceC23407a;

/* loaded from: classes4.dex */
public final class VerificationResendCodeRepositoryImpl implements InterfaceC5769n {

    /* renamed from: a */
    public final InterfaceC23407a f19777a;

    public VerificationResendCodeRepositoryImpl(InterfaceC23407a networkClient) {
        Intrinsics.checkNotNullParameter(networkClient, "networkClient");
        this.f19777a = networkClient;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r10 == r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ea, code lost:
    
        if (r10 == r1) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.aliexpress.aer.login.tools.data.repositories.InterfaceC5769n
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object mo23234a(java.lang.String r8, com.aliexpress.aer.login.tools.dto.VerificationChannel r9, kotlin.coroutines.Continuation r10) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.login.tools.data.repositories.VerificationResendCodeRepositoryImpl.mo23234a(java.lang.String, com.aliexpress.aer.login.tools.dto.VerificationChannel, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* renamed from: b */
    public final InterfaceC5769n.a.AbstractC23640a m23235b(String str, String str2) {
        if (str != null) {
            switch (str.hashCode()) {
                case -648962167:
                    if (str.equals("ATTEMPT_LIMIT")) {
                        return new InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.C23642a(str2);
                    }
                    break;
                case 101553859:
                    if (str.equals("TOO_MANY_RESENDS")) {
                        return new InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.e(str2);
                    }
                    break;
                case 330102529:
                    if (str.equals("CODE_ALREADY_VERIFIED")) {
                        return new InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.b(str2);
                    }
                    break;
                case 926662004:
                    if (str.equals("RESEND_TOO_EARLY")) {
                        return new InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.d(str2);
                    }
                    break;
                case 1023286998:
                    if (str.equals("NOT_FOUND")) {
                        return new InterfaceC5769n.a.AbstractC23640a.AbstractC23641a.c(str2);
                    }
                    break;
            }
        }
        return new InterfaceC5769n.a.AbstractC23640a.c(str2);
    }
}
