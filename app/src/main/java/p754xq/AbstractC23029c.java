package p754xq;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.app.ActionBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import br.C3444a;
import br.InterfaceC3446c;
import com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanParam2Result;
import com.alibaba.aliexpress.masonry.track.AbstractC4082a;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.alibaba.aliexpress.masonry.track.visibility.C4089a;
import com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b;
import com.alibaba.aliexpress.masonry.track.visibility.VisibilityLifecycle;
import com.aliexpress.aer.core.localization.tools.AndroidResourcesUtils;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.framework.base.AEBasicActivity;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.mtop.wvplugin.ANetBridge;
import com.taobao.statistic.EnumC12977CT;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p487p7.InterfaceC20091a;
import p498pu.C20288a;
import p498pu.InterfaceC20289b;
import p546r7.AbstractC20679a;
import p563rq.AbstractC20861f;
import p607sp.AbstractC21585b;
import p702w9.C22713b;

/* renamed from: xq.c */
/* loaded from: classes4.dex */
public abstract class AbstractC23029c extends C23032f implements InterfaceC4085d, InterfaceC20289b, InterfaceC20091a, InterfaceC4090b {

    /* renamed from: F0 */
    public VisibilityLifecycle f68354F0;

    /* renamed from: z0 */
    public String f68361z0;

    /* renamed from: w0 */
    public String f68358w0 = null;

    /* renamed from: x0 */
    public String f68359x0 = "Route.";

    /* renamed from: y0 */
    public boolean f68360y0 = false;

    /* renamed from: A0 */
    public boolean f68349A0 = false;

    /* renamed from: B0 */
    public C20288a f68350B0 = new C20288a();

    /* renamed from: C0 */
    public boolean f68351C0 = false;

    /* renamed from: D0 */
    public Handler f68352D0 = new Handler();

    /* renamed from: E0 */
    public int f68353E0 = -1;

    /* renamed from: G0 */
    public C4086e f68355G0 = new C4086e(this);

    /* renamed from: H0 */
    public boolean f68356H0 = false;

    /* renamed from: I0 */
    public boolean f68357I0 = false;

