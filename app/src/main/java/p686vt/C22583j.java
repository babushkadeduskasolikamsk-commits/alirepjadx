package p686vt;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.suggestion.AbstractC8097b;
import com.aliexpress.module.suggestion.widget.SgEditText;
import com.aliexpress.module.suggestion.widget.SgProgressbarBtn;
import com.aliexpress.service.utils.AbstractC8194m;
import p548r9.AbstractC20694c;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* renamed from: vt.j */
/* loaded from: classes4.dex */
public class C22583j extends AbstractC8097b {

    /* renamed from: Q0 */
    public SgEditText f67161Q0;

    /* renamed from: R0 */
    public SgEditText f67162R0;

    /* renamed from: S0 */
    public SgProgressbarBtn f67163S0;

    /* renamed from: T0 */
    public String f67164T0 = "";

    /* renamed from: vt.j$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            C22583j.this.m71965x5();
        }
    }

    /* renamed from: v5 */
    private void m71963v5() {
        if (AbstractC8194m.m30886g(this.f67164T0)) {
            this.f67161Q0.setText(this.f67164T0);
            this.f67161Q0.requestFocus();
        }
        if (AbstractC8194m.m30886g(this.f24910K0)) {
            this.f67162R0.setText(this.f24910K0);
        }
    }

    /* renamed from: w5 */
    public static C22583j m71964w5(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("special_suggestion_hint_text", str);
        C22583j c22583j = new C22583j();
        c22583j.m9642z4(bundle);
        return c22583j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: x5 */
    public void m71965x5() {
        if (C7039f.f22165a.mo26839a()) {
            m71966y5();
        } else {
            AbstractC22815a.m72458d(this, new b());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y5 */
    public void m71966y5() {
        String strTrim = this.f67161Q0.getText().toString().trim();
        if (AbstractC8194m.m30883d(strTrim)) {
            this.f67161Q0.requestFocus();
            m30401s5(AbstractC22581h.f67160c, ToastUtil.ToastType.INFO);
            return;
        }
        String strTrim2 = this.f67162R0.getText().toString().trim();
        if (AbstractC8194m.m30883d(strTrim2)) {
            this.f67162R0.requestFocus();
            m30401s5(AbstractC22581h.f67159b, ToastUtil.ToastType.INFO);
        } else if (!AbstractC8194m.m30884e(strTrim2)) {
            this.f67162R0.requestFocus();
            m30401s5(AbstractC22581h.f67158a, ToastUtil.ToastType.INFO);
        } else {
            this.f67163S0.setEnabled(false);
            this.f67163S0.setProgressBarVisibility(0);
            TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
            m30399p5("", strTrim, null, strTrim2, trafficService != null ? trafficService.getUA(null) : "");
        }
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b
    /* renamed from: e5 */
    public String mo30390e5() {
        return "Request an app feature";
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b, p686vt.AbstractC22577d, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        Bundle bundleM9588h2 = m9588h2();
        if (bundleM9588h2 != null) {
            this.f67164T0 = bundleM9588h2.getString("special_suggestion_hint_text");
        }
        this.f67163S0.setOnClickListener(new a());
        m71963v5();
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b
    /* renamed from: m5 */
    public void mo30365m5() {
        super.mo30365m5();
        this.f67163S0.setEnabled(true);
        this.f67163S0.setProgressBarVisibility(8);
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b
    /* renamed from: n5 */
    public void mo30366n5() {
        super.mo30366n5();
        this.f67163S0.setEnabled(true);
        this.f67163S0.setProgressBarVisibility(8);
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b, p686vt.AbstractC22577d, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b
    /* renamed from: r5 */
    public void mo30367r5(String str) {
        if (AbstractC8194m.m30886g(str)) {
            this.f67162R0.setText(str);
        }
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b, p686vt.AbstractC22577d, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(AbstractC22580g.f67151d, (ViewGroup) null);
        this.f67161Q0 = (SgEditText) viewInflate.findViewById(AbstractC22579f.f67133f);
        this.f67162R0 = (SgEditText) viewInflate.findViewById(AbstractC22579f.f67132e);
        this.f67163S0 = (SgProgressbarBtn) viewInflate.findViewById(AbstractC22579f.f67144q);
        return viewInflate;
    }

    /* renamed from: vt.j$b */
    public class b implements InterfaceC22816b {
        public b() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            C22583j.this.m71966y5();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }
    }
}
