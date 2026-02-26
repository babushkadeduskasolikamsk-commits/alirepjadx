package p373kt;

import android.content.Context;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.share.service.ShareShortUrlTask;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.List;
import mt.C19207a;
import p472ot.C19969a;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p532qu.InterfaceC20519a;
import p532qu.InterfaceC20520b;
import st.AbstractC21601i;
import tt.AbstractC21928c;

/* renamed from: kt.d */
/* loaded from: classes4.dex */
public abstract class AbstractC18773d {

    /* renamed from: kt.d$b */
    public class b extends ShareShortUrlTask {

        /* renamed from: a */
        public final /* synthetic */ ComponentActivity f54360a;

        /* renamed from: b */
        public final /* synthetic */ C19207a f54361b;

        /* renamed from: c */
        public final /* synthetic */ List f54362c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, Context context, String[] strArr, ComponentActivity componentActivity, C19207a c19207a, List list) {
            super(str, str2, context, strArr);
            this.f54360a = componentActivity;
            this.f54361b = c19207a;
            this.f54362c = list;
        }

        @Override // com.aliexpress.module.share.service.ShareShortUrlTask
        public void sendShareIntent(String str, Context context, String... strArr) throws NumberFormatException {
            String str2 = strArr[2];
            String str3 = strArr[4];
            String str4 = strArr[5];
            String str5 = strArr[6];
            if (!"1".equals(str5) && !"2".equals(str5)) {
                AbstractC18773d.m60403d(this.f54360a, this.f54361b, this.f54362c, str, str3, str4);
                AbstractC21601i.m69279b("none_custom_type");
                return;
            }
            if (TextUtils.isEmpty(this.f54361b.f56008d)) {
                this.f54361b.f56008d = str;
            } else {
                StringBuilder sb2 = new StringBuilder();
                C19207a c19207a = this.f54361b;
                sb2.append(c19207a.f56008d);
                sb2.append("\n");
                sb2.append(str);
                c19207a.f56008d = sb2.toString();
            }
            AbstractC18770a.m60397d(this.f54360a, this.f54361b, str, str2, null, str3, null);
        }
    }

    /* renamed from: d */
    public static void m60403d(ComponentActivity componentActivity, C19207a c19207a, List list, String str, String str2, String str3) throws NumberFormatException {
        int i11 = 0;
        AbstractC8190i.m30865c(ShareLog.TAG, "go old old share flow, show all channel list from system ", new Object[0]);
        ShareMessage shareMessageM60409d = AbstractC18774e.m60409d(componentActivity, c19207a, list, str, false);
        if (shareMessageM60409d != null) {
            c cVar = new c(str2, str);
            ShareContext shareContext = new ShareContext();
            if (!TextUtils.isEmpty(str3)) {
                try {
                    i11 = Integer.parseInt(str3);
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (i11 > 0) {
                    shareContext.requestCode = i11;
                }
            }
            ShareServiceHelperInner.buildIntentAndShare(componentActivity, shareMessageM60409d, shareMessageM60409d.getMediaContent(), shareContext, cVar);
        }
    }

    /* renamed from: e */
    public static void m60404e(ComponentActivity componentActivity, final C19207a c19207a) {
        AbstractC8190i.m30863a(ShareLog.TAG, "share start, cur is old flow, need download image", new Object[0]);
        AbstractC20523e.m65574b().mo65567b(new AbstractC20524f.a() { // from class: kt.c
            @Override // p532qu.AbstractC20524f.a
            /* renamed from: a */
            public final Object mo552a(AbstractC20524f.b bVar) {
                return AbstractC21928c.m70017b(c19207a.f56007c);
            }
        }, new a(c19207a, componentActivity), true);
    }

    /* renamed from: f */
    public static void m60405f(ComponentActivity componentActivity, C19207a c19207a, List list) {
        new b(c19207a.f56009e, c19207a.f56013i, componentActivity, new String[]{c19207a.f56006b, c19207a.f56008d, c19207a.f56007c, c19207a.f56011g, c19207a.f56012h, c19207a.f56014j, c19207a.f56015k}, componentActivity, c19207a, list).fireOnParallel();
    }

    /* renamed from: kt.d$a */
    public class a implements InterfaceC20520b {

        /* renamed from: a */
        public final /* synthetic */ C19207a f54358a;

        /* renamed from: b */
        public final /* synthetic */ ComponentActivity f54359b;

        public a(C19207a c19207a, ComponentActivity componentActivity) {
            this.f54358a = c19207a;
            this.f54359b = componentActivity;
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: b */
        public void mo29985b(InterfaceC20519a interfaceC20519a) {
            List list = (List) interfaceC20519a.get();
            if (TextUtils.isEmpty(this.f54358a.f56005a)) {
                AbstractC18773d.m60405f(this.f54359b, this.f54358a, list);
            } else {
                if (AbstractC18770a.m60396c(this.f54359b, this.f54358a, list)) {
                    return;
                }
                AbstractC18773d.m60405f(this.f54359b, this.f54358a, list);
            }
        }

        @Override // p532qu.InterfaceC20520b
        /* renamed from: a */
        public void mo29984a(InterfaceC20519a interfaceC20519a) {
        }
    }

    /* renamed from: kt.d$c */
    public class c implements IShareCallback {

        /* renamed from: a */
        public final /* synthetic */ String f54363a;

        /* renamed from: b */
        public final /* synthetic */ String f54364b;

        public c(String str, String str2) {
            this.f54363a = str;
            this.f54364b = str2;
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return null;
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return new C19969a(this.f54363a, this.f54364b);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) {
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) {
        }
    }
}
