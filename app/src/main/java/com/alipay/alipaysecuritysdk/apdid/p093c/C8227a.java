package com.alipay.alipaysecuritysdk.apdid.p093c;

import android.content.Context;
import com.adjust.sdk.Constants;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alipay.alipaysecuritysdk.apdid.p091a.C8222a;
import com.alipay.alipaysecuritysdk.apdid.p097g.C8244d;
import com.alipay.alipaysecuritysdk.common.p103c.C8256b;
import com.alipay.alipaysecuritysdk.common.p105e.C8267e;
import com.alipay.alipaysecuritysdk.common.p105e.C8268f;
import com.google.firebase.perf.network.FirebasePerfHttpClient;
import com.taobao.orange.OConstant;
import java.net.URL;
import java.net.URLEncoder;
import org.apache.http.HttpResponse;
import org.apache.http.HttpVersion;
import org.apache.http.client.HttpClient;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.ClientConnectionManager;
import org.apache.http.conn.scheme.PlainSocketFactory;
import org.apache.http.conn.scheme.Scheme;
import org.apache.http.conn.scheme.SchemeRegistry;
import org.apache.http.conn.ssl.SSLSocketFactory;
import org.apache.http.impl.client.DefaultHttpClient;
import org.apache.http.impl.conn.tsccm.ThreadSafeClientConnManager;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;
import org.apache.http.params.HttpProtocolParams;
import org.apache.http.util.EntityUtils;

/* renamed from: com.alipay.alipaysecuritysdk.apdid.c.a */
/* loaded from: classes.dex */
public final class C8227a {

    /* renamed from: a */
    private static String f25338a = "";

    /* renamed from: a */
    public static void m30946a(Context context, final String str, final String str2) {
        if (context == null) {
            return;
        }
        try {
            String strM30989c = C8244d.m30989c(context);
            if (strM30989c != null && !strM30989c.equals("")) {
                f25338a = "https://" + strM30989c + "/postToken.json";
                final String packageName = context.getPackageName();
                m30948b(str, packageName, str2);
                if (C8267e.m31132c(str) && C8267e.m31132c(str2)) {
                    return;
                }
                C8268f.m31135a().m31137b(new Runnable() { // from class: com.alipay.alipaysecuritysdk.apdid.c.a.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        C8227a.m30947a(str, packageName, str2);
                    }
                });
            }
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
        }
    }

    /* renamed from: b */
    private static String m30948b(String str, String str2, String str3) {
        String host;
        try {
            host = new URL(C8222a.m30936a().gateway).getHost();
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
            host = "";
        }
        return f25338a + "?tk=" + URLEncoder.encode(str, OConstant.UTF_8) + "&ck=" + URLEncoder.encode(str3, OConstant.UTF_8) + "&app=" + str2 + "&t=" + System.currentTimeMillis() + "&host=" + host;
    }

    /* renamed from: a */
    private static HttpClient m30945a(HttpParams httpParams) {
        try {
            HttpProtocolParams.setVersion(httpParams, HttpVersion.HTTP_1_1);
            HttpProtocolParams.setContentCharset(httpParams, Constants.ENCODING);
            SchemeRegistry schemeRegistry = new SchemeRegistry();
            schemeRegistry.register(new Scheme(OConstant.HTTP, PlainSocketFactory.getSocketFactory(), 80));
            schemeRegistry.register(new Scheme("https", SSLSocketFactory.getSocketFactory(), com.taobao.accs.common.Constants.PORT));
            return new DefaultHttpClient(new ThreadSafeClientConnManager(httpParams, schemeRegistry), httpParams);
        } catch (Exception e11) {
            DefaultHttpClient defaultHttpClient = new DefaultHttpClient(httpParams);
            C8256b.m31038a("SEC_SDK-apdid", "send agent request, create https socket error.create default socket.", e11);
            return defaultHttpClient;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m30947a(String str, String str2, String str3) {
        ClientConnectionManager connectionManager;
        Integer numValueOf = Integer.valueOf(SnsAuthErrorInfo.VK_AUTH_FAILED_GET_TOKEN_FAILED);
        HttpClient httpClient = null;
        try {
        } catch (Exception e11) {
            C8256b.m31039a("SEC_SDK-apdid", e11);
        }
        try {
            try {
                BasicHttpParams basicHttpParams = new BasicHttpParams();
                basicHttpParams.setParameter("http.connection.timeout", numValueOf);
                basicHttpParams.setParameter("http.socket.timeout", numValueOf);
                System.currentTimeMillis();
                HttpClient httpClientM30945a = m30945a(basicHttpParams);
                HttpResponse httpResponseExecute = FirebasePerfHttpClient.execute(httpClientM30945a, new HttpGet(m30948b(str, str2, str3)));
                if (httpResponseExecute.getStatusLine().getStatusCode() == 200) {
                    EntityUtils.toString(httpResponseExecute.getEntity());
                } else {
                    httpResponseExecute.getStatusLine().getStatusCode();
                    httpResponseExecute.getStatusLine().getReasonPhrase();
                }
                connectionManager = httpClientM30945a.getConnectionManager();
            } catch (Exception e12) {
                C8256b.m31039a("SEC_SDK-apdid", e12);
                if (0 != 0 && (connectionManager = httpClient.getConnectionManager()) != null) {
                }
            }
            if (connectionManager != null) {
                connectionManager.shutdown();
            }
            System.currentTimeMillis();
        } catch (Throwable th2) {
            if (0 != 0) {
                try {
                    ClientConnectionManager connectionManager2 = httpClient.getConnectionManager();
                    if (connectionManager2 != null) {
                        connectionManager2.shutdown();
                    }
                } catch (Exception e13) {
                    C8256b.m31039a("SEC_SDK-apdid", e13);
                }
            }
            throw th2;
        }
    }
}
