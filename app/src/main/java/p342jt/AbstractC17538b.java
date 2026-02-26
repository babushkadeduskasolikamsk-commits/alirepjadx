package p342jt;

import android.app.FragmentTransaction;
import android.widget.Toast;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.mixer.InterfaceC8075c;
import com.aliexpress.module.share.mixer.MixerShareDomain;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import p166dt.AbstractC14079b;
import p166dt.AbstractC14082e;
import p565rt.DialogFragmentC20871c;
import st.AbstractC21601i;

/* renamed from: jt.b */
/* loaded from: classes4.dex */
public abstract class AbstractC17538b {

    /* renamed from: jt.b$a */
    public class a implements InterfaceC8075c {

        /* renamed from: a */
        public final /* synthetic */ DialogFragmentC20871c f50663a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC14079b f50664b;

        /* renamed from: c */
        public final /* synthetic */ ComponentActivity f50665c;

        /* renamed from: d */
        public final /* synthetic */ ShareContext f50666d;

        /* renamed from: e */
        public final /* synthetic */ IShareCallback f50667e;

        public a(DialogFragmentC20871c dialogFragmentC20871c, AbstractC14079b abstractC14079b, ComponentActivity componentActivity, ShareContext shareContext, IShareCallback iShareCallback) {
            this.f50663a = dialogFragmentC20871c;
            this.f50664b = abstractC14079b;
            this.f50665c = componentActivity;
            this.f50666d = shareContext;
            this.f50667e = iShareCallback;
        }

        @Override // com.aliexpress.module.share.mixer.InterfaceC8075c
        /* renamed from: a */
        public void mo30330a(ShareMessage shareMessage) {
            DialogFragmentC20871c dialogFragmentC20871c = this.f50663a;
            if (dialogFragmentC20871c != null) {
                dialogFragmentC20871c.dismissAllowingStateLoss();
            }
            this.f50664b.m49754d(this.f50665c, shareMessage, this.f50666d, this);
            AbstractC21601i.m69280c(false);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return this.f50667e.getMoreShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return this.f50667e.getShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) {
            Toast.makeText(AbstractC8160a.m30717b(), str2, 0).show();
            this.f50667e.onShareFailed(iShareUnit, shareMessage, str, str2);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) {
            this.f50667e.onShareSucceed(iShareUnit, shareMessage);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
            this.f50667e.onStartShare(iShareUnit, shareMessage);
        }
    }

    /* renamed from: a */
    public static void m57283a(ComponentActivity componentActivity, AbstractC14079b abstractC14079b, UnitInfo unitInfo, ShareContext shareContext, IShareCallback iShareCallback, ShareMessage shareMessage) {
        DialogFragmentC20871c dialogFragmentC20871c;
        if (componentActivity == null || componentActivity.isFinishing()) {
            return;
        }
        if (shareContext.isBlockScreenWhileSharing()) {
            dialogFragmentC20871c = new DialogFragmentC20871c();
            FragmentTransaction fragmentTransactionBeginTransaction = componentActivity.getFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.add(dialogFragmentC20871c, "new_share_loading");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            dialogFragmentC20871c = null;
        }
        DialogFragmentC20871c dialogFragmentC20871c2 = dialogFragmentC20871c;
        String strM49762b = AbstractC14082e.m49762b(shareMessage, unitInfo);
        AbstractC8190i.m30863a(ShareLog.TAG, "middleUrl = " + strM49762b, new Object[0]);
        MixerShareDomain.m30313g().m30318l(abstractC14079b, componentActivity.mo1133U1(), new a(dialogFragmentC20871c2, abstractC14079b, componentActivity, shareContext, iShareCallback), shareMessage, strM49762b);
    }
}
