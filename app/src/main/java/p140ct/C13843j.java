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

/* renamed from: ct.j */
/* loaded from: classes4.dex */
public class C13843j extends AbstractC14079b {
    public C13843j() {
        super(UnitInfoFactory.buildVkWebShareUnitInfo());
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
        LinkContent linkContent;
        String linkUrl;
        m49758h(iShareCallback);
        if (shareMessage.getMediaContent() instanceof LinkContent) {
            linkContent = (LinkContent) shareMessage.getMediaContent();
            linkUrl = linkContent.getLinkUrl();
        } else {
            linkContent = null;
            linkUrl = null;
        }
        if (TextUtils.isEmpty(linkUrl)) {
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse("http://vk.com/share.php").buildUpon().appendQueryParameter("url", linkUrl);
        if (!TextUtils.isEmpty(shareMessage.getTitle())) {
            builderAppendQueryParameter.appendQueryParameter(ShareConstants.SHARE_TITLE, shareMessage.getTitle());
        }
        if (!TextUtils.isEmpty(shareMessage.getContent())) {
            builderAppendQueryParameter.appendQueryParameter("description", shareMessage.getContent());
        }
        if (!TextUtils.isEmpty(linkContent.getThumbUrl())) {
            builderAppendQueryParameter.appendQueryParameter("image", linkContent.getThumbUrl());
        }
        componentActivity.startActivity(new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build()));
        m49759i(iShareCallback);
    }
}
