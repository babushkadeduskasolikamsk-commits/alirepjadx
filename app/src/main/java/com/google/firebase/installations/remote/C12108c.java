package com.google.firebase.installations.remote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.google.firebase.installations.remote.InstallationResponse;
import com.google.firebase.installations.remote.TokenResult;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d00.AbstractC13910m;
import i10.AbstractC15274l;
import i40.InterfaceC15313h;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import k40.InterfaceC17676b;
import n00.AbstractC19267a;
import n00.AbstractC19277k;
import n40.C19387a;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.firebase.installations.remote.c */
/* loaded from: classes.dex */
public class C12108c {

    /* renamed from: d */
    public static final Pattern f36523d = Pattern.compile("[0-9]+s");

    /* renamed from: e */
    public static final Charset f36524e = Charset.forName(Constants.ENCODING);

    /* renamed from: a */
    public final Context f36525a;

    /* renamed from: b */
    public final InterfaceC17676b f36526b;

    /* renamed from: c */
    public final C19387a f36527c = new C19387a();

    public C12108c(Context context, InterfaceC17676b interfaceC17676b) {
        this.f36525a = context;
        this.f36526b = interfaceC17676b;
    }

    /* renamed from: a */
    public static String m43602a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = AVFSCacheConstants.COMMA_SEP + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* renamed from: b */
    public static JSONObject m43603b(String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put(com.taobao.accs.common.Constants.KEY_SDK_VERSION, "a:18.0.0");
            return jSONObject;
        } catch (JSONException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: c */
    public static JSONObject m43604c() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(com.taobao.accs.common.Constants.KEY_SDK_VERSION, "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e11) {
            throw new IllegalStateException(e11);
        }
    }

    /* renamed from: h */
    public static byte[] m43605h(JSONObject jSONObject) {
        return jSONObject.toString().getBytes(Constants.ENCODING);
    }

    /* renamed from: i */
    public static boolean m43606i(int i11) {
        return i11 >= 200 && i11 < 300;
    }

    /* renamed from: j */
    public static void m43607j() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* renamed from: k */
    public static void m43608k(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        if (TextUtils.isEmpty(m43610o(httpURLConnection))) {
            return;
        }
        m43602a(str, str2, str3);
    }

