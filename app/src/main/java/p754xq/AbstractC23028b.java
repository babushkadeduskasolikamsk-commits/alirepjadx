package p754xq;

import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import com.alibaba.aliexpress.masonry.track.AbstractC4082a;
import com.alibaba.aliexpress.masonry.track.AbstractC4084c;
import com.alibaba.aliexpress.masonry.track.C4086e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.Map;
import p498pu.C20288a;
import p498pu.InterfaceC20289b;
import p546r7.AbstractC20679a;

/* renamed from: xq.b */
/* loaded from: classes4.dex */
public abstract class AbstractC23028b extends C23031e implements InterfaceC4085d, InterfaceC20289b {

    /* renamed from: L0 */
    public String f68346L0;

    /* renamed from: M0 */
    public C20288a f68347M0 = new C20288a();

    /* renamed from: N0 */
    public C4086e f68348N0 = new C4086e(this);

    /* renamed from: B0 */
    public String mo17154B0() {
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: E3 */
    public void mo9515E3() {
        super.mo9515E3();
        try {
            TrackUtil.onPageLeave(this, false);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AEBasicDialogFragment", e11, new Object[0]);
        }
    }

    /* renamed from: H0 */
    public Map mo17146H0() {
        return null;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: I0 */
    public /* synthetic */ boolean mo17155I0() {
        return AbstractC4084c.m17153c(this);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        try {
            TrackUtil.onPageEnter(this, false, mo17146H0());
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AEBasicDialogFragment", e11, new Object[0]);
        }
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: J3 */
    public void mo9530J3(Bundle bundle) {
        super.mo9530J3(bundle);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: N1 */
    public Activity mo17147N1() {
        return m9576d2();
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: N3 */
    public void mo9540N3(Bundle bundle) {
        super.mo9540N3(bundle);
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: S0 */
    public String mo17148S0() {
        if (AbstractC8194m.m30883d(this.f68346L0)) {
            mo17150w1();
        }
        return this.f68346L0;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k
    /* renamed from: d5 */
    public void mo75d5(FragmentManager fragmentManager, String str) {
        try {
            super.mo75d5(fragmentManager, str);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AEBasicDialogFragment", e11, new Object[0]);
        }
    }

    public String getPage() {
        return null;
    }

    public String getSPM_B() {
        return null;
    }

    @Override // p498pu.InterfaceC20289b
    /* renamed from: j1 */
    public C20288a mo29831j1() {
        return this.f68347M0;
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: n1 */
    public /* synthetic */ Object mo17149n1() {
        return AbstractC4082a.m17145a(this);
    }

    public boolean needTrack() {
        return false;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        try {
            m9576d2();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AEBasicDialogFragment", e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4085d
    /* renamed from: r1 */
    public C4086e mo17156r1() {
        return this.f68348N0;
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.mo9621s3(layoutInflater, viewGroup, bundle);
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, androidx.fragment.app.Fragment
    /* renamed from: v3 */
    public void mo792v3() {
        super.mo792v3();
        try {
            TrackUtil.onPageDestroy(this, false);
        } catch (Exception e11) {
            AbstractC8190i.m30866d("AEBasicDialogFragment", e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    /* renamed from: w1 */
    public void mo17150w1() {
        this.f68346L0 = AbstractC20679a.m66168b(AbstractC8160a.m30717b());
    }
}
