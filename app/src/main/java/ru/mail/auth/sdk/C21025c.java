package ru.mail.auth.sdk;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.nio.charset.Charset;
import java.security.SecureRandom;
import ru.mail.auth.sdk.Utils;

/* renamed from: ru.mail.auth.sdk.c */
/* loaded from: classes6.dex */
public class C21025c {

    /* renamed from: a */
    public OAuthParams f62367a;

    /* renamed from: b */
    public String f62368b;

    /* renamed from: c */
    public String f62369c;

    /* renamed from: d */
    public String f62370d;

    public C21025c(OAuthParams oAuthParams, String str, String str2) {
        this.f62367a = oAuthParams;
        this.f62368b = str;
        this.f62370d = str2;
    }

    /* renamed from: b */
    public static String m67361b(byte[] bArr) {
        return Base64.encodeToString(bArr, 11);
    }

    /* renamed from: c */
    public static C21025c m67362c(OAuthParams oAuthParams) {
        return new C21025c(oAuthParams, m67365f(), m67363d());
    }

    /* renamed from: d */
    public static String m67363d() {
        return m67361b(m67364e(32));
    }

    /* renamed from: e */
    public static byte[] m67364e(int i11) {
        byte[] bArr = new byte[i11];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    /* renamed from: f */
    public static String m67365f() {
        return Utils.m67358h(m67364e(32));
    }

    /* renamed from: a */
    public final String m67366a() {
        return m67361b(Utils.m67351a(this.f62370d.getBytes(Charset.defaultCharset()), Utils.DigestAlgorithm.SHA256));
    }

    /* renamed from: g */
    public String m67367g() {
        if (this.f62367a.isUseCodeChallenge()) {
            return this.f62370d;
        }
        return null;
    }

    /* renamed from: h */
    public String m67368h() {
        return this.f62368b;
    }

    /* renamed from: i */
    public Uri m67369i() {
        Uri.Builder builderBuildUpon = Uri.parse(this.f62367a.getAuthUrl()).buildUpon();
        builderBuildUpon.appendQueryParameter("client_id", this.f62367a.getClientId());
        builderBuildUpon.appendQueryParameter("scope", this.f62367a.getScope());
        builderBuildUpon.appendQueryParameter("redirect_uri", this.f62367a.getRedirectUrl());
        builderBuildUpon.appendQueryParameter("response_type", "code");
        builderBuildUpon.appendQueryParameter("client", "mobile.app");
        if (!TextUtils.isEmpty(this.f62369c)) {
            builderBuildUpon.appendQueryParameter("login", this.f62369c);
        }
        if (this.f62367a.isUseCodeChallenge()) {
            builderBuildUpon.appendQueryParameter("code_challenge_method", "S256");
            builderBuildUpon.appendQueryParameter("code_challenge", m67366a());
        }
        builderBuildUpon.appendQueryParameter("state", this.f62368b);
        return builderBuildUpon.build();
    }
}
