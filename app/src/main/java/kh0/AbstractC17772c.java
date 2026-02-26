package kh0;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.adjust.sdk.Constants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import jh0.C17512a;

/* renamed from: kh0.c */
/* loaded from: classes6.dex */
public abstract class AbstractC17772c {

    /* renamed from: kh0.c$a */
    public static class a {

        /* renamed from: a */
        public int f52771a = SecExceptionCode.SEC_ERROR_ORANGE;

        /* renamed from: b */
        public List f52772b;

        public a(Map map) {
            this.f52772b = null;
            this.f52772b = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                this.f52772b.add(new Pair(entry.getKey(), entry.getValue()));
            }
        }

        /* renamed from: a */
        public String m57921a() throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(C17512a.m57220h().m57224f() + "fb.do").openConnection()));
            httpURLConnection.setReadTimeout(this.f52771a);
            httpURLConnection.setConnectTimeout(this.f52771a + 5000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
            ArrayList arrayList = new ArrayList(this.f52772b.size());
            for (Pair pair : this.f52772b) {
                Object obj = pair.first;
                if (obj != null && pair.second != null) {
                    arrayList.add(String.format("%s=%s", URLEncoder.encode((String) obj, Constants.ENCODING), URLEncoder.encode((String) pair.second, Constants.ENCODING)));
                }
            }
            String strJoin = TextUtils.join("&", arrayList);
            if (strJoin.length() > 0) {
                OutputStream outputStream = httpURLConnection.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, Constants.ENCODING));
                bufferedWriter.write(strJoin);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
            }
            return AbstractC17772c.m57920f(httpURLConnection.getInputStream(), httpURLConnection.getContentLength());
        }
    }

    /* renamed from: b */
    public static void m57916b(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: c */
    public static final String m57917c(String str) {
        try {
            return URLEncoder.encode(str, Constants.ENCODING);
        } catch (UnsupportedEncodingException e11) {
            Log.e("ok_android_sdk", e11.getLocalizedMessage());
            return null;
        }
    }

    /* renamed from: d */
    public static final String m57918d(Map map) {
        if (map != null && map.containsKey("method") && map.containsKey("application_key")) {
            return new a(map).m57921a();
        }
        return null;
    }

    /* renamed from: e */
    public static final Bundle m57919e(String str) {
        Bundle bundle = new Bundle();
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit.length > 1) {
            for (String str2 : strArrSplit[1].split("[&#]")) {
                String[] strArrSplit2 = str2.split("=");
                bundle.putString(URLDecoder.decode(strArrSplit2[0]), strArrSplit2.length > 1 ? URLDecoder.decode(strArrSplit2[1]) : null);
            }
        }
        return bundle;
    }

    /* renamed from: f */
    public static String m57920f(InputStream inputStream, int i11) throws IOException {
        int i12;
        StringBuilder sb2 = new StringBuilder(Math.max(i11, 128));
        char[] cArr = new char[4096];
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, Constants.ENCODING);
        do {
            try {
                i12 = inputStreamReader.read(cArr, 0, 4096);
                if (i12 > 0) {
                    sb2.append(cArr, 0, i12);
                }
            } catch (Throwable th2) {
                m57916b(inputStreamReader);
                throw th2;
            }
        } while (i12 >= 0);
        m57916b(inputStreamReader);
        return sb2.toString();
    }
}
