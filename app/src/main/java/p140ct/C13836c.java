package p140ct;

import android.content.Intent;
import android.text.TextUtils;
import androidx.view.ComponentActivity;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.UnitInfoFactory;
import com.aliexpress.service.utils.AbstractC8190i;
import p166dt.AbstractC14079b;

/* renamed from: ct.c */
/* loaded from: classes4.dex */
public class C13836c extends AbstractC14079b {

    /* renamed from: d */
    public static final String f41138d = "c";

    public C13836c() {
        super(UnitInfoFactory.buildMessengerShareUnitInfo());
    }

    @Override // p166dt.AbstractC14079b
    /* renamed from: k */
    public void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        Intent intent = new Intent("android.intent.action.SEND");
        if (TextUtils.isEmpty(getUnitInfo().getClassName())) {
            intent.setPackage(getUnitInfo().getPkgId());
        } else {
            intent.setClassName(getUnitInfo().getPkgId(), getUnitInfo().getClassName());
        }
        intent.setType(MimeType.TEXT);
        intent.putExtra("android.intent.extra.SUBJECT", shareMessage.getTitle());
        intent.putExtra("android.intent.extra.TEXT", shareMessage.getContentUrl());
        intent.addFlags(1);
        try {
            componentActivity.startActivity(intent);
            m49759i(iShareCallback);
        } catch (Exception e11) {
            e11.printStackTrace();
            AbstractC8190i.m30865c(f41138d, "share link to pckId :" + getUnitInfo().getPkgId() + " error:" + e11.toString(), new Object[0]);
            m49757g(iShareCallback, ShareConstants.NOT_SUPPORTED, null);
        }
    }
}
