package df0;

import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.util.Base64;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* renamed from: df0.a */
/* loaded from: classes6.dex */
public class C14025a {

    /* renamed from: a */
    public final String f41550a;

    /* renamed from: b */
    public final Set f41551b;

    /* renamed from: c */
    public final String f41552c;

    /* renamed from: d */
    public final Boolean f41553d;

    public C14025a(PackageInfo packageInfo, boolean z11) {
        this(packageInfo.packageName, m49622b(packageInfo.signatures), packageInfo.versionName, z11);
    }

    /* renamed from: a */
    public static String m49621a(Signature signature) {
        try {
            return Base64.encodeToString(MessageDigest.getInstance("SHA-512").digest(signature.toByteArray()), 10);
        } catch (NoSuchAlgorithmException unused) {
            throw new IllegalStateException("Platform does not supportSHA-512 hashing");
        }
    }

    /* renamed from: b */
    public static Set m49622b(Signature[] signatureArr) {
        HashSet hashSet = new HashSet();
        for (Signature signature : signatureArr) {
            hashSet.add(m49621a(signature));
        }
        return hashSet;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C14025a)) {
            C14025a c14025a = (C14025a) obj;
            if (this.f41550a.equals(c14025a.f41550a) && this.f41552c.equals(c14025a.f41552c) && this.f41553d == c14025a.f41553d && this.f41551b.equals(c14025a.f41551b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((this.f41550a.hashCode() * 92821) + this.f41552c.hashCode()) * 92821) + (this.f41553d.booleanValue() ? 1 : 0);
        Iterator it = this.f41551b.iterator();
        while (it.hasNext()) {
            iHashCode = (iHashCode * 92821) + ((String) it.next()).hashCode();
        }
        return iHashCode;
    }

    public C14025a(String str, Set set, String str2, boolean z11) {
        this.f41550a = str;
        this.f41551b = set;
        this.f41552c = str2;
        this.f41553d = Boolean.valueOf(z11);
    }
}
