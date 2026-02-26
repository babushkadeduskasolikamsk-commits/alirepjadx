package tc;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.alibaba.p065ut.abtest.UTABEnvironment;
import com.alibaba.p065ut.abtest.pipeline.Response;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import mc.C19089b;
import mc.InterfaceC19088a;
import org.json.JSONObject;
import p551rc.AbstractC20726b;
import p551rc.AbstractC20727c;
import p551rc.AbstractC20728d;
import p643uc.C22200b;

/* renamed from: tc.b */
/* loaded from: classes4.dex */
public class C21837b implements InterfaceC21836a {

    /* renamed from: a */
    public C21839d f64863a;

    /* renamed from: b */
    public C22200b f64864b = new C22200b();

    @Override // tc.InterfaceC21836a
    /* renamed from: a */
    public Response mo69776a(C21838c c21838c) {
        Response responseM69778c;
        try {
            responseM69778c = m69778c(c21838c);
        } catch (Throwable th2) {
            th = th2;
            responseM69778c = null;
        }
        try {
            AbstractC20728d.m66348f("PipelineServiceImpl", "executeRequest complete, response=" + responseM69778c);
            return responseM69778c;
        } catch (Throwable th3) {
            th = th3;
            AbstractC20728d.m66351i("PipelineServiceImpl", "executeRequest failure." + th.getMessage(), th);
            if (responseM69778c != null) {
                return responseM69778c;
            }
            Response response = new Response();
            response.setSuccess(false);
            response.setCode(40000);
            response.setMessage(th.getMessage());
            return response;
        }
    }

    /* renamed from: b */
    public final String m69777b() {
        UTABEnvironment uTABEnvironmentM61197f = C19089b.m61191i().m61197f();
        return (uTABEnvironmentM61197f == null || uTABEnvironmentM61197f == UTABEnvironment.Product) ? "https://abtest.alibaba.com" : uTABEnvironmentM61197f == UTABEnvironment.Prepare ? "http://preabtest.alibaba-inc.com" : uTABEnvironmentM61197f == UTABEnvironment.Daily ? "http://abtest-daily.tmall.net" : "https://abtest.alibaba.com";
    }

    /* renamed from: c */
    public final Response m69778c(C21838c c21838c) throws Throwable {
        Closeable closeable;
        DataOutputStream dataOutputStream;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Response response = new Response();
        DataOutputStream dataOutputStream2 = null;
        try {
            URL url = new URL(m69777b() + c21838c.m69791m());
            AbstractC20728d.m66348f("PipelineServiceImpl", "sendRequest. request=" + c21838c + ", requestUrl=" + url);
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            if (httpURLConnection instanceof HttpsURLConnection) {
                if (this.f64863a == null && !TextUtils.isEmpty(url.getHost())) {
                    this.f64863a = new C21839d(url.getHost());
                }
                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(this.f64863a);
            }
            httpURLConnection.setRequestProperty("Charset", InterfaceC19088a.f55571a.name());
            httpURLConnection.setRequestProperty("Content-Type", MimeType.FORM);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            if (c21838c.m69785g() != null) {
                for (Map.Entry entry : c21838c.m69785g().entrySet()) {
                    if (entry.getValue() == null) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), "");
                    } else {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
            }
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setConnectTimeout(15000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setRequestMethod("POST");
            String strM70727a = this.f64864b.m70727a(httpURLConnection, c21838c);
            if (strM70727a == null || strM70727a.length() <= 0) {
                dataOutputStream = null;
            } else {
                String str = "requestBody=" + strM70727a;
                httpURLConnection.setRequestProperty("Content-Length", String.valueOf(str.length()));
                dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    dataOutputStream.writeBytes(str);
                    dataOutputStream.flush();
                } catch (Throwable th2) {
                    th = th2;
                    closeable = null;
                    dataOutputStream2 = dataOutputStream;
                    AbstractC20726b.m66335a(dataOutputStream2);
                    AbstractC20726b.m66335a(closeable);
                    throw th;
                }
            }
            response.setHttpResponseCode(httpURLConnection.getResponseCode());
            if (response.getHttpResponseCode() != 200) {
                AbstractC20728d.m66350h("PipelineServiceImpl", "request returned http code " + response.getHttpResponseCode());
                AbstractC20726b.m66335a(dataOutputStream);
                AbstractC20726b.m66335a(null);
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            response.setByteData(AbstractC20726b.m66337c(inputStream));
            String str2 = new String(response.getByteData(), Constants.ENCODING);
            if (AbstractC20728d.m66346d()) {
                AbstractC20728d.m66348f("PipelineServiceImpl", "responseString=" + str2 + ", request=" + c21838c);
            }
            JSONObject jSONObject = new JSONObject(str2);
            if (TextUtils.equals("sm", jSONObject.optString("rgv587_flag"))) {
                response.setSuccess(false);
                response.setCode(SnsAuthErrorInfo.FACEBOOK_AUTH_FAILED_GET_TOKEN_FAILED);
                response.setMessage("rgv587_flag");
            } else {
                response.setSuccess(jSONObject.optBoolean("success"));
                response.setCode(jSONObject.optInt("code"));
                response.setMessage(jSONObject.optString("info"));
                response.setDataJsonObject(jSONObject.optJSONObject("data"));
                if (response.getDataJsonObject() != null) {
                    if (c21838c.m69789k() != null) {
                        response.setData(AbstractC20727c.m66338a(response.getDataJsonObject().toString(), c21838c.m69789k()));
                    } else if (c21838c.m69790l() != null) {
                        response.setData(AbstractC20727c.m66339b(response.getDataJsonObject().toString(), c21838c.m69790l()));
                    }
                }
            }
            AbstractC20726b.m66335a(dataOutputStream);
            AbstractC20726b.m66335a(inputStream);
            if (!AbstractC20728d.m66346d()) {
                AbstractC20728d.m66348f("PipelineServiceImpl", "The request ended and it took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " milliseconds.");
                return response;
            }
            AbstractC20728d.m66348f("PipelineServiceImpl", "The request ended and it took " + (System.currentTimeMillis() - jCurrentTimeMillis) + " milliseconds. request=" + c21838c);
            return response;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
        }
    }
}
