package p736x8;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.aer.core.firebase.utils.AbstractC4884d;
import com.aliexpress.aer.core.firebase.utils.WebViewKnownCallLocationException;
import com.aliexpress.aer.webview.data.OldWebViewRegexList;
import com.aliexpress.aer.webviewdeeplink.AerWebViewDeeplink;
import com.aliexpress.module.webview.SimpleWebViewActivity;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22506g;
import p709wh.AbstractC22757b;
import p745xh.C22991a;

/* renamed from: x8.g */
/* loaded from: classes4.dex */
public final class C22937g {

    /* renamed from: a */
    public static final C22937g f67904a = new C22937g();

    /* renamed from: b */
    public static final InterfaceC22502c f67905b = C22991a.f68269m.mo71811a(new InterfaceC22504e.a("old_webview_whitelist", null, new a("old_webview_whitelist")));

    /* renamed from: x8.g$a */
    public static final class a implements InterfaceC22501b {

        /* renamed from: a */
        public final /* synthetic */ String f67906a;

        public a(String str) {
            this.f67906a = str;
        }

        @Override // p676vh.InterfaceC22501b
        /* renamed from: a */
        public final Object mo21435a(InterfaceC22506g DynamicConfigEntryRequest) {
            Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
            return AbstractC22757b.m72411b(DynamicConfigEntryRequest, this.f67906a, OldWebViewRegexList.INSTANCE.serializer());
        }
    }

    /* renamed from: a */
    public static final Intent m72751a(Context context) {
        Intent intent = new Intent(context, (Class<?>) RealMainActivity.class);
        intent.addFlags(67108864);
        intent.addFlags(UCCore.VERIFY_POLICY_PAK_QUICK);
        return intent;
    }

    /* renamed from: b */
    public static final Intent m72752b(Context context, String url) {
        List patterns;
        Intrinsics.checkNotNullParameter(url, "url");
        OldWebViewRegexList oldWebViewRegexList = (OldWebViewRegexList) f67905b.getValue();
        if (oldWebViewRegexList != null && (patterns = oldWebViewRegexList.getPatterns()) != null) {
            List list = patterns;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (new Regex((String) it.next()).matches(url)) {
                        Intent intent = new Intent(context, (Class<?>) SimpleWebViewActivity.class);
                        intent.setData(Uri.parse(url));
                        intent.putExtra("url", url);
                        AbstractC4884d.m20321c(intent, new WebViewKnownCallLocationException());
                        return intent;
                    }
                }
            }
        }
        Intent intent2 = new Intent("android.intent.action.VIEW", Uri.parse(new AerWebViewDeeplink.C7624a(url).m28951b()));
        intent2.setPackage(context != null ? context.getPackageName() : null);
        return intent2;
    }
}
