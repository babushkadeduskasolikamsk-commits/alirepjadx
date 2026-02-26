package com.p117my.tracker.obfuscated;

import com.alibaba.wireless.security.SecExceptionCode;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* renamed from: com.my.tracker.obfuscated.r */
/* loaded from: classes5.dex */
public final class C12711r extends AbstractC12719t<String> {
    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.String] */
    @Override // com.p117my.tracker.obfuscated.AbstractC12719t
    /* renamed from: a */
    public AbstractC12719t.b<String> mo46050a(String str) {
        Throwable th2;
        HttpURLConnection httpURLConnection;
        AbstractC12719t.b<String> bVarM46422c = AbstractC12719t.b.m46422c();
        BufferedReader bufferedReader = null;
        try {
            C12728v0.m46439a("HttpGetRequest: send request to " + str);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setConnectTimeout(SecExceptionCode.SEC_ERROR_ORANGE);
                httpURLConnection.setReadTimeout(SecExceptionCode.SEC_ERROR_ORANGE);
                httpURLConnection.setRequestMethod("GET");
                int responseCode = httpURLConnection.getResponseCode();
                C12728v0.m46439a("HttpGetRequest: response received with response code: " + responseCode);
                bVarM46422c.f38355a = responseCode == 200;
                try {
                    C12728v0.m46439a("HttpGetRequest: processing server response");
                    BufferedReader bufferedReader2 = bVarM46422c.f38355a ? new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream())) : new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    }
                    if (sb2.length() > 0) {
                        bVarM46422c.f38356b = sb2.toString();
                    } else {
                        C12728v0.m46439a("HttpGetRequest: response data is empty");
                    }
                    bufferedReader2.close();
                    httpURLConnection.disconnect();
                    return bVarM46422c;
                } catch (Throwable th3) {
                    if (0 != 0) {
                        bufferedReader.close();
                    }
                    throw th3;
                }
            } catch (Throwable th4) {
                th2 = th4;
                try {
                    C12728v0.m46440a("HttpGetRequest: error", th2);
                    bVarM46422c.f38355a = false;
                    bVarM46422c.f38357c = "HttpGetRequest: error while sending data";
                    return bVarM46422c;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th5) {
            th2 = th5;
            httpURLConnection = null;
        }
    }
}
