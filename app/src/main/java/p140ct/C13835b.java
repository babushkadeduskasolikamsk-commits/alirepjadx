package p140ct;

import android.app.Activity;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8182a;
import p166dt.AbstractC14079b;

/* renamed from: ct.b */
/* loaded from: classes4.dex */
public class C13835b extends AbstractC14079b {

    /* renamed from: d */
    public AbstractC14079b f41137d;

    public C13835b(UnitInfo unitInfo, AbstractC14079b abstractC14079b, AbstractC14079b abstractC14079b2) {
        super(unitInfo);
        if (AbstractC8182a.m30844w(AbstractC8160a.m30717b(), abstractC14079b.getUnitInfo().getPkgId())) {
            this.f41137d = abstractC14079b;
        } else {
            this.f41137d = abstractC14079b2;
        }
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: j */
    public boolean mo49065j(Activity activity, ShareMessage shareMessage) {
        return this.f41137d.isSupported(activity, shareMessage);
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        this.f41137d.share(componentActivity, shareMessage, shareContext, iShareCallback);
    }
}
