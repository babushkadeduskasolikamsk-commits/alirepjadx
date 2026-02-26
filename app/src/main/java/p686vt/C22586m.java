package p686vt;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.module.suggestion.widget.SgProgressbarBtn;
import com.aliexpress.service.nav.Nav;
import p754xq.AbstractC23029c;

/* renamed from: vt.m */
/* loaded from: classes4.dex */
public class C22586m extends AbstractC23029c {

    /* renamed from: J0 */
    public SgProgressbarBtn f67178J0;

    /* renamed from: vt.m$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C22586m.this.m71979d5();
        }
    }

    /* renamed from: c5 */
    public static C22586m m71978c5() {
        Bundle bundle = new Bundle();
        C22586m c22586m = new C22586m();
        c22586m.m9642z4(bundle);
        return c22586m;
    }

    /* renamed from: d5 */
    public final void m71979d5() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null) {
            Nav.m30740h(fragmentActivityM9576d2).m30756J(603979776).m30750D("https://m.aliexpress.com/home.htm");
        }
    }

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        this.f67178J0.setOnClickListener(new a());
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(AbstractC22580g.f67153f, (ViewGroup) null);
        this.f67178J0 = (SgProgressbarBtn) viewInflate.findViewById(AbstractC22579f.f67128a);
        return viewInflate;
    }
}
