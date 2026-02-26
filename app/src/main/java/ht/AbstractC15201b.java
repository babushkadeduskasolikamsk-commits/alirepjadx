package ht;

import android.content.Intent;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareServiceHelperInner;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import p166dt.AbstractC14082e;

/* renamed from: ht.b */
/* loaded from: classes4.dex */
public abstract class AbstractC15201b {
    /* renamed from: a */
    public static void m53027a(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        if (AbstractC15203d.m53030b(componentActivity, shareMessage, iShareCallback)) {
            return;
        }
        if (!(shareMessage.getMediaContent() instanceof LinkContent)) {
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
            }
        } else {
            if (TextUtils.isEmpty(((LinkContent) shareMessage.getMediaContent()).getLinkUrl())) {
                if (iShareCallback != null) {
                    iShareCallback.onShareFailed(null, shareMessage, ShareConstants.PARAMS_INVALID, null);
                    return;
                }
                return;
            }
            String shortUrl = shareMessage.getShortUrl();
            if (TextUtils.isEmpty(shortUrl)) {
                shortUrl = shareMessage.getContentUrl();
            }
            String strM49761a = AbstractC14082e.m49761a(shortUrl, shareMessage);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType(MimeType.TEXT);
            intent.putExtra("android.intent.extra.SUBJECT", strM49761a);
            intent.putExtra("android.intent.extra.TEXT", strM49761a);
            ShareServiceHelperInner.startShareIntent(componentActivity, intent, true, shareMessage, shareContext, iShareCallback);
        }
    }
}
