package bc0;

import android.content.Context;
import android.text.TextUtils;
import bc0.InterfaceC3348b;
import cc0.AbstractC3654a;
import cc0.AbstractC3655b;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.SecurityGuardParamContext;
import com.alibaba.wireless.security.open.avmp.IAVMPGenericComponent;
import com.alibaba.wireless.security.open.middletier.IMiddleTierGenericComponent;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCComponent;
import com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent;
import com.alibaba.wireless.security.open.umid.IUMIDComponent;
import com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx;
import com.aliexpress.aer.delivery.address.domain.model.AddressConverterKt;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import dc0.AbstractC14009a;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.AbstractC19213c;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.util.AbstractC19230d;
import nb0.C19418a;
import nb0.C19421d;
import ya0.AbstractC23171c;

/* renamed from: bc0.c */
/* loaded from: classes3.dex */
public class C3349c extends AbstractC3347a {

    /* renamed from: d */
    public volatile IAVMPGenericComponent.IAVMPGenericInstance f11870d;

    /* renamed from: c */
    public SecurityGuardManager f11869c = null;

    /* renamed from: e */
    public IMiddleTierGenericComponent f11871e = null;

    /* renamed from: f */
    public IUnifiedSecurityComponent f11872f = null;

    /* renamed from: bc0.c$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ Context f11873a;

        /* renamed from: b */
        public final /* synthetic */ String f11874b;

