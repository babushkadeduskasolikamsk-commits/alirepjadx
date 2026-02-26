package pt;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import at.AbstractC3086a;
import at.AbstractC3087b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.snsauth.user.ins.sdk.model.InsAccessToken;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.framework.manager.shipTo.C7940a;
import com.aliexpress.module.share.service.FinishListener;
import com.aliexpress.module.share.service.IShareCallback;
import com.aliexpress.module.share.service.IShareStatisticProvider;
import com.aliexpress.module.share.service.ShareConstants;
import com.aliexpress.module.share.service.ShareContext;
import com.aliexpress.module.share.service.pojo.message.ShareMessage;
import com.aliexpress.module.share.service.unit.IShareUnit;
import com.aliexpress.module.share.service.unit.UnitInfo;
import com.aliexpress.service.utils.AbstractC8182a;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p166dt.AbstractC14079b;
import p252h.AbstractC14982b;
import p342jt.C17544h;
import p563rq.AbstractC20862g;
import p607sp.AbstractC21585b;
import p754xq.AbstractC23028b;
import st.AbstractC21600h;

/* renamed from: pt.a */
/* loaded from: classes4.dex */
public class C20284a extends AbstractC23028b {

    /* renamed from: O0 */
    public int f59660O0;

    /* renamed from: P0 */
    public List f59661P0;

    /* renamed from: Q0 */
    public ShareMessage f59662Q0;

    /* renamed from: R0 */
    public IShareCallback f59663R0;

    /* renamed from: S0 */
    public ShareContext f59664S0;

    /* renamed from: T0 */
    public FinishListener f59665T0;

    /* renamed from: U0 */
    public GridView f59666U0;

    /* renamed from: V0 */
    public TextView f59667V0;

    /* renamed from: W0 */
    public d f59668W0;

    /* renamed from: X0 */
    public boolean f59669X0;

    /* renamed from: Y0 */
    public HashMap f59670Y0 = new HashMap();

    /* renamed from: Z0 */
    public IShareCallback f59671Z0 = new c();

