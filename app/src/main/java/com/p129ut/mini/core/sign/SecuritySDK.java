package com.p129ut.mini.core.sign;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Map;
import p326j9.AbstractC17461k;

/* loaded from: classes.dex */
class SecuritySDK {
    private static final String TAG = "SecuritySDK";
    private String mAppkey;
    private String mAuthcode;
    private Object s_securityGuardManagerObj = null;
    private Object s_secureSignatureCompObj = null;
    private Class s_securityGuardParamContextClz = null;
    private Field s_securityGuardParamContext_appKey = null;
    private Field s_securityGuardParamContext_paramMap = null;
    private Field s_securityGuardParamContext_requestType = null;
    private Method s_signRequestMethod = null;
    private int s_secureIndex = 3;
    private boolean isInitSecurityCheck = false;

    public SecuritySDK(String str, String str2) {
        this.mAppkey = str;
        this.mAuthcode = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0051 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private synchronized void initSecurityCheck() {
        /*
            r9 = this;
            monitor-enter(r9)
            boolean r0 = r9.isInitSecurityCheck     // Catch: java.lang.Throwable -> L95
            if (r0 == 0) goto L7
            monitor-exit(r9)
            return
        L7:
            r0 = 2
            r1 = 0
            r2 = 1
            r3 = 0
            java.lang.Class<com.alibaba.wireless.security.open.SecurityGuardManager> r4 = com.alibaba.wireless.security.open.SecurityGuardManager.class
            int r5 = com.alibaba.wireless.security.open.SecurityGuardManager.f16512i     // Catch: java.lang.Throwable -> L3e
            java.lang.String r5 = "getInstance"
            java.lang.Class[] r6 = new java.lang.Class[r2]     // Catch: java.lang.Throwable -> L3c
            java.lang.Class<android.content.Context> r7 = android.content.Context.class
            r6[r1] = r7     // Catch: java.lang.Throwable -> L3c
            java.lang.reflect.Method r5 = r4.getMethod(r5, r6)     // Catch: java.lang.Throwable -> L3c
            y8.d r6 = p773y8.C23156d.m73331o()     // Catch: java.lang.Throwable -> L3c
            android.content.Context r6 = r6.m73373k()     // Catch: java.lang.Throwable -> L3c
            java.lang.Object[] r7 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L3c
            r7[r1] = r6     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r5 = r5.invoke(r3, r7)     // Catch: java.lang.Throwable -> L3c
            r9.s_securityGuardManagerObj = r5     // Catch: java.lang.Throwable -> L3c
            java.lang.String r5 = "getSecureSignatureComp"
            java.lang.reflect.Method r5 = r4.getMethod(r5, r3)     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r6 = r9.s_securityGuardManagerObj     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r3 = r5.invoke(r6, r3)     // Catch: java.lang.Throwable -> L3c
            r9.s_secureSignatureCompObj = r3     // Catch: java.lang.Throwable -> L3c
            goto L4f
        L3c:
            r3 = move-exception
            goto L42
        L3e:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
        L42:
            java.lang.String r5 = "SecuritySDK"
            java.lang.Object[] r6 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L95
            java.lang.String r7 = "initSecurityCheck"
            r6[r1] = r7     // Catch: java.lang.Throwable -> L95
            r6[r2] = r3     // Catch: java.lang.Throwable -> L95
            p326j9.AbstractC17461k.m57063t(r5, r6)     // Catch: java.lang.Throwable -> L95
        L4f:
            if (r4 == 0) goto L97
            java.lang.Class<com.alibaba.wireless.security.open.SecurityGuardParamContext> r3 = com.alibaba.wireless.security.open.SecurityGuardParamContext.class
            r9.s_securityGuardParamContextClz = r3     // Catch: java.lang.Throwable -> L86
            java.lang.String r4 = "appKey"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L86
            r9.s_securityGuardParamContext_appKey = r3     // Catch: java.lang.Throwable -> L86
            java.lang.Class r3 = r9.s_securityGuardParamContextClz     // Catch: java.lang.Throwable -> L86
            java.lang.String r4 = "paramMap"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L86
            r9.s_securityGuardParamContext_paramMap = r3     // Catch: java.lang.Throwable -> L86
            java.lang.Class r3 = r9.s_securityGuardParamContextClz     // Catch: java.lang.Throwable -> L86
            java.lang.String r4 = "requestType"
            java.lang.reflect.Field r3 = r3.getDeclaredField(r4)     // Catch: java.lang.Throwable -> L86
            r9.s_securityGuardParamContext_requestType = r3     // Catch: java.lang.Throwable -> L86
            java.lang.Class<com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent> r3 = com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent.class
            java.lang.String r4 = "signRequest"
            java.lang.Class r5 = r9.s_securityGuardParamContextClz     // Catch: java.lang.Throwable -> L86
            java.lang.Class[] r6 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L86
            r6[r1] = r5     // Catch: java.lang.Throwable -> L86
            java.lang.Class<java.lang.String> r5 = java.lang.String.class
            r6[r2] = r5     // Catch: java.lang.Throwable -> L86
            java.lang.reflect.Method r3 = r3.getMethod(r4, r6)     // Catch: java.lang.Throwable -> L86
            r9.s_signRequestMethod = r3     // Catch: java.lang.Throwable -> L86
            goto L97
        L86:
            r3 = move-exception
            java.lang.String r4 = "SecuritySDK"
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L95
            java.lang.String r5 = "initSecurityCheck"
            r0[r1] = r5     // Catch: java.lang.Throwable -> L95
            r0[r2] = r3     // Catch: java.lang.Throwable -> L95
            p326j9.AbstractC17461k.m57063t(r4, r0)     // Catch: java.lang.Throwable -> L95
            goto L97
        L95:
            r0 = move-exception
            goto L9b
        L97:
            r9.isInitSecurityCheck = r2     // Catch: java.lang.Throwable -> L95
            monitor-exit(r9)
            return
        L9b:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L95
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p129ut.mini.core.sign.SecuritySDK.initSecurityCheck():void");
    }

    public String getSign(String str) throws IllegalAccessException, InstantiationException, IllegalArgumentException {
        Class cls;
        AbstractC17461k.m57049f(TAG, "toBeSignedStr", str);
        if (!this.isInitSecurityCheck) {
            initSecurityCheck();
        }
        String str2 = null;
        if (this.mAppkey == null) {
            AbstractC17461k.m57049f(TAG, "There is no appkey,please check it!");
            return null;
        }
        if (str == null) {
            return null;
        }
        Object obj = this.s_securityGuardManagerObj;
        if (obj == null || (cls = this.s_securityGuardParamContextClz) == null || this.s_securityGuardParamContext_appKey == null || this.s_securityGuardParamContext_paramMap == null || this.s_securityGuardParamContext_requestType == null || this.s_signRequestMethod == null || this.s_secureSignatureCompObj == null) {
            AbstractC17461k.m57063t(TAG, "UTSecurityThridRequestAuthentication.getSign s_securityGuardManagerObj", obj, "s_securityGuardParamContextClz", this.s_securityGuardParamContextClz, "s_securityGuardParamContext_appKey", this.s_securityGuardParamContext_appKey, "s_securityGuardParamContext_paramMap", this.s_securityGuardParamContext_paramMap, "s_securityGuardParamContext_requestType", this.s_securityGuardParamContext_requestType, "s_signRequestMethod", this.s_signRequestMethod);
        } else {
            try {
                Object objNewInstance = cls.newInstance();
                this.s_securityGuardParamContext_appKey.set(objNewInstance, this.mAppkey);
                ((Map) this.s_securityGuardParamContext_paramMap.get(objNewInstance)).put("INPUT", str);
                this.s_securityGuardParamContext_requestType.set(objNewInstance, Integer.valueOf(this.s_secureIndex));
                str2 = (String) this.s_signRequestMethod.invoke(this.s_secureSignatureCompObj, objNewInstance, this.mAuthcode);
            } catch (Exception e11) {
                AbstractC17461k.m57051h(TAG, e11, new Object[0]);
            }
        }
        AbstractC17461k.m57049f(TAG, "lSignedStr", str2);
        return str2;
    }
}
