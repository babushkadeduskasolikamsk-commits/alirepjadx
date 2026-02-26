package com.twitter.sdk.android.core.internal.oauth;

import b60.AbstractC3309f;
import com.twitter.sdk.android.core.C13051p;
import com.twitter.sdk.android.core.TwitterAuthConfig;
import com.twitter.sdk.android.core.TwitterAuthToken;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.text.Typography;
import okio.ByteString;

/* renamed from: com.twitter.sdk.android.core.internal.oauth.b */
/* loaded from: classes5.dex */
public class C13038b {

    /* renamed from: g */
    public static final SecureRandom f38655g = new SecureRandom();

    /* renamed from: a */
    public final TwitterAuthConfig f38656a;

    /* renamed from: b */
    public final TwitterAuthToken f38657b;

    /* renamed from: c */
    public final String f38658c;

    /* renamed from: d */
    public final String f38659d;

    /* renamed from: e */
    public final String f38660e;

    /* renamed from: f */
    public final Map f38661f;

    public C13038b(TwitterAuthConfig twitterAuthConfig, TwitterAuthToken twitterAuthToken, String str, String str2, String str3, Map map) {
        this.f38656a = twitterAuthConfig;
        this.f38657b = twitterAuthToken;
        this.f38658c = str;
        this.f38659d = str2;
        this.f38660e = str3;
        this.f38661f = map;
    }

    /* renamed from: a */
    public final void m46754a(StringBuilder sb2, String str, String str2) {
        if (str2 != null) {
            sb2.append(' ');
            sb2.append(AbstractC3309f.m14983c(str));
            sb2.append("=\"");
            sb2.append(AbstractC3309f.m14983c(str2));
            sb2.append("\",");
        }
    }

    /* renamed from: b */
    public String m46755b(String str) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException {
        try {
            String strM46761h = m46761h();
            byte[] bytes = str.getBytes("UTF8");
            SecretKeySpec secretKeySpec = new SecretKeySpec(strM46761h.getBytes("UTF8"), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            byte[] bArrDoFinal = mac.doFinal(bytes);
            return ByteString.m63693of(bArrDoFinal, 0, bArrDoFinal.length).base64();
        } catch (UnsupportedEncodingException e11) {
            C13051p.m46776g().mo46669e("Twitter", "Failed to calculate signature", e11);
            return "";
        } catch (InvalidKeyException e12) {
            C13051p.m46776g().mo46669e("Twitter", "Failed to calculate signature", e12);
            return "";
        } catch (NoSuchAlgorithmException e13) {
            C13051p.m46776g().mo46669e("Twitter", "Failed to calculate signature", e13);
            return "";
        }
    }

    /* renamed from: c */
    public String m46756c(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder("OAuth");
        m46754a(sb2, "oauth_callback", this.f38658c);
        m46754a(sb2, "oauth_consumer_key", this.f38656a.m46653a());
        m46754a(sb2, "oauth_nonce", str);
        m46754a(sb2, "oauth_signature", str3);
        m46754a(sb2, "oauth_signature_method", "HMAC-SHA1");
        m46754a(sb2, "oauth_timestamp", str2);
        TwitterAuthToken twitterAuthToken = this.f38657b;
        m46754a(sb2, "oauth_token", twitterAuthToken != null ? twitterAuthToken.token : null);
        m46754a(sb2, "oauth_version", "1.0");
        return sb2.substring(0, sb2.length() - 1);
    }

    /* renamed from: d */
    public String m46757d(String str, String str2) {
        String str3;
        URI uriCreate = URI.create(this.f38660e);
        TreeMap treeMapM14982b = AbstractC3309f.m14982b(uriCreate, true);
        Map map = this.f38661f;
        if (map != null) {
            treeMapM14982b.putAll(map);
        }
        String str4 = this.f38658c;
        if (str4 != null) {
            treeMapM14982b.put("oauth_callback", str4);
        }
        treeMapM14982b.put("oauth_consumer_key", this.f38656a.m46653a());
        treeMapM14982b.put("oauth_nonce", str);
        treeMapM14982b.put("oauth_signature_method", "HMAC-SHA1");
        treeMapM14982b.put("oauth_timestamp", str2);
        TwitterAuthToken twitterAuthToken = this.f38657b;
        if (twitterAuthToken != null && (str3 = twitterAuthToken.token) != null) {
            treeMapM14982b.put("oauth_token", str3);
        }
        treeMapM14982b.put("oauth_version", "1.0");
        return this.f38659d.toUpperCase(Locale.ENGLISH) + Typography.amp + AbstractC3309f.m14983c(uriCreate.getScheme() + "://" + uriCreate.getHost() + uriCreate.getPath()) + Typography.amp + m46759f(treeMapM14982b);
    }

    /* renamed from: e */
    public String m46758e() {
        String strM46760g = m46760g();
        String strM46762i = m46762i();
        return m46756c(strM46760g, strM46762i, m46755b(m46757d(strM46760g, strM46762i)));
    }

    /* renamed from: f */
    public final String m46759f(TreeMap treeMap) {
        StringBuilder sb2 = new StringBuilder();
        int size = treeMap.size();
        int i11 = 0;
        for (Map.Entry entry : treeMap.entrySet()) {
            sb2.append(AbstractC3309f.m14983c(AbstractC3309f.m14983c((String) entry.getKey())));
            sb2.append("%3D");
            sb2.append(AbstractC3309f.m14983c(AbstractC3309f.m14983c((String) entry.getValue())));
            i11++;
            if (i11 < size) {
                sb2.append("%26");
            }
        }
        return sb2.toString();
    }

    /* renamed from: g */
    public final String m46760g() {
        return String.valueOf(System.nanoTime()) + String.valueOf(Math.abs(f38655g.nextLong()));
    }

    /* renamed from: h */
    public final String m46761h() {
        TwitterAuthToken twitterAuthToken = this.f38657b;
        return AbstractC3309f.m14985e(this.f38656a.m46654b()) + Typography.amp + AbstractC3309f.m14985e(twitterAuthToken != null ? twitterAuthToken.secret : null);
    }

    /* renamed from: i */
    public final String m46762i() {
        return Long.toString(System.currentTimeMillis() / 1000);
    }
}
