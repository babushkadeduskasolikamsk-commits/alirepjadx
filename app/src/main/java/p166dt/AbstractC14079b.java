package p166dt;

import android.app.Activity;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.view.ComponentActivity;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import p342jt.AbstractC17538b;
import p342jt.C17544h;

/* renamed from: dt.b */
/* loaded from: classes4.dex */
public abstract class AbstractC14079b implements IShareUnit {

    /* renamed from: a */
    public UnitInfo f41619a;

    /* renamed from: b */
    public ShareMessage f41620b;

    /* renamed from: c */
    public C17544h f41621c;

    public AbstractC14079b(UnitInfo unitInfo) {
        this.f41619a = unitInfo;
    }

    /* renamed from: b */
    public final ShareMessage m49752b() {
        ShareMessage shareMessage = this.f41620b;
        ShareMessage shareMessageByKey = shareMessage != null ? shareMessage.getShareMessageByKey(getUnitInfo().getPkgId()) : null;
        if (shareMessageByKey == null) {
            shareMessageByKey = this.f41620b;
        }
        ShareMessage shareMessage2 = this.f41620b;
        if (shareMessage2 != null) {
            shareMessageByKey.setOriginContentUrl(shareMessage2.getOriginContentUrl());
        }
        return shareMessageByKey;
    }

    /* renamed from: c */
    public ShareMessage m49753c() {
        return this.f41620b;
    }

    /* renamed from: d */
    public void m49754d(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback) {
        mo49064k(componentActivity, shareMessage, shareContext, iShareCallback);
    }

    /* renamed from: e */
    public final /* synthetic */ void m49755e(ShareMessage shareMessage, ComponentActivity componentActivity, ShareContext shareContext, IShareCallback iShareCallback, String str) {
        shareMessage.setAeCode(str);
        mo49064k(componentActivity, shareMessage, shareContext, iShareCallback);
    }

    /* renamed from: f */
    public boolean m49756f() {
        return false;
    }

    /* renamed from: g */
    public void m49757g(IShareCallback iShareCallback, String str, String str2) {
        if (iShareCallback != null) {
            if (str2 != null) {
                Toast.makeText(AbstractC8160a.m30717b(), str2, 0).show();
            }
            iShareCallback.onShareFailed(this, this.f41620b, str, str2);
        }
    }

    @Override // com.aliexpress.module.share.service.unit.IShareUnit
    public String getShareKey() {
        return getUnitInfo().getPkgId();
    }

    @Override // com.aliexpress.module.share.service.unit.IShareUnit
    public final UnitInfo getUnitInfo() {
        return this.f41619a;
    }

    /* renamed from: h */
    public void m49758h(IShareCallback iShareCallback) {
        if (iShareCallback != null) {
            iShareCallback.onStartShare(this, this.f41620b);
        }
    }

    /* renamed from: i */
    public void m49759i(IShareCallback iShareCallback) {
        if (iShareCallback != null) {
            iShareCallback.onShareSucceed(this, this.f41620b);
        }
    }

    @Override // com.aliexpress.module.share.service.unit.IShareUnit
    public final boolean isSupported(Activity activity, ShareMessage shareMessage) {
        UnitInfo unitInfo;
        this.f41620b = null;
        if (shareMessage == null || (unitInfo = this.f41619a) == null || TextUtils.isEmpty(unitInfo.getPkgId())) {
            return false;
        }
        this.f41620b = shareMessage;
        UnitInfo unitInfo2 = getUnitInfo();
        if (unitInfo2.isCheckInstalled() && activity.getPackageManager().getLaunchIntentForPackage(unitInfo2.getPkgId()) == null) {
            return false;
        }
        return mo49065j(activity, m49752b());
    }

    /* renamed from: j */
    public boolean mo49065j(Activity activity, ShareMessage shareMessage) {
        return shareMessage.isParamsValid();
    }

    /* renamed from: k */
    public abstract void mo49064k(ComponentActivity componentActivity, ShareMessage shareMessage, ShareContext shareContext, IShareCallback iShareCallback);

    /* renamed from: l */
    public void m49760l(C17544h c17544h) {
        this.f41621c = c17544h;
    }

    @Override // com.aliexpress.module.share.service.unit.IShareUnit
    public void share(final ComponentActivity componentActivity, ShareMessage shareMessage, final ShareContext shareContext, final IShareCallback iShareCallback) {
        AbstractC8190i.m30865c(ShareLog.TAG, "share start BaseShareUnit...", new Object[0]);
        if (!isSupported(componentActivity, shareMessage)) {
            AbstractC8190i.m30865c(ShareLog.TAG, "request param invalid, fail", new Object[0]);
            m49757g(iShareCallback, ShareConstants.PARAMS_INVALID, null);
            return;
        }
        final ShareMessage shareMessageM49752b = m49752b();
        String pkgId = getUnitInfo() != null ? getUnitInfo().getPkgId() : null;
        if (this.f41621c == null) {
            shareMessageM49752b.setContent(AbstractC14082e.m49761a(shareMessageM49752b.getShortUrl(), shareMessageM49752b));
            mo49064k(componentActivity, shareMessageM49752b, shareContext, iShareCallback);
        } else if (m49756f()) {
            this.f41621c.m57297f(componentActivity, shareMessageM49752b.getOriginContentUrl(), shareMessageM49752b.getBizType(), pkgId, new InterfaceC14080c() { // from class: dt.a
                @Override // p166dt.InterfaceC14080c
                /* renamed from: a */
                public final void mo49750a(String str) {
                    this.f41614a.m49755e(shareMessageM49752b, componentActivity, shareContext, iShareCallback, str);
                }
            });
        } else if (shareMessageM49752b.isUseNewStrategy()) {
            AbstractC17538b.m57283a(componentActivity, this, getUnitInfo(), shareContext, iShareCallback, shareMessageM49752b);
        } else {
            shareMessageM49752b.setContent(AbstractC14082e.m49761a(shareMessageM49752b.getShortUrl(), shareMessageM49752b));
            mo49064k(componentActivity, shareMessageM49752b, shareContext, iShareCallback);
        }
    }
}
