package mtopsdk.mtop.domain;

import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import mb0.InterfaceC19086a;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.AbstractC19227a;
import mtopsdk.mtop.util.C19231e;
import org.json.JSONArray;
import org.json.JSONObject;
import ya0.AbstractC23171c;

/* loaded from: classes3.dex */
public class MtopResponse implements Serializable, InterfaceC19086a {
    private static final String SHARP = "::";
    private static final String TAG = "mtopsdk.MtopResponse";
    private static final long serialVersionUID = 1566423746968673499L;
    private String api;
    private byte[] bytedata;

    @Deprecated
    private byte[] data;
    private JSONObject dataJsonObject;
    private Map<String, List<String>> headerFields;
    public String mappingCode;
    public String mappingCodeSuffix;
    private C19231e mtopStat;
    private int responseCode;

    @Deprecated
    private String[] ret;
    private String retCode;
    private String retMsg;

    /* renamed from: v */
    private String f56125v;
    private volatile boolean bParsed = false;
    private ResponseSource responseSource = ResponseSource.NETWORK_REQUEST;

    public enum ResponseSource {
        FRESH_CACHE,
        EXPIRED_CACHE,
        NETWORK_REQUEST
    }

    public MtopResponse() {
    }

    public String getApi() {
        if (this.api == null && !this.bParsed) {
            parseJsonByte();
        }
        return this.api;
    }

    public byte[] getBytedata() {
        return this.bytedata;
    }

    @Deprecated
    public byte[] getData() {
        return this.data;
    }

    public JSONObject getDataJsonObject() {
        if (this.dataJsonObject == null && !this.bParsed) {
            parseJsonByte();
        }
        return this.dataJsonObject;
    }

    public String getFullKey() {
        if (AbstractC23171c.m73456c(this.api) || AbstractC23171c.m73456c(this.f56125v)) {
            return null;
        }
        return AbstractC23171c.m73455b(this.api, this.f56125v);
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.headerFields;
    }

    public String getMappingCode() {
        return this.mappingCode;
    }

    public C19231e getMtopStat() {
        return this.mtopStat;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public String getResponseLog() {
        StringBuilder sb2 = new StringBuilder(128);
        try {
            sb2.append("MtopResponse[ api=");
            sb2.append(this.api);
            sb2.append(",v=");
            sb2.append(this.f56125v);
            sb2.append(",retCode=");
            sb2.append(this.retCode);
            sb2.append(",retMsg=");
            sb2.append(this.retMsg);
            sb2.append(",mappingCode=");
            sb2.append(this.mappingCode);
            sb2.append(",mappingCodeSuffix=");
            sb2.append(this.mappingCodeSuffix);
            sb2.append(",ret=");
            sb2.append(Arrays.toString(this.ret));
            sb2.append(",responseCode=");
            sb2.append(this.responseCode);
            sb2.append(",headerFields=");
            sb2.append(this.headerFields);
            sb2.append("]");
            return sb2.toString();
        } catch (Throwable unused) {
            if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m61546d(TAG, "[getResponseLog]MtopResponse get log error, api=" + this.api + ",v=" + this.f56125v);
            }
            return super.toString();
        }
    }

    @Deprecated
    public String[] getRet() {
        if (this.ret == null && !this.bParsed) {
            parseJsonByte();
        }
        return this.ret;
    }

    public String getRetCode() {
        return this.retCode;
    }

    public String getRetMsg() {
        if (this.retMsg == null && !this.bParsed) {
            parseJsonByte();
        }
        return this.retMsg;
    }

    public ResponseSource getSource() {
        return this.responseSource;
    }

    public String getV() {
        if (this.f56125v == null && !this.bParsed) {
            parseJsonByte();
        }
        return this.f56125v;
    }

    public boolean is41XResult() {
        return AbstractC19227a.m61655c(getRetCode());
    }

    public boolean isApiLockedAndRequestQueued() {
        return 420 == this.responseCode && "FAIL_SYS_REQUEST_QUEUED".equalsIgnoreCase(getRetCode());
    }

    public boolean isApiLockedResult() {
        return 420 == this.responseCode || AbstractC19227a.m61656d(getRetCode());
    }

    public boolean isApiSuccess() {
        return AbstractC19227a.m61664l(getRetCode()) && getBytedata() != null;
    }

    public boolean isExpiredRequest() {
        return AbstractC19227a.m61657e(getRetCode());
    }

    @Deprecated
    public boolean isIllegelSign() {
        return AbstractC19227a.m61658f(getRetCode());
    }

    public boolean isMtopSdkError() {
        return AbstractC19227a.m61659g(getRetCode());
    }

    public boolean isMtopServerError() {
        return AbstractC19227a.m61660h(getRetCode());
    }

    public boolean isNetworkError() {
        return AbstractC19227a.m61661i(getRetCode());
    }

    public boolean isNoNetwork() {
        return AbstractC19227a.m61662j(getRetCode());
    }

    public boolean isSessionInvalid() {
        return AbstractC19227a.m61663k(getRetCode());
    }

    @Deprecated
    public boolean isSystemError() {
        return AbstractC19227a.m61665m(getRetCode());
    }

