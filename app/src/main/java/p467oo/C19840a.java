package p467oo;

import android.app.Activity;
import android.net.Uri;
import androidx.core.app.C1550x;
import androidx.core.content.FileProvider;
import cf.C3675a;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.service.nav.Nav;
import java.io.File;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p194eo.C14283h;
import p645ue.AbstractC22210a;

/* renamed from: oo.a */
/* loaded from: classes4.dex */
public final class C19840a {
    /* renamed from: a */
    public final void m64064a(Activity activity, C14283h share, File file, String mimeType) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(share, "share");
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Uri uriForFile = FileProvider.getUriForFile(activity, activity.getApplicationContext().getPackageName() + ".aer-in-app-browser.file-provider", file);
        C1550x c1550xM6888g = new C1550x(activity).m6888g(mimeType);
        if (!StringsKt.isBlank(share.m50424f())) {
            c1550xM6888g.m6886e(share.m50424f());
        }
        String strM50421c = share.m50421c();
        if (strM50421c != null && !StringsKt.isBlank(strM50421c)) {
            c1550xM6888g.m6887f(share.m50421c());
        }
        c1550xM6888g.m6882a(uriForFile).m6889h();
        m64067d();
    }

    /* renamed from: b */
    public final void m64065b(Activity activity, C14283h share) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(share, "share");
        String string = new Uri.Builder().scheme("aecmd").authority("webapp").appendPath("share").appendQueryParameter(ShareConstants.SHARE_TITLE, share.m50424f()).appendQueryParameter("url", m64068e(share.m50423e())).appendQueryParameter("useCustomType", "2").build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Nav.m30740h(activity).m30750D(string);
        m64067d();
    }

    /* renamed from: c */
    public final void m64066c(Activity activity, C14283h share) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(share, "share");
        new C1550x(activity).m6888g(MimeType.TEXT).m6886e(share.m50424f()).m6887f(share.m50421c()).m6889h();
        m64067d();
    }

    /* renamed from: d */
    public final void m64067d() {
        C3675a c3675aM15899b = C3675a.a.m15899b(C3675a.f12542e, "UI", "share_banner", null, MapsKt.mapOf(TuplesKt.m57998to("ae_object_type", "ui"), TuplesKt.m57998to("ae_button_type", "click"), TuplesKt.m57998to("ae_click_behavior", MapsKt.emptyMap())), 4, null);
        if (c3675aM15899b != null) {
            AbstractC22210a.m70841a(c3675aM15899b);
        }
    }

    /* renamed from: e */
    public final String m64068e(String str) {
        if (str != null) {
            return C19841b.f58578b.m53460c(str);
        }
        return null;
    }
}
