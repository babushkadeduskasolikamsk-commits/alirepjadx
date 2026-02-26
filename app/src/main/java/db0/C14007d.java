package db0;

import bb0.InterfaceC3343b;
import qb0.InterfaceC20442a;

/* renamed from: db0.d */
/* loaded from: classes3.dex */
public class C14007d implements InterfaceC3343b {

    /* renamed from: a */
    public InterfaceC20442a f41513a;

    public C14007d(InterfaceC20442a interfaceC20442a) {
        this.f41513a = interfaceC20442a;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0086  */
    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String mo15107b(ab0.C0172a r9) {
        /*
            r8 = this;
            mtopsdk.mtop.domain.MtopRequest r0 = r9.f430b
            r1 = 0
            qb0.a r2 = r8.f41513a     // Catch: java.lang.Throwable -> L5e
            java.util.Map r2 = r2.mo65390a(r9)     // Catch: java.lang.Throwable -> L5e
            if (r2 != 0) goto L1f
            mtopsdk.mtop.domain.MtopResponse r1 = new mtopsdk.mtop.domain.MtopResponse     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = r0.getApiName()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r4 = r0.getVersion()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r5 = "ANDROID_SYS_INIT_MTOP_ISIGN_ERROR"
            java.lang.String r6 = "初始化Mtop签名类ISign失败"
            r1.<init>(r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L1d
            goto L7c
        L1d:
            r1 = move-exception
            goto L62
        L1f:
            java.lang.String r3 = "sign"
            java.lang.Object r3 = r2.get(r3)     // Catch: java.lang.Throwable -> L1d
            if (r3 != 0) goto L7c
            java.lang.String r1 = "SG_ERROR_CODE"
            java.lang.Object r1 = r2.get(r1)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L1d
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1d
            r4 = 48
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r4 = "ANDROID_SYS_GENERATE_MTOP_SIGN_ERROR"
            r3.append(r4)     // Catch: java.lang.Throwable -> L1d
            if (r1 == 0) goto L4a
            java.lang.String r4 = "("
            r3.append(r4)     // Catch: java.lang.Throwable -> L1d
            r3.append(r1)     // Catch: java.lang.Throwable -> L1d
            java.lang.String r1 = ")"
            r3.append(r1)     // Catch: java.lang.Throwable -> L1d
        L4a:
            mtopsdk.mtop.domain.MtopResponse r1 = new mtopsdk.mtop.domain.MtopResponse     // Catch: java.lang.Throwable -> L1d
            java.lang.String r4 = r0.getApiName()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r5 = r0.getVersion()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L1d
            java.lang.String r6 = "生成Mtop签名sign失败"
            r1.<init>(r4, r5, r3, r6)     // Catch: java.lang.Throwable -> L1d
            goto L7c
        L5e:
            r2 = move-exception
            r7 = r2
            r2 = r1
            r1 = r7
        L62:
            java.lang.String r3 = r9.f436h
            java.lang.String r4 = "[deBefore]execute ProtocolParamBuilder buildParams error."
            java.lang.String r5 = "mtopsdk.ProtocolParamBuilderBeforeFilter"
            mtopsdk.common.util.TBSdkLog.m61548f(r5, r3, r4, r1)
            mtopsdk.mtop.domain.MtopResponse r1 = new mtopsdk.mtop.domain.MtopResponse
            java.lang.String r3 = r0.getApiName()
            java.lang.String r0 = r0.getVersion()
            java.lang.String r4 = "ANDROID_SYS_BUILD_PROTOCOL_PARAMS_ERROR"
            java.lang.String r5 = "组装MTOP协议参数错误"
            r1.<init>(r3, r0, r4, r5)
        L7c:
            if (r1 == 0) goto L86
            r9.f431c = r1
            hb0.AbstractC15092a.m52687b(r9)
            java.lang.String r9 = "STOP"
            return r9
        L86:
            r9.f437i = r2
            java.lang.String r9 = "CONTINUE"
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: db0.C14007d.mo15107b(ab0.a):java.lang.String");
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.ProtocolParamBuilderBeforeFilter";
    }
}