    /* JADX WARN: Finally extract failed */
    public void parseJsonByte() {
        String[] strArrSplit;
        if (this.bParsed) {
            return;
        }
        synchronized (this) {
            try {
                if (this.bParsed) {
                    return;
                }
                byte[] bArr = this.bytedata;
                if (bArr == null || bArr.length == 0) {
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.ErrorEnable)) {
                        TBSdkLog.m61546d(TAG, "[parseJsonByte]MtopResponse bytedata is blank,api=" + this.api + ",v=" + this.f56125v);
                    }
                    if (AbstractC23171c.m73456c(this.retCode)) {
                        this.retCode = "ANDROID_SYS_JSONDATA_BLANK";
                    }
                    if (AbstractC23171c.m73456c(this.retMsg)) {
                        this.retMsg = "返回JSONDATA为空";
                    }
                    this.bParsed = true;
                    return;
                }
                try {
                    String str = new String(bArr);
                    if (TBSdkLog.m61552j(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m61544b(TAG, "[parseJsonByte]MtopResponse bytedata : " + str);
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    if (this.api == null) {
                        this.api = jSONObject.getString(MtopJSBridge.MtopJSParam.API);
                    }
                    if (this.f56125v == null) {
                        this.f56125v = jSONObject.getString(MtopJSBridge.MtopJSParam.f38572V);
                    }
                    JSONArray jSONArray = jSONObject.getJSONArray(ANetBridge.RESULT_KEY);
                    int length = jSONArray.length();
                    this.ret = new String[length];
                    for (int i11 = 0; i11 < length; i11++) {
                        this.ret[i11] = jSONArray.getString(i11);
                    }
                    if (length > 0) {
                        String str2 = this.ret[0];
                        if (AbstractC23171c.m73458e(str2) && (strArrSplit = str2.split("::")) != null && strArrSplit.length > 1) {
                            if (AbstractC23171c.m73456c(this.retCode)) {
                                this.retCode = strArrSplit[0];
                            }
                            if (AbstractC23171c.m73456c(this.retMsg)) {
                                this.retMsg = strArrSplit[1];
                            }
                        }
                    }
                    this.dataJsonObject = jSONObject.optJSONObject("data");
                } catch (Throwable th2) {
                    try {
                        C19231e c19231e = this.mtopStat;
                        TBSdkLog.m61561s(TAG, c19231e != null ? c19231e.f56217V : null, "[parseJsonByte] parse bytedata error ,api=" + this.api + ",v=" + this.f56125v, th2);
                        if (AbstractC23171c.m73456c(this.retCode)) {
                            this.retCode = "ANDROID_SYS_JSONDATA_PARSE_ERROR";
                        }
                        if (AbstractC23171c.m73456c(this.retMsg)) {
                            this.retMsg = "解析JSONDATA错误";
                        }
                    } finally {
                        this.bParsed = true;
                    }
                }
                this.bParsed = true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public void setApi(String str) {
        this.api = str;
    }

    public void setBytedata(byte[] bArr) {
        this.bytedata = bArr;
    }

    @Deprecated
    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public void setDataJsonObject(JSONObject jSONObject) {
        this.dataJsonObject = jSONObject;
    }

    public void setHeaderFields(Map<String, List<String>> map) {
        this.headerFields = map;
    }

    public void setMtopStat(C19231e c19231e) {
        this.mtopStat = c19231e;
    }

    public void setResponseCode(int i11) {
        this.responseCode = i11;
    }

    @Deprecated
    public void setRet(String[] strArr) {
        this.ret = strArr;
    }

    public void setRetCode(String str) {
        this.retCode = str;
    }

    public void setRetMsg(String str) {
        this.retMsg = str;
    }

    public void setSource(ResponseSource responseSource) {
        this.responseSource = responseSource;
    }

    public void setV(String str) {
        this.f56125v = str;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        try {
            sb2.append("MtopResponse[ api=");
            sb2.append(this.api);
            sb2.append(",v=");
            sb2.append(this.f56125v);
            sb2.append(",retCode=");
            sb2.append(this.retCode);
            sb2.append(",retMsg=");
            sb2.append(this.retMsg);
            sb2.append(",mappingCode=");
            sb2.append(this.mappingCode);
            sb2.append(",mappingCodeSuffix=");
            sb2.append(this.mappingCodeSuffix);
            sb2.append(",ret=");
            sb2.append(Arrays.toString(this.ret));
            sb2.append(",data=");
            sb2.append(this.dataJsonObject);
            sb2.append(",responseCode=");
            sb2.append(this.responseCode);
            sb2.append(",headerFields=");
            sb2.append(this.headerFields);
            sb2.append(",bytedata=");
            byte[] bArr = this.bytedata;
            sb2.append(bArr == null ? null : new String(bArr));
            sb2.append("]");
            return sb2.toString();
        } catch (Throwable th2) {
            th2.printStackTrace();
            return super.toString();
        }
    }

    public MtopResponse(String str, String str2) {
        this.retCode = str;
        this.retMsg = str2;
    }

    public MtopResponse(String str, String str2, String str3, String str4) {
        this.api = str;
        this.f56125v = str2;
        this.retCode = str3;
        this.retMsg = str4;
    }
}
