package android.taobao.windvane.jsbridge.api;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVResult;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.model.ExperimentCognationPO;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import com.taobao.orange.OConstant;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import p172e.AbstractC14100a;
import p235g0.AbstractC14664e;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class WVCookie extends WVApiPlugin {
    private static final String TAG = "WVCookie";

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, String str2, WVCallBackContext wVCallBackContext) throws JSONException, UnsupportedEncodingException {
        if ("readCookies".equals(str)) {
            readCookies(wVCallBackContext, str2);
            return true;
        }
        if ("writeCookies".equals(str)) {
            writeCookies(wVCallBackContext, str2);
            return true;
        }
        if ("read".equals(str)) {
            read(wVCallBackContext, str2);
            return true;
        }
        if (!"write".equals(str)) {
            return false;
        }
        write(wVCallBackContext, str2);
        return true;
    }

    public void read(WVCallBackContext wVCallBackContext, String str) throws JSONException, UnsupportedEncodingException {
        String string;
        WVResult wVResult = new WVResult();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, OConstant.UTF_8);
            } catch (Exception unused) {
                AbstractC14671l.m51722d("WVCookie", "readCookies: param decode error, param=" + str);
            }
            try {
                string = new JSONObject(str).getString("url");
            } catch (JSONException unused2) {
                AbstractC14671l.m51722d("WVCookie", "readCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String strM49805a = AbstractC14100a.m49805a(string);
        if (strM49805a == null) {
            AbstractC14671l.m51739u("WVCookie", "readCookies: cookieStr is null");
            strM49805a = "";
        }
        String[] strArrSplit = strM49805a.replace("\"", "\\\\\"").split(FixedSizeBlockingDeque.SEPERATOR_1);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (String str2 : strArrSplit) {
            String[] strArrSplit2 = str2.split("=");
            if (strArrSplit2 != null && strArrSplit2.length > 1) {
                try {
                    jSONObject2.put(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
        try {
            if (!AbstractC14664e.m51691b()) {
                jSONObject.put("values", jSONObject2);
            }
            jSONObject.put("value", jSONObject2);
        } catch (JSONException e12) {
            e12.printStackTrace();
        }
        wVResult.addData("value", jSONObject);
        wVCallBackContext.success(wVResult);
    }

    public void readCookies(WVCallBackContext wVCallBackContext, String str) throws JSONException, UnsupportedEncodingException {
        String string;
        WVResult wVResult = new WVResult();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, OConstant.UTF_8);
            } catch (Exception unused) {
                AbstractC14671l.m51722d("WVCookie", "readCookies: param decode error, param=" + str);
            }
            try {
                string = new JSONObject(str).getString("url");
            } catch (JSONException unused2) {
                AbstractC14671l.m51722d("WVCookie", "readCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String strM49805a = AbstractC14100a.m49805a(string);
        if (strM49805a == null) {
            AbstractC14671l.m51739u("WVCookie", "readCookies: cookieStr is null");
            strM49805a = "";
        }
        String strReplace = strM49805a.replace("\"", "\\\\\"");
        strReplace.split(FixedSizeBlockingDeque.SEPERATOR_1);
        wVResult.addData("value", strReplace);
        wVCallBackContext.success(wVResult);
    }

    public void write(WVCallBackContext wVCallBackContext, String str) throws JSONException, UnsupportedEncodingException {
        String string;
        WVResult wVResult = new WVResult();
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, OConstant.UTF_8);
            } catch (Exception unused) {
                AbstractC14671l.m51722d("WVCookie", "writeCookies: param decode error, param=" + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string2 = jSONObject.getString(next);
                    sb2.append(next);
                    sb2.append("=");
                    sb2.append(string2);
                    if (itKeys.hasNext()) {
                        sb2.append("; ");
                    }
                }
                string = jSONObject.getString(ExperimentCognationPO.TYPE_DOMAIN);
            } catch (JSONException unused2) {
                AbstractC14671l.m51722d("WVCookie", "writeCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String string3 = sb2.toString();
        if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string)) {
            AbstractC14100a.m49807c(string, string3);
            wVCallBackContext.success(wVResult);
            return;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51739u("WVCookie", "writeCookies: Illegal param: cookieStr=" + string3 + ";domain=" + string);
        }
        wVCallBackContext.error(wVResult);
    }

    public void writeCookies(WVCallBackContext wVCallBackContext, String str) throws JSONException, UnsupportedEncodingException {
        String string;
        WVResult wVResult = new WVResult();
        StringBuilder sb2 = new StringBuilder();
        if (TextUtils.isEmpty(str)) {
            string = null;
        } else {
            try {
                str = URLDecoder.decode(str, OConstant.UTF_8);
            } catch (Exception unused) {
                AbstractC14671l.m51722d("WVCookie", "writeCookies: param decode error, param=" + str);
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                String string2 = jSONObject.getString("name");
                String string3 = jSONObject.getString("value");
                try {
                    string3 = URLEncoder.encode(string3, OConstant.UTF_8);
                } catch (UnsupportedEncodingException unused2) {
                    AbstractC14671l.m51722d("WVCookie", "writeCookies: URLEncoder.encode error: value=" + string3);
                }
                string = jSONObject.getString(ExperimentCognationPO.TYPE_DOMAIN);
                String strOptString = jSONObject.optString("expires");
                String strOptString2 = jSONObject.optString("path");
                String strOptString3 = jSONObject.optString("secure");
                sb2.append(string2);
                sb2.append("=");
                sb2.append(string3);
                sb2.append("; ");
                sb2.append("Domain=");
                sb2.append(string);
                if (!TextUtils.isEmpty(strOptString2)) {
                    sb2.append("; ");
                    sb2.append("Path=");
                    sb2.append(strOptString2);
                }
                if (!TextUtils.isEmpty(strOptString)) {
                    sb2.append("; ");
                    sb2.append("Expires=");
                    sb2.append(strOptString);
                }
                if (!TextUtils.isEmpty(strOptString3)) {
                    sb2.append("; ");
                    sb2.append("Secure");
                }
            } catch (JSONException unused3) {
                AbstractC14671l.m51722d("WVCookie", "writeCookies: param parse to JSON error, param=" + str);
                wVResult.setResult("HY_PARAM_ERR");
                wVCallBackContext.error(wVResult);
                return;
            }
        }
        String string4 = sb2.toString();
        if (!TextUtils.isEmpty(string4) && !TextUtils.isEmpty(string)) {
            AbstractC14100a.m49807c(string, string4);
            wVCallBackContext.success(wVResult);
            return;
        }
        if (AbstractC14671l.m51726h()) {
            AbstractC14671l.m51739u("WVCookie", "writeCookies: Illegal param: cookieStr=" + string4 + ";domain=" + string);
        }
        wVCallBackContext.error(wVResult);
    }
}
