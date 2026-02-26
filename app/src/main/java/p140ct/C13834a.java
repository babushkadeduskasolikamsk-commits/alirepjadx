package p140ct;

import android.content.Context;
import android.content.res.Resources;
import androidx.view.ComponentActivity;
import bt.AbstractC3449a;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import p166dt.AbstractC14079b;
import p166dt.AbstractC14082e;
import p563rq.AbstractC20861f;

/* renamed from: ct.a */
/* loaded from: classes4.dex */
public class C13834a extends AbstractC14079b {
    public C13834a(Context context) {
        super(UnitInfoFactory.buildClickBoardUnitInfo(context));
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) throws Resources.NotFoundException {
        m49758h(iShareCallback);
        if (AbstractC8194m.m30883d(shareMessage.getOriginalContent())) {
            shareMessage.setOriginalContent(shareMessage.getContent());
        }
        String strM49761a = AbstractC14082e.m49761a(shareMessage.getShortUrl(), shareMessage);
        if (AbstractC8194m.m30885f(strM49761a)) {
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        String string = AbstractC8160a.m30717b().getResources().getString(AbstractC20861f.f61787y);
        AbstractC8190i.m30863a(ShareLog.TAG, "copy text = " + strM49761a, new Object[0]);
        AbstractC3449a.m15337a(strM49761a, string, false);
        AbstractC8190i.m30863a(ShareLog.TAG, "copy text end.... ", new Object[0]);
        m49759i(iShareCallback);
    }
}
