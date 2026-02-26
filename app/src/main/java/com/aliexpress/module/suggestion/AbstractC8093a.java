package com.aliexpress.module.suggestion;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.framework.inject.traffic.TrafficService;
import com.aliexpress.module.suggestion.AbstractC8097b;
import com.aliexpress.module.suggestion.Photo1r5p;
import com.aliexpress.module.suggestion.widget.SgEditText;
import com.aliexpress.module.suggestion.widget.SgProgressbarBtn;
import com.aliexpress.service.utils.AbstractC8194m;
import java.util.List;
import p548r9.AbstractC20694c;
import p686vt.AbstractC22579f;
import p686vt.AbstractC22580g;
import p686vt.AbstractC22581h;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* renamed from: com.aliexpress.module.suggestion.a */
/* loaded from: classes4.dex */
public abstract class AbstractC8093a extends AbstractC8097b implements Photo1r5p.InterfaceC8088b {

    /* renamed from: Q0 */
    public SgEditText f24889Q0;

    /* renamed from: R0 */
    public Photo1r5p f24890R0;

    /* renamed from: S0 */
    public SgEditText f24891S0;

    /* renamed from: T0 */
    public SgProgressbarBtn f24892T0;

    /* renamed from: U0 */
    public c f24893U0;

    /* renamed from: com.aliexpress.module.suggestion.a$a */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            AbstractC8093a.this.m30370x5();
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.a$b */
    public class b implements InterfaceC22816b {
        public b() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            AbstractC8093a.this.m30371y5();
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.a$c */
    public interface c extends AbstractC8097b.c {
        /* renamed from: C */
        void mo30358C(List list);

        /* renamed from: w */
        void mo30361w(List list);
    }

    @Override // com.aliexpress.module.suggestion.Photo1r5p.InterfaceC8088b
    /* renamed from: C */
    public void mo30353C(List list) {
        c cVar = this.f24893U0;
        if (cVar != null) {
            cVar.mo30358C(list);
        }
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b, p686vt.AbstractC22577d, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        this.f24890R0.setPhotoListener(this);
        this.f24892T0.setOnClickListener(new a());
        m30369w5();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.module.suggestion.AbstractC8097b, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: k3 */
    public void mo9598k3(Activity activity) {
        super.mo9598k3(activity);
        if (activity instanceof c) {
            this.f24893U0 = (c) activity;
        }
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b
    /* renamed from: m5 */
    public void mo30365m5() {
        super.mo30365m5();
        this.f24892T0.setEnabled(true);
        this.f24892T0.setProgressBarVisibility(8);
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b
    /* renamed from: n5 */
    public void mo30366n5() {
        super.mo30366n5();
        this.f24892T0.setEnabled(true);
        this.f24892T0.setProgressBarVisibility(8);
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
            this.f24891S0.setText(str);
        }
    }

    @Override // com.aliexpress.module.suggestion.AbstractC8097b, p686vt.AbstractC22577d, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(AbstractC22580g.f67150c, (ViewGroup) null);
        this.f24889Q0 = (SgEditText) viewInflate.findViewById(AbstractC22579f.f67133f);
        this.f24890R0 = (Photo1r5p) viewInflate.findViewById(AbstractC22579f.f67136i);
        this.f24891S0 = (SgEditText) viewInflate.findViewById(AbstractC22579f.f67132e);
        this.f24892T0 = (SgProgressbarBtn) viewInflate.findViewById(AbstractC22579f.f67144q);
        return viewInflate;
    }

    /* renamed from: v5 */
    public void m30368v5(List list) {
        this.f24890R0.m30350e(list);
    }

    @Override // com.aliexpress.module.suggestion.Photo1r5p.InterfaceC8088b
    /* renamed from: w */
    public void mo30354w(List list) {
        c cVar = this.f24893U0;
        if (cVar != null) {
            cVar.mo30361w(list);
        }
    }

    /* renamed from: w5 */
    public final void m30369w5() {
        if (AbstractC8194m.m30886g(this.f24910K0)) {
            this.f24891S0.setText(this.f24910K0);
        }
    }

    /* renamed from: x5 */
    public final void m30370x5() {
        if (C7039f.f22165a.mo26839a()) {
            m30371y5();
        } else {
            AbstractC22815a.m72458d(this, new b());
        }
    }

    /* renamed from: y5 */
    public final void m30371y5() {
        String strTrim = this.f24889Q0.getText().toString().trim();
        if (AbstractC8194m.m30883d(strTrim)) {
            this.f24889Q0.requestFocus();
            m30401s5(AbstractC22581h.f67160c, ToastUtil.ToastType.INFO);
            return;
        }
        String strTrim2 = this.f24891S0.getText().toString().trim();
        if (AbstractC8194m.m30883d(strTrim2)) {
            this.f24891S0.requestFocus();
            m30401s5(AbstractC22581h.f67159b, ToastUtil.ToastType.INFO);
        } else {
            if (!AbstractC8194m.m30884e(strTrim2)) {
                this.f24891S0.requestFocus();
                m30401s5(AbstractC22581h.f67158a, ToastUtil.ToastType.INFO);
                return;
            }
            List<String> photoList = this.f24890R0.getPhotoList();
            TrafficService trafficService = (TrafficService) AbstractC20694c.getServiceInstance(TrafficService.class);
            String ua2 = trafficService != null ? trafficService.getUA(null) : "";
            this.f24892T0.setEnabled(false);
            this.f24892T0.setProgressBarVisibility(0);
            m30399p5("", strTrim, photoList, strTrim2, ua2);
        }
    }
}
