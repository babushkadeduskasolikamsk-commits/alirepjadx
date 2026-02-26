package p686vt;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.util.AbstractC7868j;
import com.aliexpress.module.suggestion.widget.SgProgressbarBtn;
import com.aliexpress.service.nav.Nav;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* renamed from: vt.l */
/* loaded from: classes4.dex */
public class C22585l extends AbstractC22577d {

    /* renamed from: J0 */
    public SgProgressbarBtn f67175J0;

    /* renamed from: vt.l$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C22585l.this.m71975e5();
        }
    }

    /* renamed from: d5 */
    public static C22585l m71974d5() {
        Bundle bundle = new Bundle();
        C22585l c22585l = new C22585l();
        c22585l.m9642z4(bundle);
        return c22585l;
    }

    /* renamed from: e5 */
    public final void m71975e5() {
        if (C7039f.f22165a.mo26839a()) {
            m71976f5();
        } else {
            AbstractC22815a.m72458d(this, new b());
        }
    }

    /* renamed from: f5 */
    public final void m71976f5() {
        Nav.m30740h(m9576d2()).m30750D(AbstractC7868j.m29454a());
    }

    @Override // p686vt.AbstractC22577d, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        this.f67175J0.setOnClickListener(new a());
    }

    @Override // p686vt.AbstractC22577d, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
    }

    @Override // p686vt.AbstractC22577d, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(AbstractC22580g.f67154g, (ViewGroup) null);
        this.f67175J0 = (SgProgressbarBtn) viewInflate.findViewById(AbstractC22579f.f67129b);
        return viewInflate;
    }

    /* renamed from: vt.l$b */
    public class b implements InterfaceC22816b {
        public b() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            C22585l.this.m71976f5();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }
    }
}
