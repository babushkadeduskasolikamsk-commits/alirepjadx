package com.taobao.securityjni;

import android.content.ContextWrapper;
import com.taobao.securityjni.tools.DataContext;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.SecurityGuardParamContext;
import com.taobao.wireless.security.sdk.indiekit.IIndieKitComponent;
import com.taobao.wireless.security.sdk.indiekit.IndieKitDefine;
import com.taobao.wireless.security.sdk.securesignature.ISecureSignatureComponent;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.util.HashMap;
import java.util.TreeMap;

@Deprecated
/* loaded from: classes5.dex */
public class SecretUtil {
    public static final String M_API = "API";
    public static final String M_DATA = "DATA";
    public static final String M_DEV = "DEV";
    public static final String M_ECODE = "ECODE";
    public static final String M_IMEI = "IMEI";
    public static final String M_IMSI = "IMSI";
    public static final String M_SSO = "SSO";
    public static final String M_TIME = "TIME";
    public static final String M_V = "V";
    private IIndieKitComponent indieKitProxy;
    private SecurityGuardManager manager;
    private ISecureSignatureComponent signProxy;

    public SecretUtil(ContextWrapper contextWrapper) {
        SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(contextWrapper);
        this.manager = securityGuardManager;
        if (securityGuardManager != null) {
            this.signProxy = securityGuardManager.getSecureSignatureComp();
            this.indieKitProxy = this.manager.getIndieKitComp();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getExternalSign(java.util.LinkedHashMap<java.lang.String, java.lang.String> r8, com.taobao.securityjni.tools.DataContext r9) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.taobao.securityjni.SecretUtil.getExternalSign(java.util.LinkedHashMap, com.taobao.securityjni.tools.DataContext):java.lang.String");
    }

    public String getLaiwangSign(String str, String str2, DataContext dataContext) {
        if (this.signProxy != null && dataContext != null) {
            HashMap map = new HashMap();
            map.put("INPUT", str);
            map.put(SecureSignatureDefine.SG_KEY_SIGN_KEY, str2);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 7;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i11 = dataContext.index;
                if (i11 < 0) {
                    i11 = 0;
                }
                dataContext.index = i11;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getLoginTopToken(String str, String str2) {
        return getLoginTopToken(str, str2, new DataContext(0, null));
    }

    public String getMtopSign(HashMap<String, String> map, DataContext dataContext) {
        if (this.signProxy != null && map != null && dataContext != null) {
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 3;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i11 = dataContext.index;
                if (i11 < 0) {
                    i11 = 0;
                }
                dataContext.index = i11;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getMtopV4RespSign(String str, DataContext dataContext) {
        if (this.signProxy != null && dataContext != null) {
            HashMap map = new HashMap();
            map.put("INPUT", str);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 5;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i11 = dataContext.index;
                if (i11 < 0) {
                    i11 = 0;
                }
                dataContext.index = i11;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getMtopV4Sign(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, DataContext dataContext) {
        if (this.signProxy != null && dataContext != null) {
            HashMap map = new HashMap();
            map.put("ECODE", str);
            map.put("DATA", str2);
            map.put("TIME", str3);
            map.put("API", str4);
            map.put("V", str5);
            map.put(SecureSignatureDefine.SG_KEY_SIGN_SID, str6);
            map.put(SecureSignatureDefine.SG_KEY_SIGN_TTID, str7);
            map.put(SecureSignatureDefine.SG_KEY_SIGN_DEVICDEID, str8);
            map.put(SecureSignatureDefine.SG_KEY_SIGN_LAT, str9);
            map.put(SecureSignatureDefine.SG_KEY_SIGN_LNG, str10);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 4;
            byte[] bArr = dataContext.extData;
            if (bArr == null) {
                int i11 = dataContext.index;
                if (i11 < 0) {
                    i11 = 0;
                }
                dataContext.index = i11;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            } else {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getQianNiuSign(byte[] bArr, byte[] bArr2) {
        if (this.signProxy == null || bArr == null || bArr2 == null) {
            return null;
        }
        HashMap map = new HashMap();
        String str = new String(bArr);
        String str2 = new String(bArr2);
        map.put(SecureSignatureDefine.SG_KEY_SIGN_STR1, str);
        map.put(SecureSignatureDefine.SG_KEY_SIGN_STR2, str2);
        SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
        securityGuardParamContext.paramMap = map;
        securityGuardParamContext.requestType = 9;
        return this.signProxy.signRequest(securityGuardParamContext);
    }

    public String getSign(String str, String str2, String str3, String str4, String str5, String str6) {
        return getSign(str, str2, str3, str4, str5, null, str6);
    }

    public String getTopSign(TreeMap<String, String> treeMap) {
        return getTopSign(treeMap, new DataContext(0, null));
    }

    public String indieKitRequest(SecurityGuardParamContext securityGuardParamContext) {
        IIndieKitComponent iIndieKitComponent = this.indieKitProxy;
        if (iIndieKitComponent == null) {
            return null;
        }
        return iIndieKitComponent.indieKitRequest(securityGuardParamContext);
    }

    public int reportSusText(String str, String str2) {
        throw new UnsupportedOperationException();
    }

    public String signRequest(SecurityGuardParamContext securityGuardParamContext) {
        ISecureSignatureComponent iSecureSignatureComponent = this.signProxy;
        if (iSecureSignatureComponent == null) {
            return null;
        }
        return iSecureSignatureComponent.signRequest(securityGuardParamContext);
    }

    public int validateFileSignature(String str, String str2, String str3) {
        return -1;
    }

    public String getSign(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        if (str == null || str2 == null || str3 == null || str4 == null || str7 == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("API", str);
        map.put("V", str2);
        map.put("IMEI", str3);
        map.put("IMSI", str4);
        if (str5 != null) {
            map.put("DATA", str5);
        }
        if (str6 != null) {
            map.put("ECODE", str6);
        }
        map.put("TIME", str7);
        return getSign(map, new DataContext(0, null));
    }

    public String getLoginTopToken(String str, String str2, DataContext dataContext) {
        if (this.indieKitProxy != null && str != null && str2 != null && dataContext != null) {
            HashMap map = new HashMap();
            map.put(IndieKitDefine.SG_KEY_INDIE_KIT_USERNAME, str);
            map.put(IndieKitDefine.SG_KEY_INDIE_KIT_TIMESTAMP, str2);
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 0;
            byte[] bArr = dataContext.extData;
            if (bArr != null) {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            } else {
                int i11 = dataContext.index;
                dataContext.index = i11 >= 0 ? i11 : 0;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            }
            return this.indieKitProxy.indieKitRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getTopSign(TreeMap<String, String> treeMap, DataContext dataContext) {
        if (this.signProxy != null && treeMap != null && !treeMap.isEmpty()) {
            StringBuilder sb2 = new StringBuilder(512);
            for (String str : treeMap.keySet()) {
                String str2 = treeMap.get(str);
                if (str2 != null) {
                    sb2.append(str);
                    sb2.append(str2);
                } else {
                    sb2.append(str);
                }
            }
            HashMap map = new HashMap();
            map.put("INPUT", sb2.toString());
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.paramMap = map;
            securityGuardParamContext.requestType = 2;
            byte[] bArr = dataContext.extData;
            if (bArr != null) {
                if (bArr.length == 0) {
                    return null;
                }
                securityGuardParamContext.appKey = new String(bArr);
            } else {
                int i11 = dataContext.index;
                if (i11 < 0) {
                    i11 = 0;
                }
                dataContext.index = i11;
                String appKeyByIndex = this.manager.getStaticDataStoreComp().getAppKeyByIndex(dataContext.index);
                if (appKeyByIndex != null && !"".equals(appKeyByIndex)) {
                    securityGuardParamContext.appKey = appKeyByIndex;
                }
            }
            return this.signProxy.signRequest(securityGuardParamContext);
        }
        return null;
    }

    public String getSign(HashMap<String, String> map, DataContext dataContext) {
        return getMtopSign(map, dataContext);
    }
}
