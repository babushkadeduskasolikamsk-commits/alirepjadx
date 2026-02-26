package com.alibaba.aliexpress.gundam.ocean.netscene;

import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmNeedLoginException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.mtop.C4066a;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.fastjson.JSONException;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8189h;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.aliexpress.service.utils.NetWorkUtil;
import com.taobao.process.interaction.utils.MonitorContants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.lang.reflect.ParameterizedType;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.message.MessageService;
import p035b7.C3321l;
import p180e7.C14178e;
import p260h7.InterfaceC15052a;
import p291i7.C15326a;
import p374ku.C18780e;
import p385l7.AbstractC18882a;
import p426n7.AbstractC19397a;
import p473ou.InterfaceC19972b;
import p682vp.C22568b;

/* loaded from: classes.dex */
public abstract class GdmOceanNetScene<T> extends AbstractC4077e<T> {
    private static String TAG = "Network.GdmOceanNetScene";
    private static final String URL_STRING = "/openapi/param2/%s/aliexpress.mobile/%s/";
    protected String apiMethod;
    protected String apiName;
    protected String apiTag;
    protected String apiVersion;
    protected String host;
    protected String mtopApiName;
    protected String mtopApiVersion;
    private boolean notDownCosmos;
    protected String wholeUrl;
    private boolean isNeedAddMteeHeader = false;
    private boolean isNeedCombineDuplicatedReqs = false;
    private boolean mtopForce = false;
    private GdmOceanNetSceneCachePolicyTypeEnum cachePolicyType = GdmOceanNetSceneCachePolicyTypeEnum.NONE;

    public enum GdmOceanNetSceneCachePolicyTypeEnum {
        NONE(0),
        SERVER_SETTING(1),
        CLIENT_SETTING(2);

        private int policyType;

        GdmOceanNetSceneCachePolicyTypeEnum(int i11) {
            this.policyType = i11;
        }

        public int getPolicyType() {
            return this.policyType;
        }
    }

    public GdmOceanNetScene(String str, String str2, String str3, String str4) {
        this.apiTag = str;
        this.apiName = str2;
        this.apiVersion = str3;
        this.apiMethod = str4;
        addCommonParam();
    }

    /* renamed from: a */
    private void m17130a() {
        if (TextUtils.equals(getApiName(), "MobileApiService.callApiWithTokenH5") || TextUtils.equals(getApiName(), "MobileApiService.callApiWithoutTokenH5")) {
            String strM17131a = this.f13900rr.f13893a.m17131a(MonitorContants.MonitorConstantsCallName);
            String strM17131a2 = this.f13900rr.f13893a.m17131a("apiVersion");
            if (AbstractC8194m.m30883d(strM17131a)) {
                return;
            }
            if (AbstractC8194m.m30886g(strM17131a2) || C4066a.m17090c().m17095e(strM17131a, MessageService.MSG_DB_COMPLETE)) {
                this.apiName = strM17131a;
                if (AbstractC8194m.m30886g(strM17131a2)) {
                    this.apiVersion = strM17131a2;
                }
                this.notDownCosmos = true;
                if (AbstractC8194m.m30886g(this.f13900rr.f13893a.m17131a("asac"))) {
                    this.isNeedAddMteeHeader = true;
                }
            }
        }
    }

    public void addCommonParam() {
        putRequest("_lang", C4886a.m20334a());
        putRequest("_currency", C22568b.f67111a.mo71947b());
    }

    public void asyncRequest(InterfaceC19972b interfaceC19972b) {
        C14178e.m50145d().m50152k(this).m50149h(interfaceC19972b, true).mo50147f().m50141A();
    }

    public boolean checkLogin() {
        return false;
    }

    public void checkOceanHeaderStatus() throws GdmBaseException {
        if (this.f13900rr.f13894b.f13897a == null || !getResultType().equals(GdmOceanParam2Result.class)) {
            return;
        }
        AbstractC4078f.m17137a((GdmOceanParam2Result) this.f13900rr.f13894b.f13897a, getApiTag());
    }

