package p375kv;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.List;
import p197ev.C14300d;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import tv.AbstractC21945k;

/* renamed from: kv.h */
/* loaded from: classes.dex */
public class C18789h implements InterfaceC14302f {

    /* renamed from: b */
    public static final C14300d f54419b = C14300d.m50442e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");

    /* renamed from: a */
    public final Context f54420a;

    public C18789h(Context context) {
        this.f54420a = context.getApplicationContext();
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(Uri uri, int i11, int i12, C14301e c14301e) {
        String authority = uri.getAuthority();
        if (!TextUtils.isEmpty(authority)) {
            Context contextM60459d = m60459d(uri, authority);
            int iM60462g = m60462g(contextM60459d, uri);
            Resources.Theme theme = ((String) AbstractC21945k.m70053d(authority)).equals(this.f54420a.getPackageName()) ? (Resources.Theme) c14301e.m50448b(f54419b) : null;
            return C18788g.m60457d(theme == null ? AbstractC18785d.m60447b(this.f54420a, contextM60459d, iM60462g) : AbstractC18785d.m60446a(this.f54420a, iM60462g, theme));
        }
        throw new IllegalStateException("Package name for " + uri + " is null or empty");
    }

    /* renamed from: d */
    public final Context m60459d(Uri uri, String str) {
        if (str.equals(this.f54420a.getPackageName())) {
            return this.f54420a;
        }
        try {
            return this.f54420a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e11) {
            if (str.contains(this.f54420a.getPackageName())) {
                return this.f54420a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e11);
        }
    }

    /* renamed from: e */
    public final int m60460e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e11) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e11);
        }
    }

    /* renamed from: f */
    public final int m60461f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, ConstantDeviceInfo.APP_PLATFORM);
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    /* renamed from: g */
    public final int m60462g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return m60461f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return m60460e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(Uri uri, C14301e c14301e) {
        String scheme = uri.getScheme();
        return scheme != null && scheme.equals("android.resource");
    }
}
