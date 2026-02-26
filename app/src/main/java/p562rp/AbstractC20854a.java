package p562rp;

import android.text.TextUtils;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmNeedLoginException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmOceanServerHeaderException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmServerStatusException;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.common.apibase.exception.AeNeedLoginException;
import com.aliexpress.common.apibase.exception.AeResultException;
import com.aliexpress.common.p085io.net.akita.exception.AkException;
import com.aliexpress.common.p085io.net.akita.exception.AkInvokeException;
import com.aliexpress.common.p085io.net.akita.exception.AkServerStatusException;
import com.aliexpress.common.util.AbstractC7861c;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.framework.manager.shipTo.City;
import com.aliexpress.framework.manager.shipTo.Region;
import com.aliexpress.framework.manager.shipTo.ShipTo;
import com.aliexpress.framework.pojo.Env;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.RateUtil;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Iterator;
import java.util.Map;
import p035b7.C3317h;
import p374ku.C18780e;

/* renamed from: rp.a */
/* loaded from: classes.dex */
public abstract class AbstractC20854a<T> extends GdmOceanNetScene<T> {
    public static boolean isAddTestContorl1 = false;
    public static int isAddTestContorl2 = -1;
    private final int API_NAME;
    private final int API_TAG;
    private final int API_VERSION;
    private final int REQUEST_TYPE;

    @Deprecated
    public AbstractC20854a(String[] strArr) {
        super(null);
        this.API_TAG = 0;
        this.API_NAME = 1;
        this.API_VERSION = 2;
        this.REQUEST_TYPE = 3;
        if (strArr != null) {
            this.apiTag = strArr[0];
            this.apiName = strArr[1];
            this.apiVersion = strArr[2];
            this.apiMethod = strArr[3];
        }
        addCommonParam();
    }

    /* renamed from: b */
    private void m66735b() {
        if (isAddTestContorl1) {
            putRequest("t", "1");
            putRequest("f", "1");
        }
        int i11 = isAddTestContorl2;
        if (i11 != -1) {
            putRequest("g", String.valueOf(i11));
        }
    }

    /* renamed from: c */
    private String m66736c() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (Map.Entry entry : this.f13900rr.f13893a.m17133c().entrySet()) {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            }
            C3317h extraHeaders = getExtraHeaders();
            if (extraHeaders != null) {
                Iterator it = extraHeaders.m15030d().iterator();
                while (it.hasNext()) {
                    String str = (String) it.next();
                    if (it.hasNext()) {
                        jSONObject.put(str, it.next());
                    }
                }
            }
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }

    /* renamed from: d */
    private void m66737d() {
        getDeserializerFactory();
    }

    /* renamed from: e */
    private void m66738e(T t11) {
        String str = getTlogBusinessModel() + ".HttpEngine";
        try {
            if (needTlogNoBusinessData(t11)) {
                AbstractC8190i.m30865c(str, String.format("no business data returned, api: %s, request params: %s", this.apiName, m66736c()), new Object[0]);
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d(str, e11, new Object[0]);
        }
    }

    /* renamed from: f */
    private void m66739f(Class cls, long j11, long j12) {
        if (cls == null || !RateUtil.m30817a(RateUtil.Rate.IMAGE_RECODE_ERR_A)) {
            return;
        }
        AbstractC8190i.m30863a("json2pojo", cls.getSimpleName() + " take time:" + (j12 - j11), new Object[0]);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public void addCommonParam() {
        putRequest(CommonUrlParts.LOCALE, Env.findLocaleWrapped());
        ShipTo shipToMo29931b = C7940a.f24493a.mo29931b();
        Region region = shipToMo29931b.getRegion();
        putRequest("_state", region != null ? region.getCode() : "");
        City city = shipToMo29931b.getCity();
        putRequest("_city", city != null ? city.getCode() : "");
        super.addCommonParam();
    }

    public InterfaceC20855b getDeserializerFactory() {
        return null;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public String getDomain() {
        if (!C18780e.m60429b().m60430a().mo30726d()) {
            String str = this.wholeUrl;
            if (str != null) {
                return str;
            }
            return getOceanDomain() + "/openapi/param2/%s/aliexpress.mobile/%s/" + getApiKey();
        }
        String string = AbstractC8160a.m30717b().getSharedPreferences(AbstractC8160a.m30717b().getPackageName(), 0).getString("mockUser", "");
        if (TextUtils.isEmpty(string)) {
            String str2 = this.wholeUrl;
            if (str2 != null) {
                return str2;
            }
            return getOceanDomain() + "/openapi/param2/%s/aliexpress.mobile/%s/" + getApiKey();
        }
        putRequest("mock", string);
        String str3 = this.wholeUrl;
        if (str3 != null) {
            return str3;
        }
        return getOceanDomain() + "/mockapi/param2/%s/aliexpress.mobile/%s/" + getApiKey();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public T getResponse() throws GdmRequestException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        m66737d();
        T t11 = (T) super.getResponse();
        if (t11 != null && getCacheTTL() == 0 && !(t11 instanceof String)) {
            m66739f(t11.getClass(), jCurrentTimeMillis, System.currentTimeMillis());
        }
        m66738e(t11);
        return t11;
    }

    public String getTlogBusinessModel() {
        return "";
    }

    public boolean needTlogNoBusinessData(T t11) {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public T request() throws GdmBaseException {
        GdmBaseException akInvokeException;
        try {
            if (C18780e.m60429b().m60430a().mo30726d()) {
                m66735b();
            }
            return (T) super.request();
        } catch (GdmBaseException e11) {
            if (e11 instanceof GdmRequestException) {
                GdmRequestException gdmRequestException = (GdmRequestException) e11;
                akInvokeException = new AkInvokeException(gdmRequestException.code, gdmRequestException.getMessage(), gdmRequestException.apiName);
            } else if (e11 instanceof GdmServerStatusException) {
                GdmServerStatusException gdmServerStatusException = (GdmServerStatusException) e11;
                akInvokeException = new AkServerStatusException(gdmServerStatusException.code, gdmServerStatusException.getMessage(), gdmServerStatusException.apiName);
                if (gdmServerStatusException.code == 401) {
                    akInvokeException.setNeedRefreshToken(true);
                }
            } else if (e11 instanceof GdmOceanServerHeaderException) {
                GdmOceanServerHeaderException gdmOceanServerHeaderException = (GdmOceanServerHeaderException) e11;
                akInvokeException = new AeResultException(gdmOceanServerHeaderException.code, gdmOceanServerHeaderException.getMessage(), gdmOceanServerHeaderException.serverErrorCode, gdmOceanServerHeaderException.apiName);
            } else {
                akInvokeException = e11 instanceof GdmNeedLoginException ? new AeNeedLoginException(e11.getMessage()) : new AkException(e11.getMessage());
            }
            akInvokeException.setTrackURL(e11.getTrackURL());
            try {
                AbstractC7861c.m29434d(akInvokeException, this);
                throw akInvokeException;
            } catch (Error unused) {
                throw akInvokeException;
            }
        }
    }

    public AbstractC20854a(String str, String str2, String str3, String str4) {
        super(str, str2, str3, str4);
        this.API_TAG = 0;
        this.API_NAME = 1;
        this.API_VERSION = 2;
        this.REQUEST_TYPE = 3;
        addCommonParam();
    }
}
