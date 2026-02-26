package pt;

import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import at.AbstractC3086a;
import at.AbstractC3087b;
import at.AbstractC3089d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.FinishListener;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.ShareLog;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import p166dt.AbstractC14079b;
import p342jt.AbstractC17543g;
import p342jt.C17544h;
import p374ku.C18780e;
import p531qt.C20518a;
import p563rq.AbstractC20862g;
import p607sp.AbstractC21585b;
import p754xq.AbstractC23028b;
import st.AbstractC21595c;
import st.AbstractC21596d;
import st.C21594b;

/* renamed from: pt.b */
/* loaded from: classes4.dex */
public class C20285b extends AbstractC23028b {

    /* renamed from: O0 */
    public int f59679O0;

    /* renamed from: P0 */
    public List f59680P0;

    /* renamed from: Q0 */
    public ShareMessage f59681Q0;

    /* renamed from: R0 */
    public IShareCallback f59682R0;

    /* renamed from: S0 */
    public ShareContext f59683S0;

    /* renamed from: T0 */
    public FinishListener f59684T0;

    /* renamed from: U0 */
    public RecyclerView f59685U0;

    /* renamed from: V0 */
    public RecyclerView f59686V0;

    /* renamed from: W0 */
    public boolean f59687W0;

    /* renamed from: Y0 */
    public LinearLayout f59689Y0;

    /* renamed from: X0 */
    public HashMap f59688X0 = new HashMap();

    /* renamed from: Z0 */
    public C17544h f59690Z0 = new C17544h(this);

    /* renamed from: a1 */
    public C20518a.b f59691a1 = new d();

    /* renamed from: b1 */
    public IShareCallback f59692b1 = new f();

    /* renamed from: pt.b$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C20285b.this.mo9956Q4();
        }
    }

    /* renamed from: pt.b$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C20285b.this.mo9956Q4();
        }
    }

    /* renamed from: pt.b$d */
    public class d implements C20518a.b {
        public d() {
        }

        @Override // p531qt.C20518a.b
        /* renamed from: a */
        public void mo64930a(int i11, IShareUnit iShareUnit) {
            if (iShareUnit != null) {
                if (C20285b.this.m9576d2() == null || C20285b.this.f59681Q0 == null) {
                    C20285b.this.f59692b1.onShareFailed(null, C20285b.this.f59681Q0, ShareConstants.PARAMS_INVALID, null);
                } else {
                    iShareUnit.share(C20285b.this.m9576d2(), AbstractC17543g.m57295e(C20285b.this.m9576d2(), C20285b.this.f59681Q0, i11, iShareUnit), C20285b.this.f59683S0, C20285b.this.f59692b1);
                }
            }
        }

        @Override // p531qt.C20518a.b
        /* renamed from: b */
        public void mo64931b(UnitInfo unitInfo) {
            C20285b.this.f59688X0.put(unitInfo.getChannelName(), unitInfo.getChannelName());
        }
    }

    /* renamed from: pt.b$e */
    public class e extends RecyclerView.AbstractC2573o {
        public e() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2573o
        /* renamed from: a */
        public boolean mo11991a(int i11, int i12) {
            TrackUtil.commitEvent("AEShareChannelDidScroll", new Properties());
            return false;
        }
    }

