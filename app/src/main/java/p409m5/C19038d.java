package p409m5;

import android.content.Context;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.dynamicdatastore.IDynamicDataStoreComponent;
import com.alibaba.wireless.security.open.securesignature.ISecureSignatureComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import java.util.HashMap;
import java.util.Map;

/* renamed from: m5.d */
/* loaded from: classes.dex */
public class C19038d implements InterfaceC19035a {

    /* renamed from: b */
    public static String f55483b = "awcn.DefaultSecurityGuard";

    /* renamed from: c */
    public static boolean f55484c = false;

    /* renamed from: d */
    public static Map f55485d;

    /* renamed from: a */
    public String f55486a;

    static {
        try {
            int i11 = SecurityGuardManager.f16512i;
            f55484c = true;
            HashMap map = new HashMap();
            f55485d = map;
            map.put("HMAC_SHA1", 3);
            f55485d.put("ASE128", 16);
        } catch (Throwable unused) {
            f55484c = false;
        }
    }

    public C19038d(String str) {
        this.f55486a = str;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: a */
    public boolean mo61037a() {
        return false;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: b */
    public boolean mo61038b(Context context, String str, byte[] bArr) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context != null && bArr != null && !TextUtils.isEmpty(str)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                    return dynamicDataStoreComp.putByteArray(str, bArr) != 0;
                }
            } catch (Throwable th2) {
                ALog.m14358d(f55483b, "saveBytes", null, th2, new Object[0]);
            }
        }
        return false;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: c */
    public byte[] mo61039c(Context context, String str) {
        IDynamicDataStoreComponent dynamicDataStoreComp;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
                if (securityGuardManager != null && (dynamicDataStoreComp = securityGuardManager.getDynamicDataStoreComp()) != null) {
                    return dynamicDataStoreComp.getByteArray(str);
                }
            } catch (Throwable th2) {
                ALog.m14358d(f55483b, "getBytes", null, th2, new Object[0]);
            }
        }
        return null;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: d */
    public String mo61040d(Context context, String str, String str2, String str3) {
        if (f55484c && context != null && !TextUtils.isEmpty(str2) && f55485d.containsKey(str)) {
            try {
                ISecureSignatureComponent secureSignatureComp = SecurityGuardManager.getInstance(context).getSecureSignatureComp();
                if (secureSignatureComp != null) {
                    SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
                    securityGuardParamContext.appKey = str2;
                    securityGuardParamContext.paramMap.put("INPUT", str3);
                    securityGuardParamContext.requestType = ((Integer) f55485d.get(str)).intValue();
                    return secureSignatureComp.signRequest(securityGuardParamContext, this.f55486a);
                }
            } catch (Throwable th2) {
                ALog.m14358d(f55483b, "Securityguard sign request failed.", null, th2, new Object[0]);
            }
        }
        return null;
    }

    @Override // p409m5.InterfaceC19035a
    /* renamed from: e */
    public byte[] mo61041e(Context context, String str, String str2, byte[] bArr) {
        Integer num;
        IStaticDataEncryptComponent staticDataEncryptComp;
        if (!f55484c || context == null || bArr == null || TextUtils.isEmpty(str2) || !f55485d.containsKey(str) || (num = (Integer) f55485d.get(str)) == null) {
            return null;
        }
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(context);
            if (securityGuardManager != null && (staticDataEncryptComp = securityGuardManager.getStaticDataEncryptComp()) != null) {
                return staticDataEncryptComp.staticBinarySafeDecryptNoB64(num.intValue(), str2, bArr, this.f55486a);
            }
        } catch (Throwable th2) {
            ALog.m14358d(f55483b, "staticBinarySafeDecryptNoB64", null, th2, new Object[0]);
        }
        return null;
    }
}
