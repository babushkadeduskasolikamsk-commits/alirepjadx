package p140ct;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import bt.AbstractC3450b;
import com.aliexpress.module.share.p086ui.AEQRCodeActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.LinkContent;
import com.aliexpress.module.share.service.pojo.message.MediaContent;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.nav.Nav;
import p166dt.AbstractC14079b;
import st.AbstractC21598f;

/* renamed from: ct.f */
/* loaded from: classes4.dex */
public class C13839f extends AbstractC14079b {
    public C13839f(Context context) {
        super(UnitInfoFactory.buildQRImageShareUnitInfo(context));
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: j */
    public boolean mo49065j(Activity activity, ShareMessage shareMessage) {
        boolean zMo49065j = super.mo49065j(activity, shareMessage);
        if (!zMo49065j) {
            return zMo49065j;
        }
        return shareMessage.getMediaContent() instanceof LinkContent ? !TextUtils.isEmpty(((LinkContent) r3).getLinkUrl()) : zMo49065j;
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        MediaContent mediaContent;
        m49758h(iShareCallback);
        String contentUrl = shareMessage.getContentUrl();
        if (TextUtils.isEmpty(contentUrl) && (mediaContent = shareMessage.getMediaContent()) != null) {
            contentUrl = ((LinkContent) mediaContent).getLinkUrl();
        }
        if (AbstractC21598f.m69277b()) {
            Intent intent = new Intent(componentActivity, (Class<?>) AEQRCodeActivity.class);
            intent.putExtra("source_url", contentUrl);
            if (TextUtils.isEmpty(shareMessage.getTitle())) {
                intent.putExtra("source_title", shareMessage.getContent());
            } else {
                intent.putExtra("source_title", shareMessage.getTitle());
            }
            componentActivity.startActivity(intent);
        } else {
            Nav.m30740h(componentActivity).m30750D(AbstractC3450b.m15341d(contentUrl));
        }
        m49759i(iShareCallback);
    }
}