    public String getApiKey() {
        return C18780e.m60429b().m60431c().mo60414a();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getApiName() {
        return this.apiName;
    }

    public String getApiTag() {
        return this.apiTag;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getApiVersion() {
        return this.apiVersion;
    }

    public GdmOceanNetSceneCachePolicyTypeEnum getCachePolicyType() {
        return this.cachePolicyType;
    }

    public String getCombineRequestKey() {
        return getCombineRequestKey(this.f13900rr.f13893a.m17132b());
    }

    public String getDomain() {
        String str = this.wholeUrl;
        if (str != null) {
            return str;
        }
        return getOceanDomain() + URL_STRING + getApiKey();
    }

    @Nullable
    public String getEagleAyeTraceId() {
        C3321l c3321l = this.f13900rr.f13894b.f13898b;
        if (c3321l == null) {
            return null;
        }
        return c3321l.f11807p;
    }

    public Class<T> getEntityClass() {
        if (getClass().getGenericSuperclass() instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) getClass().getGenericSuperclass()).getActualTypeArguments()[0];
        }
        return null;
    }

    public String getHost() {
        return this.host;
    }

    public String getMtopApiName() {
        return this.mtopApiName;
    }

    public String getMtopApiVersion() {
        return this.mtopApiVersion;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getNetType() {
        return this.apiMethod;
    }

    public String getOceanDomain() {
        return C18780e.m60429b().m60431c().mo60415b();
    }

    public String getProfile() {
        return null;
    }

    public T getResponse() throws GdmRequestException {
        if (this.f13900rr.f13894b.f13897a != null) {
            if (getResultType().equals(String.class)) {
                return (T) this.f13900rr.f13894b.f13897a;
            }
            if (!(this.f13900rr.f13894b.f13897a instanceof GdmOceanParam2Result) || getEntityClass() == null) {
                return null;
            }
            return (T) ((GdmOceanParam2Result) this.f13900rr.f13894b.f13897a).getBody(getEntityClass());
        }
        return null;
    }

    public GdmOceanParam2Result.Head getResponseHeader() {
        if (this.f13900rr.f13894b.f13897a == null || getResultType().equals(String.class)) {
            return null;
        }
        Object obj = this.f13900rr.f13894b.f13897a;
        if (obj instanceof GdmOceanParam2Result) {
            return ((GdmOceanParam2Result) obj).head;
        }
        return null;
    }

    public Class<?> getResultType() {
        return GdmOceanParam2Result.class;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getUrl() {
        return String.format(getDomain(), this.apiVersion, this.apiName);
    }

    public boolean isDataImportApi() {
        return false;
    }

    public boolean isMock() {
        return C18780e.m60429b().m60430a().mo30724b();
    }

    public boolean isMtopForce() {
        return this.mtopForce;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public boolean isNeedAddMteeHeader() {
        return this.isNeedAddMteeHeader;
    }

    public boolean isNeedCombineDuplicatedReqs() {
        return this.isNeedCombineDuplicatedReqs;
    }

    public boolean isNotDownCosmos() {
        return this.notDownCosmos;
    }

    public boolean needToken() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public T parseResponse(String str) throws GdmBaseException {
        Class<?> resultType = getResultType();
        if (String.class.equals(resultType)) {
            this.f13900rr.f13894b.f13897a = str;
        } else {
            try {
                this.f13900rr.f13894b.f13897a = AbstractC19397a.m62158b(str, resultType);
            } catch (JSONException e11) {
                try {
                    Map map = (Map) AbstractC19397a.m62158b(str, HashMap.class);
                    map.put(AgooConstants.MESSAGE_BODY, "{serverexception}");
                    String strReplace = AbstractC19397a.m62159c(map).replace("\"body\":\"{serverexception}\"", "\"body\":{}").replace("\\\"", "\"").replace("\"head\":\"{", "\"head\":{").replace("}\"}", "}}");
                    this.f13900rr.f13894b.f13897a = AbstractC19397a.m62158b(strReplace, resultType);
                } catch (Exception unused) {
                    new GdmRequestException(1004, e11.getMessage(), e11, getApiName());
                }
            }
        }
        checkOceanHeaderStatus();
        T response = getResponse();
        if (response != null && getCacheTTL() > 0) {
            C15326a.m53311d(AbstractC8160a.m30717b()).m53316f(this, str);
        }
        return response;
    }

    public boolean removeAPICache() {
        return InterfaceC15052a.a.m52599a(getProfile()).mo17113b(this);
    }

    public T request() throws GdmBaseException {
        T response;
        String strM53314c;
        tokenAndLoginCheck();
        m17130a();
        boolean z11 = false;
        if (isMock()) {
            String str = "mock/" + getClass().getSimpleName() + ".json";
            StringBuilder sb2 = new StringBuilder();
            sb2.append(Environment.getExternalStorageDirectory());
            sb2.append("/");
            sb2.append(str);
            response = new File(sb2.toString()).exists() ? (T) InterfaceC15052a.a.m52599a("com.alibaba.aliexpress.gundam.ocean.net.mock.GdmMockNetImpl").mo17112a(this) : (T) InterfaceC15052a.a.m52599a(getProfile()).mo17112a(this);
        } else {
            if (getCacheTTL() <= 0 || (strM53314c = C15326a.m53311d(AbstractC8160a.m30717b()).m53314c(this)) == null) {
                response = null;
            } else {
                long cacheTTL = getCacheTTL();
                setCacheTTL(0L);
                response = parseResponse(strM53314c);
                setCacheTTL(cacheTTL);
                if (response != null) {
                    AbstractC8190i.m30867e("GdmNetScene", "NS getFromCache: " + getUrl(), new Object[0]);
                    z11 = true;
                }
            }
            if (response == null) {
                response = (T) InterfaceC15052a.a.m52599a(getProfile()).mo17112a(this);
            }
        }
        if (!z11) {
            AbstractC18882a.m60711c(this);
        }
        return response;
    }

    public void setApiName(String str) {
        this.apiName = str;
    }

    public void setApiVersion(String str) {
        this.apiVersion = str;
    }

    public void setCachePolicyType(GdmOceanNetSceneCachePolicyTypeEnum gdmOceanNetSceneCachePolicyTypeEnum) {
        this.cachePolicyType = gdmOceanNetSceneCachePolicyTypeEnum;
    }

    public void setHost(String str) {
        this.host = str;
    }

    public void setMtopApiName(String str) {
        this.mtopApiName = str;
    }

    public void setMtopApiVersion(String str) {
        this.mtopApiVersion = str;
    }

    public void setMtopForce(boolean z11) {
        this.mtopForce = z11;
    }

    public void setNeedCombineDuplicatedReqs(boolean z11) {
        this.isNeedCombineDuplicatedReqs = z11;
    }

    public void setNotDownCosmos(boolean z11) {
        this.notDownCosmos = z11;
    }

    public void tokenAndLoginCheck() throws GdmBaseException {
        if (!NetWorkUtil.m30810o(AbstractC8160a.m30717b())) {
            throw new GdmRequestException(65530, "network_not_available", getApiName());
        }
        if (checkLogin() && AbstractC8160a.m30718c() == null) {
            throw new GdmNeedLoginException("Not logged in, please sign in first.");
        }
        if ((checkLogin() || needToken()) && AbstractC8160a.m30718c() != null) {
            putRequest(InsAccessToken.ACCESS_TOKEN, AbstractC8160a.m30718c());
            try {
                GdmNetConfig.m16970X(AbstractC8160a.m30717b(), AbstractC8160a.m30718c(), AbstractC8160a.m30716a(), null);
            } catch (Exception e11) {
                AbstractC8190i.m30865c("GdmOceanNetScene", "token " + AbstractC8160a.m30718c(), new Object[0]);
                AbstractC8190i.m30866d("GdmOceanNetScene", e11, new Object[0]);
            }
        }
    }

    public String getCombineRequestKey(Map<String, String> map) {
        StringBuilder sb2 = new StringBuilder(256);
        sb2.append(this.apiName);
        sb2.append(this.apiVersion);
        sb2.append("{");
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null && value != null) {
                    try {
                        sb2.append(key);
                        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
                        sb2.append(value);
                        sb2.append(",");
                    } catch (Throwable th2) {
                        AbstractC8190i.m30866d(TAG, th2, new Object[0]);
                    }
                }
            }
            int length = sb2.length();
            if (length > 1) {
                sb2.deleteCharAt(length - 1);
            }
        }
        sb2.append("}");
        AbstractC8190i.m30867e(TAG, "GdmOceanNetScene.hash: " + sb2.toString(), new Object[0]);
        return AbstractC8189h.m30862a(sb2.toString());
    }

    public GdmOceanNetScene(String str) {
        this.wholeUrl = str;
        addCommonParam();
    }
}
