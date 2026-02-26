package p686vt;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.SpinnerAdapter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.module.suggestion.AbstractC8097b;
import com.aliexpress.module.suggestion.widget.SgSpinner;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.List;
import p683vq.AbstractC22570a;
import rd0.C20766f;

/* renamed from: vt.k */
/* loaded from: classes4.dex */
public class C22584k extends AbstractC22570a implements AdapterView.OnItemSelectedListener {

    /* renamed from: L0 */
    public FragmentManager f67167L0;

    /* renamed from: N0 */
    public SgSpinner f67169N0;

    /* renamed from: O0 */
    public ArrayAdapter f67170O0;

    /* renamed from: P0 */
    public CharSequence f67171P0;

    /* renamed from: S0 */
    public String f67174S0;

    /* renamed from: M0 */
    public String[] f67168M0 = null;

    /* renamed from: Q0 */
    public int f67172Q0 = 0;

    /* renamed from: R0 */
    public String f67173R0 = "";

    /* renamed from: h5 */
    public static C22584k m71967h5(int i11, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("show_which_suggestion_item", i11);
        bundle.putString("special_suggestion_hint_text", str);
        C22584k c22584k = new C22584k();
        c22584k.m9642z4(bundle);
        return c22584k;
    }

    @Override // p683vq.AbstractC22570a
    /* renamed from: f5 */
    public void mo71958f5() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null) {
            fragmentActivityM9576d2.finish();
        }
    }

    @Override // p683vq.AbstractC22570a
    /* renamed from: g5 */
    public void mo71959g5() {
        try {
            this.f67174S0 = C7039f.f22165a.m26850i().email;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SgContainnerFragment", e11, new Object[0]);
        }
        List listM9705F0 = m9576d2().m9661l1().m9705F0();
        if (listM9705F0 != null) {
            int size = listM9705F0.size();
            for (int i11 = 0; i11 < size; i11++) {
                Fragment fragment = (Fragment) listM9705F0.get(i11);
                if (fragment instanceof AbstractC8097b) {
                    ((AbstractC8097b) fragment).m30400q5(this.f67174S0);
                }
            }
        }
    }

    @Override // p683vq.AbstractC22570a, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) throws Resources.NotFoundException {
        super.mo9592i3(bundle);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            this.f67172Q0 = bundleM9588h2.getInt("show_which_suggestion_item", 0);
            this.f67173R0 = bundleM9588h2.getString("special_suggestion_hint_text");
        }
        ArrayAdapter<CharSequence> arrayAdapterCreateFromResource = ArrayAdapter.createFromResource(m9576d2(), AbstractC22578e.f67127b, AbstractC22580g.f67157j);
        this.f67170O0 = arrayAdapterCreateFromResource;
        arrayAdapterCreateFromResource.setDropDownViewResource(R.layout.simple_spinner_dropdown_item);
        this.f67169N0.setAdapter((SpinnerAdapter) this.f67170O0);
        this.f67169N0.setOnItemSelectedListener(this);
        String[] stringArray = m9520G2().getStringArray(AbstractC22578e.f67127b);
        int length = stringArray != null ? stringArray.length : 0;
        int i11 = this.f67172Q0;
        if (i11 < length) {
            this.f67169N0.setSelection(i11);
            this.f67171P0 = (CharSequence) this.f67170O0.getItem(this.f67172Q0);
        }
    }

    /* renamed from: i5 */
    public final void m71968i5() {
        try {
            this.f67167L0.m9794r().m10025q(AbstractC22579f.f67131d, C22582i.m71960z5(), "SgAppBugFragment").mo9919h();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SgContainnerFragment", e11, new Object[0]);
        }
    }

    /* renamed from: j5 */
    public final void m71969j5() {
        try {
            this.f67167L0.m9794r().m10024p(AbstractC22579f.f67131d, C22583j.m71964w5(this.f67173R0)).mo9919h();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SgContainnerFragment", e11, new Object[0]);
        }
    }

    /* renamed from: k5 */
    public final void m71970k5() {
        try {
            this.f67167L0.m9794r().m10024p(AbstractC22579f.f67131d, C22585l.m71974d5()).mo9919h();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SgContainnerFragment", e11, new Object[0]);
        }
    }

    /* renamed from: l5 */
    public final void m71971l5() {
        try {
            this.f67167L0.m9794r().m10025q(AbstractC22579f.f67131d, C22587n.m71980z5(), "SgUserGroupFragment").mo9919h();
        } catch (Exception e11) {
            AbstractC8190i.m30866d("SgContainnerFragment", e11, new Object[0]);
        }
    }

    @Override // p754xq.AbstractC23029c, com.alibaba.aliexpress.masonry.track.InterfaceC4083b
    public boolean needTrack() {
        return false;
    }

    @Override // p683vq.AbstractC22570a, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        this.f67167L0 = m9576d2().m9661l1();
        this.f67168M0 = m9520G2().getStringArray(AbstractC22578e.f67127b);
        C20766f.f61365a.m66502f(this);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i11, long j11) {
        if (i11 == 0) {
            m71968i5();
            return;
        }
        if (i11 == 1) {
            m71969j5();
        } else if (i11 == 2) {
            m71970k5();
        } else {
            if (i11 != 3) {
                return;
            }
            m71971l5();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(AbstractC22580g.f67152e, (ViewGroup) null);
        this.f67169N0 = (SgSpinner) viewInflate.findViewById(AbstractC22579f.f67145r);
        return viewInflate;
    }

    @Override // p683vq.AbstractC22570a, p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() throws Exception {
        super.mo9624t3();
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
