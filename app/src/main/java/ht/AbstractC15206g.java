package ht;

import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.pojo.message.VideoContent;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p438nt.C19511b;
import p438nt.InterfaceC19510a;
import p565rt.DialogFragmentC20872d;
import tt.C21926a;

/* renamed from: ht.g */
/* loaded from: classes4.dex */
public abstract class AbstractC15206g {

    /* renamed from: ht.g$a */
    public class a implements InterfaceC19510a {

        /* renamed from: a */
        public final /* synthetic */ DialogFragmentC20872d f45008a;

        /* renamed from: b */
        public final /* synthetic */ List f45009b;

        /* renamed from: c */
        public final /* synthetic */ ComponentActivity f45010c;

        /* renamed from: d */
        public final /* synthetic */ ShareMessage f45011d;

        /* renamed from: e */
        public final /* synthetic */ ShareContext f45012e;

        /* renamed from: f */
        public final /* synthetic */ IShareCallback f45013f;

        public a(DialogFragmentC20872d dialogFragmentC20872d, List list, ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
            this.f45008a = dialogFragmentC20872d;
            this.f45009b = list;
            this.f45010c = componentActivity;
            this.f45011d = shareMessage;
            this.f45012e = shareContext;
            this.f45013f = iShareCallback;
        }

        @Override // p438nt.InterfaceC19510a
        /* renamed from: a */
        public void mo49076a(String str, String str2) {
            this.f45008a.dismissAllowingStateLoss();
        }

        @Override // p438nt.InterfaceC19510a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo49077b(List list) {
            this.f45008a.dismissAllowingStateLoss();
            ArrayList arrayList = new ArrayList();
            List list2 = this.f45009b;
            if (list2 != null && !list2.isEmpty()) {
                arrayList.addAll(this.f45009b);
            }
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AbstractC15202c.m53028a(this.f45010c, this.f45011d, arrayList, this.f45012e, this.f45013f);
        }
    }

    /* renamed from: ht.g$b */
    public class b implements DialogFragmentC20872d.a {

        /* renamed from: a */
        public final /* synthetic */ C19511b f45014a;

        public b(C19511b c19511b) {
            this.f45014a = c19511b;
        }

        @Override // p565rt.DialogFragmentC20872d.a
        public void onCancel() {
            this.f45014a.m62529c();
        }

        @Override // p565rt.DialogFragmentC20872d.a
        public void onDismiss() {
            this.f45014a.m62529c();
        }
    }

    /* renamed from: a */
    public static void m53034a(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        if (AbstractC15203d.m53030b(componentActivity, shareMessage, iShareCallback)) {
            return;
        }
        if (!(shareMessage.getMediaContent() instanceof VideoContent)) {
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
                return;
            }
            return;
        }
        VideoContent videoContent = (VideoContent) shareMessage.getMediaContent();
        List<String> urlPathList = videoContent.getUrlPathList();
        List<String> filePathList = videoContent.getFilePathList();
        if ((urlPathList == null || urlPathList.isEmpty()) && (filePathList == null || filePathList.isEmpty())) {
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
            }
        } else {
            if (urlPathList == null || urlPathList.isEmpty()) {
                AbstractC15202c.m53028a(componentActivity, shareMessage, filePathList, shareContext, iShareCallback);
                return;
            }
            DialogFragmentC20872d dialogFragmentC20872d = new DialogFragmentC20872d();
            C19511b c19511b = new C19511b(new a(dialogFragmentC20872d, filePathList, componentActivity, shareMessage, shareContext, iShareCallback));
            dialogFragmentC20872d.m66767a(new b(c19511b));
            dialogFragmentC20872d.show(componentActivity.getFragmentManager(), "ae.share.progress." + UUID.randomUUID().toString());
            C21926a.m70009g().m70011e(urlPathList, c19511b);
        }
    }
}