        public a(Context context, String str) {
            this.f11873a = context;
            this.f11874b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C3349c.this.m15126n(this.f11873a);
            } catch (Throwable th2) {
                TBSdkLog.m61549g("mtopsdk.InnerSignImpl", this.f11874b + " [init]getAVMPInstance error when async init AVMP.", th2);
            }
        }
    }

    /* renamed from: bc0.c$b */
    public class b implements IUMIDInitListenerEx {

        /* renamed from: a */
        public final /* synthetic */ String f11876a;

        public b(String str) {
            this.f11876a = str;
        }

        @Override // com.alibaba.wireless.security.open.umid.IUMIDInitListenerEx
        public void onUMIDInitFinishedEx(String str, int i11) {
            if (i11 != 200) {
                TBSdkLog.m61559q("mtopsdk.InnerSignImpl", this.f11876a + " [initUmidToken]IUMIDComponent initUMID error,resultCode :" + i11);
                return;
            }
            AbstractC14009a.m49584j(this.f11876a, "umt", str);
            TBSdkLog.m61550h("mtopsdk.InnerSignImpl", this.f11876a + " [initUmidToken]IUMIDComponent initUMID succeed,UMID token=" + str);
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: a */
    public String mo15117a(HashMap map, HashMap map2) {
        String str = "";
        try {
            if (this.f11871e == null) {
                TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getMiniWua]middleTier ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
                return "";
            }
            HashMap<String, Object> map3 = new HashMap<>();
            map3.put("env", Integer.valueOf(m15128p()));
            if (map2 == null) {
                map2 = new HashMap();
            }
            map2.put("api_name", map.get(MtopJSBridge.MtopJSParam.API));
            map3.put("extend_paras", map2);
            HashMap<String, String> miniWua = this.f11871e.getMiniWua(map3);
            if (miniWua != null && !miniWua.isEmpty()) {
                String strRemove = miniWua.remove("x-miniwua");
                try {
                    if (!AbstractC23171c.m73458e(strRemove)) {
                        return strRemove;
                    }
                    map.putAll(miniWua);
                    return strRemove;
                } catch (SecException e11) {
                    e = e11;
                    str = strRemove;
                    TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getMiniWua]get miniwua failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, e);
                    return str;
                }
            }
            TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getMiniWua]get miniwua failed with no output ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
            return "";
        } catch (SecException e12) {
            e = e12;
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: b */
    public HashMap mo15118b(HashMap map, HashMap map2, String str, String str2, boolean z11, String str3) {
        String strM15116k = m15116k();
        if (str == null) {
            map.put("SG_ERROR_CODE", "AppKey is null");
            TBSdkLog.m61546d("mtopsdk.InnerSignImpl", strM15116k + " [getUnifiedSign] AppKey is null.");
            return null;
        }
        if (map == null) {
            TBSdkLog.m61546d("mtopsdk.InnerSignImpl", strM15116k + " [getUnifiedSign] params is null.appKey=" + str);
            return null;
        }
        if (this.f11872f == null) {
            map.put("SG_ERROR_CODE", "unified is null");
            TBSdkLog.m61546d("mtopsdk.InnerSignImpl", strM15116k + " [getUnifiedSign]sg unified sign is null, please call ISign init()");
            return null;
        }
        try {
            HashMap<String, Object> map3 = new HashMap<>();
            String str4 = (String) map.get("INPUT");
            if (AbstractC23171c.m73456c(str4)) {
                str4 = (String) m15125m(map, str, true).get("INPUT");
            }
            if (AbstractC23171c.m73456c(str4)) {
                TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getUnifiedSign]get sign failed with sign data empty ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
                return null;
            }
            map3.put("appkey", str);
            map3.put("data", str4);
            map3.put("useWua", Boolean.valueOf(z11));
            map3.put("env", Integer.valueOf(m15128p()));
            map3.put("authCode", str2);
            map3.put("extendParas", map2);
            map3.put("requestId", str3);
            map3.put(MtopJSBridge.MtopJSParam.API, map.get(MtopJSBridge.MtopJSParam.API));
            map3.put("mtopBusiness", map.get("mtopBusiness"));
            try {
                String str5 = (String) map.get("bizId");
                if (!TextUtils.isEmpty(str5)) {
                    map3.put("bizId", Integer.valueOf(Integer.parseInt(str5)));
                }
            } catch (Throwable unused) {
            }
            HashMap<String, String> securityFactors = this.f11872f.getSecurityFactors(map3);
            if (securityFactors != null && !securityFactors.isEmpty()) {
                return securityFactors;
            }
            TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getUnifiedSign]get sign failed with no output ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
            return null;
        } catch (SecException e11) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getUnifiedSign]get sign failed and SecException errorCode " + e11.getErrorCode() + ",appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, e11);
            return null;
        } catch (Throwable th2) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getUnifiedSign]get sign failed exception ,appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, th2);
            return null;
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: c */
    public String mo15119c(String str, String str2, int i11) {
        String strM15124l = m15124l(str);
        if (!AbstractC23171c.m73456c(strM15124l)) {
            return strM15124l;
        }
        TBSdkLog.m61546d("mtopsdk.InnerSignImpl", m15116k() + " [getAvmpSign] call avmpSign return null.degrade call getSecBodyDataEx ");
        return mo15120d("", "", str2, null, i11);
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: d */
    public String mo15120d(String str, String str2, String str3, HashMap map, int i11) {
        int i12;
        try {
            i12 = i11;
        } catch (SecException e11) {
            e = e11;
            i12 = i11;
        } catch (Exception e12) {
            e = e12;
            i12 = i11;
        }
        try {
            return ((ISecurityBodyComponent) this.f11869c.getInterface(ISecurityBodyComponent.class)).getSecurityBodyDataEx(str, str2, str3, map, i12, m15115j());
        } catch (SecException e13) {
            e = e13;
            SecException secException = e;
            AbstractC3655b.m15849a("GetSecBody", String.valueOf(secException.getErrorCode()), String.valueOf(i12));
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error.errorCode=" + secException.getErrorCode() + ", flag=" + i12, secException);
            return null;
        } catch (Exception e14) {
            e = e14;
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getSecBodyDataEx] ISecurityBodyComponent getSecurityBodyDataEx  error,flag=" + i12, e);
            return null;
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: e */
    public String mo15121e(HashMap map, String str, String str2) {
        String strM15116k = m15116k();
        if (map == null) {
            TBSdkLog.m61546d("mtopsdk.InnerSignImpl", strM15116k + " [getMtopApiSign] params is null.appKey=" + str);
            return null;
        }
        if (str == null) {
            map.put("SG_ERROR_CODE", "AppKey is null");
            TBSdkLog.m61546d("mtopsdk.InnerSignImpl", strM15116k + " [getMtopApiSign] AppKey is null.");
            return null;
        }
        if (this.f11869c == null) {
            map.put("SG_ERROR_CODE", "SGManager is null");
            TBSdkLog.m61546d("mtopsdk.InnerSignImpl", strM15116k + " [getMtopApiSign]SecurityGuardManager is null,please call ISign init()");
            return null;
        }
        try {
            strM15129q = (C19421d.m62241o().m62266r() & 1) == 1 ? m15129q(map, str) : null;
            if (!AbstractC23171c.m73456c(strM15129q)) {
                return strM15129q;
            }
            SecurityGuardParamContext securityGuardParamContext = new SecurityGuardParamContext();
            securityGuardParamContext.appKey = str;
            securityGuardParamContext.requestType = 7;
            Map<String, String> mapM15125m = m15125m(map, str, false);
            if (mapM15125m != null && 2 == m15115j()) {
                mapM15125m.put("ATLAS", "daily");
            }
            securityGuardParamContext.paramMap = mapM15125m;
            return this.f11869c.getSecureSignatureComp().signRequest(securityGuardParamContext, str2);
        } catch (SecException e11) {
            int errorCode = e11.getErrorCode();
            AbstractC3655b.m15849a("SignMtopRequest", String.valueOf(errorCode), "");
            map.put("SG_ERROR_CODE", String.valueOf(errorCode));
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + " [getMtopApiSign] ISecureSignatureComponent signRequest error,errorCode=" + errorCode, e11);
            return strM15129q;
        } catch (Exception e12) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + " [getMtopApiSign] ISecureSignatureComponent signRequest error", e12);
            return strM15129q;
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: f */
    public String mo15122f(HashMap map, String str) {
        String str2 = "";
        String str3 = (String) map.get(Constants.KEY_SECURITY_SIGN);
        try {
            if (this.f11871e != null && !AbstractC23171c.m73456c(str3)) {
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put("data", str3.getBytes(com.adjust.sdk.Constants.ENCODING));
                map2.put("env", Integer.valueOf(m15128p()));
                HashMap<String, String> wua = this.f11871e.getWua(map2);
                if (wua != null && !wua.isEmpty()) {
                    String strRemove = wua.remove("wua");
                    try {
                        if (!AbstractC23171c.m73458e(strRemove)) {
                            return strRemove;
                        }
                        map.putAll(wua);
                        return strRemove;
                    } catch (SecException e11) {
                        e = e11;
                        str2 = strRemove;
                        TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getWua]get wua failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, e);
                        return str2;
                    } catch (UnsupportedEncodingException e12) {
                        e = e12;
                        str2 = strRemove;
                        TBSdkLog.m61548f("mtopsdk.InnerSignImpl", m15116k() + " [getWua]your input data transfer to byte utf-8 failed ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, e);
                        return str2;
                    }
                }
                TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getWua]get wua failed with no output ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
                return "";
            }
            TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getWua]middleTier null or data data ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
            return "";
        } catch (SecException e13) {
            e = e13;
        } catch (UnsupportedEncodingException e14) {
            e = e14;
        }
    }

    @Override // bc0.AbstractC3347a, bc0.InterfaceC3348b
    /* renamed from: g */
    public void mo15113g(C19418a c19418a) {
        super.mo15113g(c19418a);
        String strM15116k = m15116k();
        try {
            AbstractC3655b.m15851c(c19418a.f56998w);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.f11869c = SecurityGuardManager.getInstance(this.f11864a.f56980e);
            m15131s(AbstractC23171c.m73457d(c19418a.f56984i) ? m15127o(c19418a.f56985j, m15114i()) : c19418a.f56984i, m15114i());
            AbstractC19230d.m61686e(new a(this.f11864a.f56980e, strM15116k));
            m15130r(c19418a);
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m61550h("mtopsdk.InnerSignImpl", strM15116k + " [init]ISign init SecurityGuard succeed.init time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (SecException e11) {
            int errorCode = e11.getErrorCode();
            AbstractC3655b.m15849a("SGManager", String.valueOf(errorCode), "");
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + " [init]ISign init SecurityGuard error.errorCode=" + errorCode, e11);
        } catch (Exception e12) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + " [init]ISign init SecurityGuard error.", e12);
        }
    }

    @Override // bc0.InterfaceC3348b
    /* renamed from: h */
    public String mo15123h(InterfaceC3348b.a aVar) {
        if (aVar == null) {
            return null;
        }
        return m15127o(aVar.f11867a, aVar.f11868b);
    }

    /* renamed from: l */
    public final synchronized String m15124l(String str) {
        try {
            byte[] bArr = new byte[4];
            int i11 = 0;
            String str2 = null;
            if (str == null) {
                try {
                    str = "";
                    TBSdkLog.m61546d("mtopsdk.InnerSignImpl", m15116k() + " [avmpSign] input is null");
                } catch (Exception e11) {
                    try {
                        i11 = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).getInt();
                        AbstractC3655b.m15849a("InvokeAVMP", String.valueOf(i11), "");
                    } catch (Throwable unused) {
                    }
                    TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [avmpSign] call avmpInstance.invokeAVMP error.errorCode=" + i11, e11);
                }
            }
            C19418a c19418a = this.f11864a;
            IAVMPGenericComponent.IAVMPGenericInstance iAVMPGenericInstanceM15126n = m15126n(c19418a != null ? c19418a.f56980e : AbstractC19213c.m61572e());
            if (iAVMPGenericInstanceM15126n == null) {
                return null;
            }
            byte[] bArr2 = (byte[]) iAVMPGenericInstanceM15126n.invokeAVMP(Constants.KEY_SECURITY_SIGN, new byte[0].getClass(), 0, str.getBytes(), Integer.valueOf(str.getBytes().length), "", bArr, Integer.valueOf(m15115j()));
            if (bArr2 != null) {
                str2 = new String(bArr2);
            }
            return str2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: m */
    public Map m15125m(Map map, String str, boolean z11) {
        if (map == null || map.size() < 1) {
            return null;
        }
        String str2 = (String) map.get("utdid");
        String str3 = (String) map.get("uid");
        String str4 = (String) map.get("reqbiz-ext");
        String str5 = (String) map.get("data");
        String str6 = (String) map.get("t");
        String str7 = (String) map.get(MtopJSBridge.MtopJSParam.API);
        String str8 = (String) map.get(MtopJSBridge.MtopJSParam.f38572V);
        String str9 = (String) map.get(Constants.KEY_SID);
        String str10 = (String) map.get("ttid");
        String str11 = (String) map.get("deviceId");
        String str12 = (String) map.get(AddressConverterKt.EXTRA_LATITUDE);
        String str13 = (String) map.get("lng");
        String str14 = (String) map.get("extdata");
        String str15 = (String) map.get("x-features");
        String str16 = (String) map.get("routerId");
        String str17 = (String) map.get("placeId");
        String str18 = (String) map.get("open-biz");
        String str19 = (String) map.get("mini-appkey");
        String str20 = (String) map.get("req-appkey");
        String str21 = (String) map.get("accessToken");
        String str22 = (String) map.get("open-biz-data");
        StringBuilder sb2 = new StringBuilder(64);
        sb2.append(AbstractC3654a.m15847a(str2));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str3));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str4));
        sb2.append("&");
        sb2.append(str);
        sb2.append("&");
        sb2.append(AbstractC3654a.m15848b(str5));
        sb2.append("&");
        sb2.append(str6);
        sb2.append("&");
        sb2.append(str7);
        sb2.append("&");
        sb2.append(str8);
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str9));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str10));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str11));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str12));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str13));
        sb2.append("&");
        if (z11) {
            sb2.append(AbstractC3654a.m15847a(str14));
            sb2.append("&");
        } else if (AbstractC23171c.m73458e(str14)) {
            sb2.append(str14);
            sb2.append("&");
        }
        sb2.append(str15);
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str16));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str17));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str18));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str19));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str20));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str21));
        sb2.append("&");
        sb2.append(AbstractC3654a.m15847a(str22));
        HashMap map2 = new HashMap(2);
        map2.put("INPUT", sb2.toString());
        return map2;
    }

    /* renamed from: n */
    public IAVMPGenericComponent.IAVMPGenericInstance m15126n(Context context) {
        if (this.f11870d == null) {
            synchronized (C3349c.class) {
                if (this.f11870d == null) {
                    try {
                        try {
                            this.f11870d = ((IAVMPGenericComponent) SecurityGuardManager.getInstance(context).getInterface(IAVMPGenericComponent.class)).createAVMPInstance("mwua", "sgcipher");
                            if (this.f11870d == null) {
                                TBSdkLog.m61546d("mtopsdk.InnerSignImpl", m15116k() + " [getAVMPInstance] call createAVMPInstance return null.");
                            }
                        } catch (Exception e11) {
                            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getAVMPInstance] call createAVMPInstance error.", e11);
                        }
                    } catch (SecException e12) {
                        int errorCode = e12.getErrorCode();
                        AbstractC3655b.m15849a("AVMPInstance", String.valueOf(errorCode), "");
                        TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getAVMPInstance] call createAVMPInstance error,errorCode=" + errorCode, e12);
                    }
                }
            }
        }
        return this.f11870d;
    }

    /* renamed from: o */
    public final String m15127o(int i11, String str) {
        String strM15116k = m15116k();
        String appKeyByIndex = null;
        try {
            appKeyByIndex = this.f11869c.getStaticDataStoreComp().getAppKeyByIndex(i11, str);
            if (!TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                return appKeyByIndex;
            }
            TBSdkLog.m61550h("mtopsdk.InnerSignImpl", strM15116k + " [getAppKeyByIndex]getAppKeyByIndex  appKey=" + appKeyByIndex + ",appKeyIndex=" + i11 + ",authCode=" + str);
            return appKeyByIndex;
        } catch (SecException e11) {
            int errorCode = e11.getErrorCode();
            AbstractC3655b.m15849a("GetAppKey", String.valueOf(errorCode), "");
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + " [getAppKeyByIndex]getAppKeyByIndex error.errorCode=" + errorCode + ",appKeyIndex=" + i11 + ",authCode=" + str, e11);
            return appKeyByIndex;
        } catch (Exception e12) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + " [getAppKeyByIndex]getAppKeyByIndex error.appKeyIndex=" + i11 + ",authCode=" + str, e12);
            return appKeyByIndex;
        }
    }

    /* renamed from: p */
    public final int m15128p() {
        if (m15115j() == EnvModeEnum.PREPARE.getEnvMode()) {
            return 1;
        }
        return (m15115j() == EnvModeEnum.TEST.getEnvMode() || m15115j() == EnvModeEnum.TEST_SANDBOX.getEnvMode()) ? 2 : 0;
    }

    /* renamed from: q */
    public String m15129q(HashMap map, String str) {
        String str2 = "";
        String str3 = (String) m15125m(map, str, false).get("INPUT");
        try {
            if (this.f11871e != null && !AbstractC23171c.m73456c(str3)) {
                HashMap<String, Object> map2 = new HashMap<>();
                map2.put("data", str3.getBytes(com.adjust.sdk.Constants.ENCODING));
                map2.put("env", Integer.valueOf(m15128p()));
                map2.put("appkey", str);
                HashMap<String, String> sign = this.f11871e.getSign(map2);
                if (sign != null && !sign.isEmpty()) {
                    String strRemove = sign.remove("x-sign");
                    try {
                        if (!AbstractC23171c.m73458e(strRemove)) {
                            return strRemove;
                        }
                        map.putAll(sign);
                        return strRemove;
                    } catch (SecException e11) {
                        e = e11;
                        str2 = strRemove;
                        TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [getSign]get sign failed and SecException errorCode " + e.getErrorCode() + ",appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, e);
                        return str2;
                    } catch (UnsupportedEncodingException e12) {
                        e = e12;
                        str2 = strRemove;
                        TBSdkLog.m61548f("mtopsdk.InnerSignImpl", m15116k() + " [getSign]your input data transfer to byte utf-8 failed ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h, e);
                        return str2;
                    }
                }
                TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getSign]get sign failed with no output ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
                return "";
            }
            TBSdkLog.m61547e("mtopsdk.InnerSignImpl", m15116k() + " [getSign]middleTier null or data data ", "appKeyIndex=" + this.f11864a.f56985j + ",authCode=" + this.f11864a.f56983h);
            return "";
        } catch (SecException e13) {
            e = e13;
        } catch (UnsupportedEncodingException e14) {
            e = e14;
        }
    }

    /* renamed from: r */
    public final void m15130r(C19418a c19418a) {
        if (c19418a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put("auth_code", m15114i());
            if (this.f11871e == null) {
                IMiddleTierGenericComponent iMiddleTierGenericComponent = (IMiddleTierGenericComponent) SecurityGuardManager.getInstance(c19418a.f56980e).getInterface(IMiddleTierGenericComponent.class);
                this.f11871e = iMiddleTierGenericComponent;
                if (iMiddleTierGenericComponent != null && !iMiddleTierGenericComponent.init(map) && TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61546d("mtopsdk.InnerSignImpl", m15116k() + " [initMiddleTier]init middle tier failed");
                }
            }
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("authCode", m15114i());
            if (this.f11872f == null) {
                IUnifiedSecurityComponent iUnifiedSecurityComponent = (IUnifiedSecurityComponent) SecurityGuardManager.getInstance(c19418a.f56980e).getInterface(IUnifiedSecurityComponent.class);
                this.f11872f = iUnifiedSecurityComponent;
                if (iUnifiedSecurityComponent != null) {
                    iUnifiedSecurityComponent.init(map2);
                } else if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61546d("mtopsdk.InnerSignImpl", m15116k() + " [initMiddleTier]init sign failed");
                }
            }
        } catch (SecException e11) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [initMiddleTier]init middleTier failed with errorCode " + e11.getErrorCode() + ",appKeyIndex=" + c19418a.f56985j + ",authCode=" + c19418a.f56983h, e11);
        } catch (Exception e12) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [initMiddleTier]init middleTier failed with unknown exception, appKeyIndex=" + c19418a.f56985j + ",authCode=" + c19418a.f56983h, e12);
        }
        try {
            HashMap map3 = new HashMap();
            map3.put(IFCComponent.KEY_LOGIN_MODULE, Boolean.valueOf(RemoteLogin.getLogin(c19418a.f56977b) != null));
            IFCComponent iFCComponent = (IFCComponent) SecurityGuardManager.getInstance(c19418a.f56980e).getInterface(IFCComponent.class);
            if (iFCComponent != null) {
                iFCComponent.setUp(c19418a.f56980e, map3);
                c19418a.f56969F.put("x-bx-version", iFCComponent.getFCPluginVersion());
            }
        } catch (SecException e13) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [initMiddleTier]init ifcComponent failed with errorCode " + e13.getErrorCode() + ",appKeyIndex=" + c19418a.f56985j + ",authCode=" + c19418a.f56983h, e13);
        } catch (Exception e14) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", m15116k() + " [initMiddleTier]init ifcComponent failed with unknown exception, appKeyIndex=" + c19418a.f56985j + ",authCode=" + c19418a.f56983h, e14);
        }
        TBSdkLog.m61547e("mtopsdk.InnerSignImpl", "[initMiddleTier] execute initMiddleTier cost time ", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    /* renamed from: s */
    public final void m15131s(String str, String str2) {
        String strM15116k = m15116k();
        try {
            IUMIDComponent uMIDComp = this.f11869c.getUMIDComp();
            if (uMIDComp != null) {
                int iM15115j = m15115j();
                if (str2 == null) {
                    str2 = "";
                }
                uMIDComp.initUMID(str, iM15115j, str2, new b(strM15116k));
            }
        } catch (SecException e11) {
            int errorCode = e11.getErrorCode();
            AbstractC3655b.m15849a("InitUMID", String.valueOf(errorCode), "");
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + "[initUmidToken]IUMIDComponent initUMID error,errorCode=" + errorCode, e11);
        } catch (Exception e12) {
            TBSdkLog.m61549g("mtopsdk.InnerSignImpl", strM15116k + "[initUmidToken]IUMIDComponent initUMID error.", e12);
        }
    }
}