    /* renamed from: Z4 */
    private void m72932Z4() {
        if (m9576d2() != null) {
            AbstractC21585b.c.m69243g(m9576d2());
            AbstractC21585b.c.m69245i(m9539N2(AbstractC20861f.f61785w));
            AndroidResourcesUtils.m20331b(m9520G2());
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: B0 */
    public String mo17154B0() {
        return "a2g2l";
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: C3 */
    public boolean mo9509C3(MenuItem menuItem) {
        HashMap map = new HashMap();
        try {
            map.put("MenuItem", menuItem.getTitle().toString());
            TrackUtil.onUserClick(getPage(), EnumC12977CT.MenuItem, "OptionsMenu", map);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
        return super.mo9509C3(menuItem);
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() throws Exception {
        super.mo9515E3();
        try {
            m72941a5(false);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
    }

    /* renamed from: H0 */
    public Map mo17146H0() {
        HashMap map = new HashMap();
        map.put("_lang", C4886a.m20334a());
        map.put("deviceId", AbstractC20679a.m66169c(m9594j2()));
        String strM30716a = AbstractC8160a.m30716a();
        if (strM30716a == null) {
            strM30716a = "";
        }
        map.put("memberSeq", strM30716a);
        return map;
    }

    @Override // com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: H4 */
    public void mo9525H4(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            if (!intent.getBooleanExtra("ignoreSpm", false)) {
                TrackUtil.injectSpmUrl2Intent(intent, this);
            }
            super.mo9525H4(intent);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public /* synthetic */ boolean mo17155I0() {
        return AbstractC4084c.m17153c(this);
    }

    @Override // p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        this.f68349A0 = false;
        try {
            m72941a5(true);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
    }

    @Override // com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
        this.f68349A0 = true;
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: L0 */
    public void mo17185L0(InterfaceC20091a interfaceC20091a) {
        if (needTrack()) {
            TrackUtil.updateSpm(m9576d2(), this);
            TrackUtil.onPageLeave(this, false);
        }
    }

    @Override // com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        super.mo9538M3(view, bundle);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public Activity mo17147N1() {
        return m9576d2();
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: N3 */
    public void mo9540N3(Bundle bundle) {
        super.mo9540N3(bundle);
        this.f68349A0 = false;
    }

    @Override // p754xq.C23032f
    /* renamed from: O4 */
    public void mo30389O4(BusinessResult businessResult) {
        super.mo30389O4(businessResult);
        GdmOceanParam2Result.Head head = (GdmOceanParam2Result.Head) businessResult.get(ANetBridge.KEY_HEADER);
        if (head == null || !AbstractC8194m.m30886g(head.f13891ab)) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put("ab", head.f13891ab);
        TrackUtil.onPageUpdatePageProperties(this, false, map);
    }

    /* renamed from: Q4 */
    public boolean m72933Q4(boolean z11) {
        if (!m72939X4()) {
            return !m9568a3() && z11 && m72938W4();
        }
        boolean z12 = this.f68356H0;
        return (!z12 || z11) && z12 && m9547R2() && m72938W4();
    }

    /* renamed from: R4 */
    public void m72934R4() {
        if (C22713b.m72318f() && this.f68353E0 >= 0) {
            C22713b.m72319g(m9576d2(), this.f68353E0, 200);
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public String mo17148S0() {
        if (AbstractC8194m.m30883d(this.f68361z0)) {
            mo17150w1();
        }
        return TrackUtil.normalizedPageId(getPage(), this.f68361z0);
    }

    /* renamed from: S4 */
    public String mo29645S4() {
        return getClass().getName();
    }

    /* renamed from: T4 */
    public FragmentActivity m72935T4() {
        return m9576d2();
    }

    /* renamed from: U4 */
    public ActionBar m72936U4() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 instanceof AEBasicActivity) {
            return ((AEBasicActivity) fragmentActivityM9576d2).m1334T1();
        }
        return null;
    }

    /* renamed from: V4 */
    public final boolean m72937V4(Fragment fragment) {
        if (fragment.m9568a3()) {
            return false;
        }
        Fragment fragmentM9640z2 = fragment.m9640z2();
        if (fragmentM9640z2 == null) {
            return true;
        }
        return m72937V4(fragmentM9640z2);
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: W0 */
    public void mo17186W0(InterfaceC20091a interfaceC20091a) {
        Map mapMo17146H0;
        if (needTrack()) {
            TrackUtil.updateCurPage(this);
            try {
                mapMo17146H0 = mo17146H0();
            } catch (Exception e11) {
                AbstractC8190i.m30865c(this.f68358w0, "getKvMap has exception" + e11, new Object[0]);
                mapMo17146H0 = null;
            }
            TrackUtil.onPageEnter(this, false, mapMo17146H0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: W4 */
    public boolean m72938W4() {
        Fragment fragmentM9640z2 = m9640z2();
        if (fragmentM9640z2 == 0) {
            return true;
        }
        if (!(fragmentM9640z2 instanceof InterfaceC20091a)) {
            return fragmentM9640z2.m9586g3();
        }
        if (VisibilityLifecycle.VisibleState.VISIBLE.equals(((InterfaceC20091a) fragmentM9640z2).getVisibilityLifecycle().getCurrentState())) {
            return fragmentM9640z2 instanceof AbstractC23029c ? ((AbstractC23029c) fragmentM9640z2).m72938W4() : m72937V4(fragmentM9640z2);
        }
        return false;
    }

    /* renamed from: X4 */
    public boolean m72939X4() {
        return !m9547R2() || this.f68356H0;
    }

    @Override // p487p7.InterfaceC20091a
    /* renamed from: Y0 */
    public VisibilityLifecycle getVisibilityLifecycle() {
        VisibilityLifecycle visibilityLifecycle = this.f68354F0;
        if (visibilityLifecycle != null) {
            return visibilityLifecycle;
        }
        C4089a c4089a = new C4089a(this);
        this.f68354F0 = c4089a;
        return c4089a;
    }

    /* renamed from: Y4 */
    public void m72940Y4(Bundle bundle) {
        if (bundle != null) {
            this.f68360y0 = true;
        }
    }

    /* renamed from: a5 */
    public void m72941a5(boolean z11) {
        List<Fragment> listM9705F0;
        if (m72933Q4(z11)) {
            getVisibilityLifecycle().mo17177a();
        } else if (!m72939X4() || this.f68356H0) {
            getVisibilityLifecycle().mo17180d();
        }
        if (m9591i2() == null || (listM9705F0 = m9591i2().m9705F0()) == null || listM9705F0.size() <= 0) {
            return;
        }
        for (Fragment fragment : listM9705F0) {
            if ((fragment instanceof AbstractC23029c) && fragment.m9562Y2()) {
                ((AbstractC23029c) fragment).m72941a5(z11);
            }
        }
    }

    public String getPage() {
        return null;
    }

    public String getSPM_B() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        this.f68357I0 = true;
        if (m72939X4() && m72933Q4(m9547R2())) {
            m72941a5(true);
        }
    }

    @Override // p498pu.InterfaceC20289b
    /* renamed from: j1 */
    public C20288a mo29831j1() {
        return this.f68350B0;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: n1 */
    public /* synthetic */ Object mo17149n1() {
        return AbstractC4082a.m17145a(this);
    }

    public boolean needTrack() {
        return false;
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        m72940Y4(bundle);
        getVisibilityLifecycle().mo17178b(this);
        TrackUtil.updateCurPage(this);
        if (this.f68358w0 == null) {
            if (getPage() != null) {
                this.f68358w0 = getPage();
            } else {
                this.f68358w0 = mo29645S4();
            }
            this.f68359x0 = "Route." + this.f68358w0;
        }
        AbstractC8190i.m30867e(this.f68359x0, "==" + getPage() + "== onCreate==isRecreate " + this.f68360y0, new Object[0]);
        InterfaceC3446c interfaceC3446cM15331a = C3444a.m15330b().m15331a();
        if (interfaceC3446cM15331a.mo15332a() && needTrack() && !TextUtils.isEmpty(getPage())) {
            interfaceC3446cM15331a.mo15333b(m9576d2().getWindow().getDecorView(), mo17156r1().m17163f());
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        m72932Z4();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public C4086e mo17156r1() {
        return this.f68355G0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: r3 */
    public void mo9618r3(Menu menu, MenuInflater menuInflater) {
        super.mo9618r3(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        TrackUtil.onPageDestroy(this, false);
        super.mo792v3();
        this.f68350B0.m64948b();
        m72934R4();
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: w1 */
    public void mo17150w1() {
        this.f68361z0 = AbstractC20679a.m66168b(AbstractC8160a.m30717b());
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: y3 */
    public void mo9638y3(boolean z11) {
        super.mo9638y3(z11);
        try {
            m72941a5(!z11);
        } catch (Exception e11) {
            AbstractC8190i.m30866d(this.f68358w0, e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.visibility.InterfaceC4090b
    /* renamed from: G0 */
    public void mo17184G0(InterfaceC20091a interfaceC20091a, VisibilityLifecycle.VisibleState visibleState) {
    }
}
