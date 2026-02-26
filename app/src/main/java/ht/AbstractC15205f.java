package ht;

import android.content.Intent;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;

/* renamed from: ht.f */
/* loaded from: classes4.dex */
public abstract class AbstractC15205f {
    /* renamed from: a */
    public static void m53033a(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        if (AbstractC15203d.m53030b(componentActivity, shareMessage, iShareCallback)) {
            return;
        }
        if (shareMessage.getMediaContent() != null) {
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
                return;
            }
            return;
        }
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType(MimeType.TEXT);
        if (TextUtils.isEmpty(shareMessage.getTitle())) {
            intent.putExtra("android.intent.extra.SUBJECT", shareMessage.getContent());
        } else {
            intent.putExtra("android.intent.extra.SUBJECT", shareMessage.getTitle());
        }
        intent.putExtra("android.intent.extra.TEXT", shareMessage.getContent());
        ShareServiceHelperInner.startShareIntent(componentActivity, intent, true, shareMessage, shareContext, iShareCallback);
    }
}
