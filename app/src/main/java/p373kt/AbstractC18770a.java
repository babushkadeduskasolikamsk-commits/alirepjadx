package p373kt;

import android.content.res.Resources;
import androidx.view.ComponentActivity;
import bt.AbstractC3451c;
import bt.AbstractC3452d;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.List;
import mt.C19207a;
import p140ct.C13834a;
import p472ot.C19969a;
import p472ot.C19970b;
import p563rq.AbstractC20861f;

/* renamed from: kt.a */
/* loaded from: classes4.dex */
public abstract class AbstractC18770a {
    /* renamed from: a */
    public static void m60394a(ComponentActivity componentActivity, C19207a c19207a) {
        AbstractC8190i.m30863a(ShareLog.TAG, "shareStart ******************* ", new Object[0]);
        if ("2".equals(c19207a.f56015k)) {
            AbstractC18771b.m60399a(componentActivity, c19207a);
        } else {
            AbstractC18773d.m60404e(componentActivity, c19207a);
        }
    }

    /* renamed from: b */
    public static boolean m60395b(ComponentActivity componentActivity, C19207a c19207a) {
        ShareMessage shareMessageM60410e = AbstractC18774e.m60410e(AbstractC18774e.m60408c(c19207a, c19207a.f56009e, c19207a.f56007c, c19207a.f56017m, c19207a.f56016l), "2".equals(c19207a.f56015k));
        IShareUnit iShareUnitM15344a = AbstractC3452d.m15344a(c19207a.f56005a);
        if (shareMessageM60410e == null || iShareUnitM15344a == null || !iShareUnitM15344a.isSupported(componentActivity, shareMessageM60410e)) {
            return false;
        }
        iShareUnitM15344a.share(componentActivity, shareMessageM60410e, null, null);
        AbstractC8190i.m30863a(ShareLog.TAG, "share with given channel: " + c19207a.f56005a, new Object[0]);
        return true;
    }

    /* renamed from: c */
    public static boolean m60396c(ComponentActivity componentActivity, C19207a c19207a, List list) {
        if ("2".equals(c19207a.f56015k)) {
            m60395b(componentActivity, c19207a);
        }
        ShareMessage shareMessageM60409d = AbstractC18774e.m60409d(componentActivity, c19207a, list, c19207a.f56009e, true);
        IShareUnit iShareUnitM15344a = AbstractC3452d.m15344a(c19207a.f56005a);
        if (shareMessageM60409d == null || iShareUnitM15344a == null || !iShareUnitM15344a.isSupported(componentActivity, shareMessageM60409d)) {
            return false;
        }
        iShareUnitM15344a.share(componentActivity, shareMessageM60409d, null, null);
        AbstractC8190i.m30863a(ShareLog.TAG, "share with given channel: " + c19207a.f56005a, new Object[0]);
        return true;
    }

    /* renamed from: d */
    public static void m60397d(ComponentActivity componentActivity, C19207a c19207a, String str, String str2, String str3, String str4, String str5) {
        ShareServiceHelperInner.share(componentActivity, AbstractC18774e.m60408c(c19207a, str, str2, str3, str5), new a(str4, str, c19207a), "2".equals(c19207a.f56015k));
    }

    /* renamed from: kt.a$a */
    public class a implements IShareCallback {

        /* renamed from: a */
        public final /* synthetic */ String f54354a;

        /* renamed from: b */
        public final /* synthetic */ String f54355b;

        /* renamed from: c */
        public final /* synthetic */ C19207a f54356c;

        public a(String str, String str2, C19207a c19207a) {
            this.f54354a = str;
            this.f54355b = str2;
            this.f54356c = c19207a;
        }

        /* renamed from: b */
        public final void m60398b(ShareMessage shareMessage, boolean z11) throws Resources.NotFoundException {
            AbstractC3451c.m15342a(shareMessage, this.f54356c, this.f54355b, z11);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return new C19969a(this.f54354a, this.f54355b);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return new C19970b();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) throws Resources.NotFoundException {
            if (ShareConstants.SHARE_CANCELLED.equals(str)) {
                return;
            }
            AbstractC8190i.m30865c(ShareLog.TAG, "share fail, copy text to clipboard", new Object[0]);
            ToastUtil.m29423a(AbstractC8160a.m30717b(), AbstractC8160a.m30717b().getResources().getString(AbstractC20861f.f61768f), 1);
            m60398b(shareMessage, false);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) throws Resources.NotFoundException {
            if (iShareUnit instanceof C13834a) {
                m60398b(shareMessage, true);
            } else {
                m60398b(shareMessage, false);
            }
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
        }
    }
}
