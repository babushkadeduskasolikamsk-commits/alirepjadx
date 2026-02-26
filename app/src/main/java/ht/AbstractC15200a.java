package ht;

import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.ImageContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p438nt.C19511b;
import p438nt.InterfaceC19510a;
import p565rt.DialogFragmentC20872d;
import tt.C21926a;

/* renamed from: ht.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15200a {

    /* renamed from: ht.a$a */
    public class a implements InterfaceC19510a {

        /* renamed from: a */
        public final /* synthetic */ DialogFragmentC20872d f45000a;

        /* renamed from: b */
        public final /* synthetic */ List f45001b;

        /* renamed from: c */
        public final /* synthetic */ ComponentActivity f45002c;

        /* renamed from: d */
        public final /* synthetic */ ShareMessage f45003d;

        /* renamed from: e */
        public final /* synthetic */ ShareContext f45004e;

        /* renamed from: f */
        public final /* synthetic */ IShareCallback f45005f;

        public a(DialogFragmentC20872d dialogFragmentC20872d, List list, ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
            this.f45000a = dialogFragmentC20872d;
            this.f45001b = list;
            this.f45002c = componentActivity;
            this.f45003d = shareMessage;
            this.f45004e = shareContext;
            this.f45005f = iShareCallback;
        }

        @Override // p438nt.InterfaceC19510a
        /* renamed from: a */
        public void mo49076a(String str, String str2) {
            this.f45000a.dismissAllowingStateLoss();
        }

        @Override // p438nt.InterfaceC19510a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo49077b(List list) {
            this.f45000a.dismissAllowingStateLoss();
            ArrayList arrayList = new ArrayList();
            if (!this.f45001b.isEmpty()) {
                arrayList.addAll(this.f45001b);
            }
            if (list != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            AbstractC15202c.m53028a(this.f45002c, this.f45003d, arrayList, this.f45004e, this.f45005f);
        }
    }

    /* renamed from: ht.a$b */
    public class b implements DialogFragmentC20872d.a {

        /* renamed from: a */
        public final /* synthetic */ C19511b f45006a;

        public b(C19511b c19511b) {
            this.f45006a = c19511b;
        }

        @Override // p565rt.DialogFragmentC20872d.a
        public void onCancel() {
            this.f45006a.m62529c();
        }

        @Override // p565rt.DialogFragmentC20872d.a
        public void onDismiss() {
            this.f45006a.m62529c();
        }
    }

    /* renamed from: a */
    public static void m53025a(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        if (AbstractC15203d.m53030b(componentActivity, shareMessage, iShareCallback)) {
            return;
        }
        if (!(shareMessage.getMediaContent() instanceof ImageContent)) {
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
                return;
            }
            return;
        }
        ImageContent imageContent = (ImageContent) shareMessage.getMediaContent();
        List<String> urlPathList = imageContent.getUrlPathList();
        List<String> filePathList = imageContent.getFilePathList();
        if ((urlPathList == null || urlPathList.isEmpty()) && (filePathList == null || filePathList.isEmpty())) {
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
                return;
            }
            return;
        }
        if (shareMessage.isUseNewStrategy()) {
            AbstractC15202c.m53028a(componentActivity, shareMessage, imageContent.getFilePathList(), shareContext, iShareCallback);
            return;
        }
        if (filePathList == null || !filePathList.isEmpty() || urlPathList == null || urlPathList.isEmpty()) {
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