    /* renamed from: pt.b$f */
    public class f implements IShareCallback {
        public f() {
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return C20285b.this.f59682R0.getMoreShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return C20285b.this.f59682R0.getShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) {
            C20285b.this.f59687W0 = true;
            AbstractC21596d.m69272d(C20285b.this.m9594j2(), iShareUnit, shareMessage, "code:" + str + " reason" + str2);
            if (C20285b.this.f59682R0 != null) {
                C20285b.this.f59682R0.onShareFailed(iShareUnit, shareMessage, str, str2);
            }
            if (C20285b.this.m64922q5() && C20285b.this.m9617r2() != null) {
                C20285b.this.mo9956Q4();
            }
            AbstractC8190i.m30863a(ShareLog.TAG, "shareFail ******************* ", new Object[0]);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) {
            C20285b.this.f59687W0 = true;
            AbstractC21596d.m69272d(C20285b.this.m9594j2(), iShareUnit, shareMessage, "success");
            try {
                HashMap map = new HashMap();
                if (iShareUnit != null && iShareUnit.getUnitInfo() != null) {
                    map.put("snsName", ShareConstants.getSnsNameByPkgId(iShareUnit.getUnitInfo().getPkgId()));
                    if (iShareUnit.getUnitInfo().isFromMorePage()) {
                        map.put("from", "more_pannel");
                    }
                }
                if (!TextUtils.isEmpty(shareMessage.getSpreadType())) {
                    map.put("spreadType", shareMessage.getSpreadType());
                }
                map.put(ShareConstants.SHARE_BIZTYPE, shareMessage.getBizType());
                map.put("material", shareMessage.getMaterial());
                map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
                map.put("templateId", shareMessage.getTemplateId());
                map.put("pannelBucketStatus", C21594b.f63954a.m69263a());
                TrackUtil.onUserClick(C20285b.this.getPage(), "share_page_click", map);
            } catch (Exception unused) {
            }
            if (iShareUnit != null) {
                AbstractC21595c.m69268c(ShareConstants.getSnsNameByPkgId(iShareUnit.getUnitInfo().getPkgId()));
            }
            if (C20285b.this.f59682R0 != null) {
                C20285b.this.f59682R0.onShareSucceed(iShareUnit, shareMessage);
            }
            if (C20285b.this.m64922q5()) {
                C20285b.this.mo9956Q4();
            }
            AbstractC8190i.m30863a(ShareLog.TAG, "shareSuccess ******************* ", new Object[0]);
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
            IShareStatisticProvider shareStatisticProvider = C20285b.this.f59692b1.getShareStatisticProvider();
            if (shareStatisticProvider != null) {
                shareStatisticProvider.onItemClicked(iShareUnit, C20285b.this.f59681Q0);
            }
            if (C20285b.this.f59682R0 != null) {
                C20285b.this.f59682R0.onStartShare(iShareUnit, shareMessage);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public boolean m64922q5() {
        ShareContext shareContext = this.f59683S0;
        if (shareContext != null) {
            return shareContext.dismissWhenShareFinished;
        }
        return true;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public String mo17154B0() {
        return "a2g2l";
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        m64924r5();
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        HashMap map = new HashMap();
        map.put("businessType", this.f59681Q0.getBizType());
        map.put("pannelBucketStatus", C21594b.f63954a.m69263a());
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        map.put("material", this.f59681Q0.getMaterial());
        if (!TextUtils.isEmpty(this.f59681Q0.getSpreadType())) {
            map.put("spreadType", this.f59681Q0.getSpreadType());
        }
        try {
            C7039f c7039f = C7039f.f22165a;
            if (c7039f.m26850i().accountId == null) {
                return map;
            }
            map.put(InsAccessToken.USER_ID, c7039f.m26850i().accountId);
            return map;
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
            return map;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        super.mo9538M3(view, bundle);
        this.f59685U0 = (RecyclerView) view.findViewById(AbstractC3086a.f11245i);
        this.f59686V0 = (RecyclerView) view.findViewById(AbstractC3086a.f11246j);
        ((LinearLayout) view.findViewById(AbstractC3086a.f11239c)).setOnClickListener(new a());
        view.findViewById(AbstractC3086a.f11242f).setOnClickListener(new b());
        LinearLayout linearLayout = (LinearLayout) view.findViewById(AbstractC3086a.f11244h);
        this.f59689Y0 = linearLayout;
        linearLayout.setOnClickListener(new c());
        this.f59689Y0.setVisibility(8);
        OrangeConfig.getInstance().getConfig(ShareConstants.SAHRE_BENEFITS_CONFIG, ShareConstants.SHARE_BENEFITS_DX_USE_DXVIEW, "false");
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        Dialog dialog = new Dialog(m9576d2(), AbstractC3089d.f11274b);
        dialog.requestWindowFeature(1);
        dialog.setContentView(new FrameLayout(m9576d2()));
        return dialog;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        IShareStatisticProvider shareStatisticProvider = this.f59692b1.getShareStatisticProvider();
        String page = shareStatisticProvider != null ? shareStatisticProvider.getPage() : null;
        return TextUtils.isEmpty(page) ? "PageShare" : page;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        IShareStatisticProvider shareStatisticProvider = this.f59692b1.getShareStatisticProvider();
        return shareStatisticProvider != null ? shareStatisticProvider.getSPM_B() : "10821108";
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        List list;
        ShareMessage shareMessage;
        super.mo9592i3(bundle);
        if (m9958S4().getWindow() == null || (list = this.f59680P0) == null || list.isEmpty() || (shareMessage = this.f59681Q0) == null || !shareMessage.isParamsValid()) {
            mo9955P4();
            return;
        }
        Window window = m9958S4().getWindow();
        window.setGravity(0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = -1;
        attributes.dimAmount = 0.55f;
        int i11 = this.f59679O0;
        if (i11 != -1) {
            attributes.width = i11;
        }
        attributes.windowAnimations = AbstractC20862g.f61791c;
        window.setAttributes(attributes);
        m64923p5();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: j3 */
    public void mo9595j3(int i11, int i12, Intent intent) {
        C18780e.m60429b().m60430a().mo30726d();
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return false;
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        this.f59679O0 = AbstractC21585b.c.m69242f() ? Math.min(AbstractC21585b.c.m69240d(), AbstractC21585b.c.m69237a()) : -1;
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (!this.f59687W0) {
            this.f59687W0 = true;
            IShareCallback iShareCallback = this.f59682R0;
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, this.f59681Q0, ShareConstants.SHARE_CANCELLED, null);
            }
        }
        FinishListener finishListener = this.f59684T0;
        if (finishListener != null) {
            finishListener.onFinishDialog();
            this.f59684T0 = null;
        }
    }

    @Override // androidx.fragment.app.Fragment, androidx.core.app.AbstractC1528b.h
    public void onRequestPermissionsResult(int i11, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        AbstractC21596d.m69271c(this, null, i11);
    }

    /* renamed from: p5 */
    public final void m64923p5() {
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(m9594j2());
        linearLayoutManager.setOrientation(0);
        this.f59685U0.setLayoutManager(linearLayoutManager);
        this.f59685U0.setOnFlingListener(new e());
        LinearLayoutManager linearLayoutManager2 = new LinearLayoutManager(m9594j2());
        linearLayoutManager2.setOrientation(0);
        this.f59686V0.setLayoutManager(linearLayoutManager2);
        C20518a c20518a = new C20518a(AbstractC17543g.m57291a(this.f59680P0), this.f59691a1);
        C20518a c20518a2 = new C20518a(AbstractC17543g.m57292b(this.f59680P0), this.f59691a1);
        this.f59685U0.setAdapter(c20518a);
        this.f59686V0.setAdapter(c20518a2);
    }

    /* renamed from: r5 */
    public final void m64924r5() {
        if (this.f59688X0.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        Iterator it = this.f59688X0.keySet().iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(",");
        }
        map.put("snsName", sb2.toString());
        map.put("businessType", this.f59681Q0.getBizType());
        map.put("material", this.f59681Q0.getMaterial());
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        if (!TextUtils.isEmpty(this.f59681Q0.getSpreadType())) {
            map.put("spreadType", this.f59681Q0.getSpreadType());
        }
        try {
            C7039f c7039f = C7039f.f22165a;
            if (c7039f.m26850i() != null && c7039f.m26850i().accountId != null) {
                map.put(InsAccessToken.USER_ID, c7039f.m26850i().accountId);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        map.put("pannelBucketStatus", C21594b.f63954a.m69263a());
        IShareStatisticProvider shareStatisticProvider = this.f59692b1.getShareStatisticProvider();
        if (shareStatisticProvider != null) {
            TrackUtil.commitExposureEvent(shareStatisticProvider.getPage(), shareStatisticProvider.getExposeName(), map);
        } else {
            TrackUtil.commitExposureEvent("share_page", "share_page_icon_show", map);
        }
        this.f59688X0.clear();
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(AbstractC3087b.f11259e, viewGroup, false);
    }

    /* renamed from: s5 */
    public void m64925s5(FinishListener finishListener) {
        this.f59684T0 = finishListener;
    }

    /* renamed from: t5 */
    public void m64926t5(IShareCallback iShareCallback) {
        this.f59682R0 = iShareCallback;
    }

    /* renamed from: u5 */
    public void m64927u5(ShareContext shareContext) {
        this.f59683S0 = shareContext;
    }

    /* renamed from: v5 */
    public void m64928v5(ShareMessage shareMessage) {
        this.f59681Q0 = shareMessage;
    }

    /* renamed from: w5 */
    public void m64929w5(List list) {
        this.f59680P0 = list;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IShareUnit iShareUnit = (IShareUnit) it.next();
                if (iShareUnit instanceof AbstractC14079b) {
                    ((AbstractC14079b) iShareUnit).m49760l(this.f59690Z0);
                }
            }
        }
    }

    /* renamed from: pt.b$c */
    public class c implements View.OnClickListener {
        public c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    }
}
