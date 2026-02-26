package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.google.firebase.remoteconfig.internal.C12249b;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import n00.AbstractC19267a;
import n00.AbstractC19277k;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p315j$.util.DesugarTimeZone;
import p315j$.util.Objects;
import p505q2.AbstractC20346a;

/* loaded from: classes.dex */
public class ConfigFetchHttpClient {

    /* renamed from: h */
    public static final Pattern f36765h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a */
    public final Context f36766a;

    /* renamed from: b */
    public final String f36767b;

    /* renamed from: c */
    public final String f36768c;

    /* renamed from: d */
    public final String f36769d;

    /* renamed from: e */
    public final String f36770e;

    /* renamed from: f */
    public final long f36771f;

    /* renamed from: g */
    public final long f36772g;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j11, long j12) {
        this.f36766a = context;
        this.f36767b = str;
        this.f36768c = str2;
        this.f36769d = m44174f(str);
        this.f36770e = str3;
        this.f36771f = j11;
        this.f36772g = j12;
    }

    /* renamed from: e */
    public static C12249b m44173e(JSONObject jSONObject, Date date) throws JSONException, FirebaseRemoteConfigClientException {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        try {
            C12249b.b bVarM44212d = C12249b.m44200l().m44212d(date);
            JSONArray jSONArray2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("entries");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                bVarM44212d = bVarM44212d.m44210b(jSONObject2);
            }
            try {
                jSONArray = jSONObject.getJSONArray("experimentDescriptions");
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                bVarM44212d = bVarM44212d.m44211c(jSONArray);
            }
            try {
                jSONObject3 = jSONObject.getJSONObject("personalizationMetadata");
            } catch (JSONException unused3) {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                bVarM44212d = bVarM44212d.m44213e(jSONObject3);
            }
            String string = jSONObject.has("templateVersion") ? jSONObject.getString("templateVersion") : null;
            if (string != null) {
                bVarM44212d.m44215g(Long.parseLong(string));
            }
            try {
                jSONArray2 = jSONObject.getJSONArray("rolloutMetadata");
            } catch (JSONException unused4) {
            }
            if (jSONArray2 != null) {
                bVarM44212d = bVarM44212d.m44214f(jSONArray2);
            }
            return bVarM44212d.m44209a();
        } catch (JSONException e11) {
            throw new FirebaseRemoteConfigClientException("Fetch failed: fetch response could not be parsed.", e11);
        }
    }

    /* renamed from: f */
    public static String m44174f(String str) {
        Matcher matcher = f36765h.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m44175a(JSONObject jSONObject) {
        try {
            return !jSONObject.get("state").equals("NO_CHANGE");
        } catch (JSONException unused) {
            return true;
        }
    }

    /* renamed from: b */
    public final String m44176b(long j11) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(DesugarTimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(j11));
    }

    /* renamed from: c */
    public final JSONObject m44177c(String str, String str2, Map map, Long l11, Map map2) throws PackageManager.NameNotFoundException, FirebaseRemoteConfigClientException {
        HashMap map3 = new HashMap();
        if (str == null) {
            throw new FirebaseRemoteConfigClientException("Fetch failed: Firebase installation id is null.");
        }
        map3.put("appInstanceId", str);
        map3.put("appInstanceIdToken", str2);
        map3.put("appId", this.f36767b);
        Locale locale = this.f36766a.getResources().getConfiguration().locale;
        map3.put("countryCode", locale.getCountry());
        int i11 = Build.VERSION.SDK_INT;
        map3.put("languageCode", locale.toLanguageTag());
        map3.put("platformVersion", Integer.toString(i11));
        map3.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.f36766a.getPackageManager().getPackageInfo(this.f36766a.getPackageName(), 0);
            if (packageInfo != null) {
                map3.put("appVersion", packageInfo.versionName);
                map3.put("appBuild", Long.toString(AbstractC20346a.m65138a(packageInfo)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map3.put(Constants.KEY_PACKAGE_NAME, this.f36766a.getPackageName());
        map3.put(Constants.KEY_SDK_VERSION, "22.1.2");
        map3.put("analyticsUserProperties", new JSONObject(map));
        if (!map2.isEmpty()) {
            map3.put("customSignals", new JSONObject(map2));
            Objects.toString(map2.keySet());
        }
        if (l11 != null) {
            map3.put("firstOpenTime", m44176b(l11.longValue()));
        }
        return new JSONObject(map3);
    }

    /* renamed from: d */
    public HttpURLConnection m44178d() {
        try {
            return (HttpURLConnection) new URL(m44180h(this.f36769d, this.f36770e)).openConnection();
        } catch (IOException e11) {
            throw new FirebaseRemoteConfigException(e11.getMessage());
        }
    }

    @Keep
    public ConfigFetchHandler.FetchResponse fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l11, Date date, Map<String, String> map3) throws FirebaseRemoteConfigException {
        m44185m(httpURLConnection, str3, str2, map2);
        try {
            try {
                m44184l(httpURLConnection, m44177c(str, str2, map, l11, map3).toString().getBytes(OConstant.UTF_8));
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    throw new FirebaseRemoteConfigServerException(responseCode, httpURLConnection.getResponseMessage());
                }
                String headerField = httpURLConnection.getHeaderField("ETag");
                JSONObject jSONObjectM44179g = m44179g(httpURLConnection);
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused) {
                }
                C12249b c12249bM44173e = m44173e(jSONObjectM44179g, date);
                return !m44175a(jSONObjectM44179g) ? ConfigFetchHandler.FetchResponse.m44167a(date, c12249bM44173e) : ConfigFetchHandler.FetchResponse.m44168b(c12249bM44173e, headerField);
            } catch (IOException | JSONException e11) {
                throw new FirebaseRemoteConfigClientException("The client had an error while calling the backend!", e11);
            }
        } finally {
        }
    }

    /* renamed from: g */
    public final JSONObject m44179g(URLConnection uRLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), OConstant.UTF_8));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int i11 = bufferedReader.read();
            if (i11 == -1) {
                return new JSONObject(sb2.toString());
            }
            sb2.append((char) i11);
        }
    }

    /* renamed from: h */
    public final String m44180h(String str, String str2) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", str, str2);
    }

    /* renamed from: i */
    public final String m44181i() {
        try {
            Context context = this.f36766a;
            byte[] bArrM61898a = AbstractC19267a.m61898a(context, context.getPackageName());
            if (bArrM61898a != null) {
                return AbstractC19277k.m61928b(bArrM61898a, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f36766a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("FirebaseRemoteConfig", "No such package: " + this.f36766a.getPackageName(), e11);
            return null;
        }
    }

    /* renamed from: j */
    public final void m44182j(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f36768c);
        httpURLConnection.setRequestProperty("X-Android-Package", this.f36766a.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m44181i());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("Content-Type", MimeType.JSON);
        httpURLConnection.setRequestProperty("Accept", MimeType.JSON);
    }

    /* renamed from: k */
    public final void m44183k(HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: l */
    public final void m44184l(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* renamed from: m */
    public final void m44185m(HttpURLConnection httpURLConnection, String str, String str2, Map map) {
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(this.f36771f));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.f36772g));
        httpURLConnection.setRequestProperty("If-None-Match", str);
        m44182j(httpURLConnection, str2);
        m44183k(httpURLConnection, map);
    }
}
