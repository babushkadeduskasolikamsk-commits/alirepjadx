package p140ct;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import p166dt.AbstractC14079b;

/* renamed from: ct.i */
/* loaded from: classes4.dex */
public class C13842i extends AbstractC14079b {
    public C13842i() {
        super(UnitInfoFactory.buildTwitterWebShareUnitInfo());
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: j */
    public boolean mo49065j(Activity activity, ShareMessage shareMessage) {
        boolean zMo49065j = super.mo49065j(activity, shareMessage);
        return (zMo49065j && (shareMessage.getMediaContent() instanceof LinkContent)) ? !TextUtils.isEmpty(((LinkContent) shareMessage.getMediaContent()).getLinkUrl()) : zMo49065j;
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        m49758h(iShareCallback);
        String linkUrl = shareMessage.getMediaContent() instanceof LinkContent ? ((LinkContent) shareMessage.getMediaContent()).getLinkUrl() : null;
        if (TextUtils.isEmpty(linkUrl)) {
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse("https://twitter.com/intent/tweet").buildUpon().appendQueryParameter("url", linkUrl).appendQueryParameter("original_referer", linkUrl);
        if (!TextUtils.isEmpty(shareMessage.getContent())) {
            builderAppendQueryParameter.appendQueryParameter("text", shareMessage.getContent());
        }
        componentActivity.startActivity(new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build()));
        m49759i(iShareCallback);
    }
}