    /* renamed from: m */
    public static long m43609m(String str) {
        AbstractC13910m.m49325b(f36523d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* renamed from: o */
    public static String m43610o(HttpURLConnection httpURLConnection) throws IOException {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f36524e));
        try {
            try {
                StringBuilder sb2 = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb2.append(line);
                    sb2.append('\n');
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb2);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
                bufferedReader.close();
                return null;
            } catch (Throwable th2) {
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                throw th2;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    /* renamed from: s */
    public static void m43611s(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: d */
    public InstallationResponse m43612d(String str, String str2, String str3, String str4, String str5) {
        int responseCode;
        InstallationResponse installationResponseM43617n;
        if (!this.f36527c.m62126b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlM43615g = m43615g(String.format("projects/%s/installations", str3));
        for (int i11 = 0; i11 <= 1; i11++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM43616l = m43616l(urlM43615g, str);
            try {
                try {
                    httpURLConnectionM43616l.setRequestMethod("POST");
                    httpURLConnectionM43616l.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM43616l.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m43619q(httpURLConnectionM43616l, str2, str4);
                    responseCode = httpURLConnectionM43616l.getResponseCode();
                    this.f36527c.m62128f(responseCode);
                } catch (Throwable th2) {
                    httpURLConnectionM43616l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th2;
                }
            } catch (IOException | AssertionError unused) {
            }
            if (m43606i(responseCode)) {
                installationResponseM43617n = m43617n(httpURLConnectionM43616l);
            } else {
                m43608k(httpURLConnectionM43616l, str4, str, str3);
                if (responseCode == 429) {
                    throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                }
                if (responseCode < 500 || responseCode >= 600) {
                    m43607j();
                    installationResponseM43617n = InstallationResponse.m43582a().mo43592e(InstallationResponse.ResponseCode.BAD_CONFIG).mo43588a();
                }
                httpURLConnectionM43616l.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
            httpURLConnectionM43616l.disconnect();
            TrafficStats.clearThreadStatsTag();
            return installationResponseM43617n;
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* renamed from: e */
    public TokenResult m43613e(String str, String str2, String str3, String str4) {
        int responseCode;
        TokenResult tokenResultM43618p;
        if (!this.f36527c.m62126b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlM43615g = m43615g(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i11 = 0; i11 <= 1; i11++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM43616l = m43616l(urlM43615g, str);
            try {
                try {
                    httpURLConnectionM43616l.setRequestMethod("POST");
                    httpURLConnectionM43616l.addRequestProperty("Authorization", "FIS_v2 " + str4);
                    httpURLConnectionM43616l.setDoOutput(true);
                    m43620r(httpURLConnectionM43616l);
                    responseCode = httpURLConnectionM43616l.getResponseCode();
                    this.f36527c.m62128f(responseCode);
                } catch (IOException | AssertionError unused) {
                }
                if (m43606i(responseCode)) {
                    tokenResultM43618p = m43618p(httpURLConnectionM43616l);
                } else {
                    m43608k(httpURLConnectionM43616l, null, str, str3);
                    if (responseCode == 401 || responseCode == 404) {
                        tokenResultM43618p = TokenResult.m43594a().mo43599b(TokenResult.ResponseCode.AUTH_ERROR).mo43598a();
                    } else {
                        if (responseCode == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m43607j();
                            tokenResultM43618p = TokenResult.m43594a().mo43599b(TokenResult.ResponseCode.BAD_CONFIG).mo43598a();
                        }
                    }
                }
                return tokenResultM43618p;
            } finally {
                httpURLConnectionM43616l.disconnect();
                TrafficStats.clearThreadStatsTag();
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* renamed from: f */
    public final String m43614f() {
        try {
            Context context = this.f36525a;
            byte[] bArrM61898a = AbstractC19267a.m61898a(context, context.getPackageName());
            if (bArrM61898a != null) {
                return AbstractC19277k.m61928b(bArrM61898a, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f36525a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e11) {
            Log.e("ContentValues", "No such package: " + this.f36525a.getPackageName(), e11);
            return null;
        }
    }

    /* renamed from: g */
    public final URL m43615g(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e11) {
            throw new FirebaseInstallationsException(e11.getMessage(), FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* renamed from: l */
    public final HttpURLConnection m43616l(URL url, String str) throws FirebaseInstallationsException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", MimeType.JSON);
            httpURLConnection.addRequestProperty("Accept", MimeType.JSON);
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f36525a.getPackageName());
            InterfaceC15313h interfaceC15313h = (InterfaceC15313h) this.f36526b.get();
            if (interfaceC15313h != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) AbstractC15274l.m53182a(interfaceC15313h.mo43518a()));
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                } catch (ExecutionException unused2) {
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m43614f());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused3) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* renamed from: n */
    public final InstallationResponse m43617n(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f36524e));
        TokenResult.AbstractC12105a abstractC12105aM43594a = TokenResult.m43594a();
        InstallationResponse.AbstractC12104a abstractC12104aM43582a = InstallationResponse.m43582a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                abstractC12104aM43582a.mo43593f(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                abstractC12104aM43582a.mo43590c(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                abstractC12104aM43582a.mo43591d(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        abstractC12105aM43594a.mo43600c(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        abstractC12105aM43594a.mo43601d(m43609m(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                abstractC12104aM43582a.mo43589b(abstractC12105aM43594a.mo43598a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return abstractC12104aM43582a.mo43592e(InstallationResponse.ResponseCode.OK).mo43588a();
    }

    /* renamed from: p */
    public final TokenResult m43618p(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f36524e));
        TokenResult.AbstractC12105a abstractC12105aM43594a = TokenResult.m43594a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                abstractC12105aM43594a.mo43600c(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                abstractC12105aM43594a.mo43601d(m43609m(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return abstractC12105aM43594a.mo43599b(TokenResult.ResponseCode.OK).mo43598a();
    }

    /* renamed from: q */
    public final void m43619q(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        m43611s(httpURLConnection, m43605h(m43603b(str, str2)));
    }

    /* renamed from: r */
    public final void m43620r(HttpURLConnection httpURLConnection) throws IOException {
        m43611s(httpURLConnection, m43605h(m43604c()));
    }
}
