package x30;

import android.taobao.windvane.jsbridge.utils.WVUtils;
import com.adjust.sdk.Constants;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import t30.C21734g;

/* renamed from: x30.a */
/* loaded from: classes.dex */
public class C22900a {

    /* renamed from: a */
    public final String f67808a;

    /* renamed from: b */
    public final Map f67809b;

    /* renamed from: c */
    public final Map f67810c = new HashMap();

    public C22900a(String str, Map map) {
        this.f67808a = str;
        this.f67809b = map;
    }

    /* renamed from: a */
    public final String m72553a(Map map) {
        StringBuilder sb2 = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb2.append((String) entry.getKey());
        sb2.append("=");
        sb2.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), Constants.ENCODING) : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb2.append("&");
            sb2.append((String) entry2.getKey());
            sb2.append("=");
            sb2.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), Constants.ENCODING) : "");
        }
        return sb2.toString();
    }

    /* renamed from: b */
    public final String m72554b(String str, Map map) {
        String strM72553a = m72553a(map);
        if (strM72553a.isEmpty()) {
            return str;
        }
        if (!str.contains(WVUtils.URL_DATA_CHAR)) {
            return str + WVUtils.URL_DATA_CHAR + strM72553a;
        }
        if (!str.endsWith("&")) {
            strM72553a = "&" + strM72553a;
        }
        return str + strM72553a;
    }

    /* renamed from: c */
    public C22902c m72555c() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        CrashlyticsWorkers.m43373d();
        InputStream inputStream = null;
        String strM72557e = null;
        inputStream = null;
        try {
            String strM72554b = m72554b(this.f67808a, this.f67809b);
            C21734g.m69545f().m69553i("GET Request URL: " + strM72554b);
            httpsURLConnection = (HttpsURLConnection) new URL(strM72554b).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : this.f67810c.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strM72557e = m72557e(inputStream2);
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new C22902c(responseCode, strM72557e);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
            httpsURLConnection = null;
        }
    }

    /* renamed from: d */
    public C22900a m72556d(String str, String str2) {
        this.f67810c.put(str, str2);
        return this;
    }

    /* renamed from: e */
    public final String m72557e(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, Constants.ENCODING));
        char[] cArr = new char[8192];
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i11 = bufferedReader.read(cArr);
            if (i11 == -1) {
                return sb2.toString();
            }
            sb2.append(cArr, 0, i11);
        }
    }
}