    /* renamed from: pt.a$a */
    public class a implements AdapterView.OnItemClickListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
            IShareUnit item = C20284a.this.f59668W0.getItem(i11);
            if (item != null && item.getUnitInfo() != null) {
                item.getUnitInfo().setFromMorePage(true);
            }
            if (item != null) {
                if (!AbstractC14982b.m52392a(C20284a.this.m9576d2())) {
                    C20284a.this.f59671Z0.onShareFailed(null, C20284a.this.f59662Q0, ShareConstants.PARAMS_INVALID, null);
                    return;
                }
                try {
                    AbstractC21600h.f63960a = System.currentTimeMillis();
                    AbstractC21600h.f63962c = C7940a.f24493a.mo29931b().getCountry().getIsoCode();
                    if (AbstractC8182a.m30819B(C20284a.this.m9594j2())) {
                        AbstractC21600h.f63964e = MtopJSBridge.MtopJSCustomParam.Value.NEED_LOGIN_YES;
                    } else {
                        AbstractC21600h.f63964e = "false";
                    }
                    AbstractC21600h.f63961b = ShareConstants.getSnsNameByPkgId(item.getUnitInfo().getPkgId());
                } catch (Exception unused) {
                }
                item.share(C20284a.this.m9576d2(), C20284a.this.f59662Q0, C20284a.this.f59664S0, C20284a.this.f59671Z0);
            }
        }
    }

    /* renamed from: pt.a$b */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C20284a.this.mo9956Q4();
        }
    }

    /* renamed from: pt.a$c */
    public class c implements IShareCallback {
        public c() {
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getMoreShareStatisticProvider() {
            return C20284a.this.f59663R0.getMoreShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public IShareStatisticProvider getShareStatisticProvider() {
            return C20284a.this.f59663R0.getShareStatisticProvider();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareFailed(IShareUnit iShareUnit, ShareMessage shareMessage, String str, String str2) {
            C20284a.this.f59669X0 = true;
            if (C20284a.this.f59663R0 != null) {
                C20284a.this.f59663R0.onShareFailed(iShareUnit, shareMessage, str, str2);
            }
            if (!C20284a.this.m64907q5() || C20284a.this.m9617r2() == null) {
                return;
            }
            C20284a.this.mo9956Q4();
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onShareSucceed(IShareUnit iShareUnit, ShareMessage shareMessage) {
            C20284a.this.f59669X0 = true;
            if (C20284a.this.f59663R0 != null) {
                C20284a.this.f59663R0.onShareSucceed(iShareUnit, shareMessage);
            }
            if (C20284a.this.m64907q5()) {
                C20284a.this.mo9956Q4();
            }
        }

        @Override // com.aliexpress.module.share.service.IShareCallback
        public void onStartShare(IShareUnit iShareUnit, ShareMessage shareMessage) {
            IShareStatisticProvider shareStatisticProvider = C20284a.this.f59671Z0.getShareStatisticProvider();
            if (shareStatisticProvider != null) {
                shareStatisticProvider.onItemClicked(iShareUnit, C20284a.this.f59662Q0);
            }
            if (C20284a.this.f59663R0 != null) {
                C20284a.this.f59663R0.onStartShare(iShareUnit, shareMessage);
            }
        }
    }

    /* renamed from: pt.a$d */
    public class d extends BaseAdapter {

        /* renamed from: a */
        public List f59675a = new ArrayList();

        public d() {
        }

        @Override // android.widget.Adapter
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public IShareUnit getItem(int i11) {
            return (IShareUnit) this.f59675a.get(i11);
        }

        /* renamed from: b */
        public void m64914b(List list) {
            this.f59675a.clear();
            if (list != null && !list.isEmpty()) {
                this.f59675a.addAll(list);
            }
            notifyDataSetChanged();
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return this.f59675a.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            e eVar;
            if (view == null) {
                view = LayoutInflater.from(viewGroup.getContext()).inflate(AbstractC3087b.f11260f, viewGroup, false);
                eVar = new e(view);
                view.setTag(eVar);
            } else {
                eVar = (e) view.getTag();
            }
            IShareUnit item = getItem(i11);
            if (item != null && item.getUnitInfo() != null) {
                UnitInfo unitInfo = item.getUnitInfo();
                eVar.f59678b.setText(unitInfo.getDisplayName());
                eVar.f59677a.setImageDrawable(unitInfo.getIconDrawable());
                C20284a.this.f59670Y0.put(unitInfo.getChannelName(), unitInfo.getChannelName());
            }
            return view;
        }
    }

    /* renamed from: pt.a$e */
    public static class e {

        /* renamed from: a */
        public ImageView f59677a;

        /* renamed from: b */
        public TextView f59678b;

        public e(View view) {
            this.f59677a = (ImageView) view.findViewById(AbstractC3086a.f11241e);
            this.f59678b = (TextView) view.findViewById(AbstractC3086a.f11251o);
        }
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
        if (this.f59670Y0.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        StringBuffer stringBuffer = new StringBuffer();
        Iterator it = this.f59670Y0.keySet().iterator();
        while (it.hasNext()) {
            stringBuffer.append((String) it.next());
            stringBuffer.append(",");
        }
        map.put("snsName", stringBuffer.toString());
        map.put("businessType", this.f59662Q0.getBizType());
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        try {
            map.put(InsAccessToken.USER_ID, C7039f.f22165a.m26850i().accountId);
        } catch (IllegalStateException e11) {
            e11.printStackTrace();
        }
        IShareStatisticProvider shareStatisticProvider = this.f59671Z0.getShareStatisticProvider();
        if (shareStatisticProvider != null) {
            TrackUtil.commitExposureEvent(shareStatisticProvider.getPage(), shareStatisticProvider.getExposeName(), map);
        } else {
            TrackUtil.commitExposureEvent("share_page", "share_page_icon_show", map);
        }
        this.f59670Y0.clear();
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: H0 */
    public Map mo17146H0() {
        HashMap map = new HashMap();
        map.put("businessType", this.f59662Q0.getBizType());
        map.put("country", C7940a.f24493a.mo29931b().getCountry().getIsoCode());
        try {
            map.put(InsAccessToken.USER_ID, C7039f.f22165a.m26850i().accountId);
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
        this.f59667V0 = (TextView) view.findViewById(AbstractC3086a.f11254r);
        GridView gridView = (GridView) view.findViewById(AbstractC3086a.f11240d);
        this.f59666U0 = gridView;
        gridView.setOnItemClickListener(new a());
        view.findViewById(AbstractC3086a.f11242f).setOnClickListener(new b());
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: V4 */
    public Dialog mo74V4(Bundle bundle) {
        Dialog dialog = new Dialog(m9576d2(), AbstractC20862g.f61789a);
        dialog.requestWindowFeature(1);
        dialog.setContentView(new FrameLayout(m9576d2()));
        return dialog;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public String getPage() {
        IShareStatisticProvider shareStatisticProvider = this.f59671Z0.getShareStatisticProvider();
        String page = shareStatisticProvider != null ? shareStatisticProvider.getPage() : null;
        return TextUtils.isEmpty(page) ? "PageShare" : page;
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    public String getSPM_B() {
        IShareStatisticProvider shareStatisticProvider = this.f59671Z0.getShareStatisticProvider();
        return shareStatisticProvider != null ? shareStatisticProvider.getSPM_B() : "10821108";
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        ShareMessage shareMessage;
        super.mo9592i3(bundle);
        List list = this.f59661P0;
        if (list == null || list.isEmpty() || (shareMessage = this.f59662Q0) == null || !shareMessage.isParamsValid()) {
            mo9956Q4();
            return;
        }
        Window window = m9958S4().getWindow();
        window.setGravity(80);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.dimAmount = 0.55f;
        int i11 = this.f59660O0;
        if (i11 != -1) {
            attributes.width = i11;
        }
        attributes.windowAnimations = AbstractC20862g.f61791c;
        window.setAttributes(attributes);
        d dVar = new d();
        this.f59668W0 = dVar;
        dVar.m64914b(this.f59661P0);
        this.f59666U0.setAdapter((ListAdapter) this.f59668W0);
    }

    @Override // p754xq.AbstractC23028b, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return true;
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        this.f59660O0 = AbstractC21585b.c.m69242f() ? Math.min(AbstractC21585b.c.m69240d(), AbstractC21585b.c.m69237a()) : -1;
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        if (!this.f59669X0) {
            this.f59669X0 = true;
            IShareCallback iShareCallback = this.f59663R0;
            if (iShareCallback != null) {
                iShareCallback.onShareFailed(null, this.f59662Q0, ShareConstants.SHARE_CANCELLED, null);
            }
        }
        FinishListener finishListener = this.f59665T0;
        if (finishListener != null) {
            finishListener.onFinishDialog();
            this.f59665T0 = null;
        }
    }

    /* renamed from: q5 */
    public final boolean m64907q5() {
        ShareContext shareContext = this.f59664S0;
        if (shareContext != null) {
            return shareContext.dismissWhenShareFinished;
        }
        return true;
    }

    /* renamed from: r5 */
    public void m64908r5(FinishListener finishListener) {
        this.f59665T0 = finishListener;
    }

    @Override // p754xq.AbstractC23028b, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(AbstractC3087b.f11258d, viewGroup, false);
    }

    /* renamed from: s5 */
    public void m64909s5(IShareCallback iShareCallback) {
        this.f59663R0 = iShareCallback;
    }

    /* renamed from: t5 */
    public void m64910t5(ShareContext shareContext) {
        this.f59664S0 = shareContext;
    }

    /* renamed from: u5 */
    public void m64911u5(ShareMessage shareMessage) {
        this.f59662Q0 = shareMessage;
    }

    /* renamed from: v5 */
    public void m64912v5(List list) {
        this.f59661P0 = list;
        C17544h c17544h = new C17544h(this);
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IShareUnit iShareUnit = (IShareUnit) it.next();
                if (iShareUnit instanceof AbstractC14079b) {
                    ((AbstractC14079b) iShareUnit).m49760l(c17544h);
                }
            }
        }
    }
}
