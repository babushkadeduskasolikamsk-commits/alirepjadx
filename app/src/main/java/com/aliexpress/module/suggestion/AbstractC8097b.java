package com.aliexpress.module.suggestion;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C2169q0;
import androidx.view.InterfaceC2143d0;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.common.api.pojo.FileServerUploadResult3;
import com.aliexpress.common.util.ToastUtil;
import com.aliexpress.module.suggestion.AbstractC8097b;
import com.aliexpress.module.suggestion.aer.C8096b;
import com.aliexpress.module.suggestion.aer.FeedbackViewModel;
import com.aliexpress.module.suggestion.aer.InterfaceC8095a;
import com.aliexpress.service.nav.Nav;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p125uc.webview.export.cyclone.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p042bq.C3443a;
import p473ou.InterfaceC19972b;
import p532qu.AbstractC20523e;
import p532qu.AbstractC20524f;
import p563rq.AbstractC20861f;
import p686vt.AbstractC22577d;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p823zp.C23434c;

/* renamed from: com.aliexpress.module.suggestion.b */
/* loaded from: classes4.dex */
public abstract class AbstractC8097b extends AbstractC22577d {

    /* renamed from: J0 */
    public c f24909J0;

    /* renamed from: K0 */
    public String f24910K0;

    /* renamed from: L0 */
    public boolean f24911L0 = false;

    /* renamed from: M0 */
    public FeedbackViewModel f24912M0;

    /* renamed from: N0 */
    public int f24913N0;

    /* renamed from: O0 */
    public List f24914O0;

    /* renamed from: P0 */
    public String f24915P0;

    /* renamed from: com.aliexpress.module.suggestion.b$a */
    public class a implements InterfaceC22816b {
        public a() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            Nav.m30740h(AbstractC8097b.this.m9613p4()).m30750D("https://m.aliexpress.com/home.htm");
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            AbstractC8097b.this.m30392g5();
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.b$b */
    public class b implements AbstractC20524f.a {

        /* renamed from: a */
        public final /* synthetic */ List f24917a;

        public b(List list) {
            this.f24917a = list;
        }

        /* renamed from: c */
        public static /* synthetic */ void m30402c(List list, AtomicInteger atomicInteger, BusinessResult businessResult) {
            if (businessResult != null && businessResult.getData() != null && (businessResult.getData() instanceof FileServerUploadResult3)) {
                list.add(((FileServerUploadResult3) businessResult.getData()).url);
            }
            atomicInteger.decrementAndGet();
        }

        @Override // p532qu.AbstractC20524f.a
        /* renamed from: a */
        public Object mo552a(AbstractC20524f.b bVar) {
            try {
                int size = this.f24917a.size();
                final ArrayList arrayList = new ArrayList();
                final AtomicInteger atomicInteger = new AtomicInteger(size);
                for (int i11 = 0; i11 < size; i11++) {
                    C3443a.m15325f().m50131d(new C23434c(ErrorCode.DECOMPRESS_UNFINISHED, AbstractC8097b.this.m9576d2()).m74174q((String) this.f24917a.get(i11)).m74171n("app_suggestion").m74172o("filebroker.aliexpress.com").m50149h(new InterfaceC19972b() { // from class: vt.c
                        @Override // p473ou.InterfaceC19972b
                        /* renamed from: Z */
                        public final void mo29843Z(BusinessResult businessResult) {
                            AbstractC8097b.b.m30402c(arrayList, atomicInteger, businessResult);
                        }
                    }, true).mo50147f());
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* renamed from: com.aliexpress.module.suggestion.b$c */
    public interface c {
        /* renamed from: z */
        void mo30362z();
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle bundle) {
        super.mo9538M3(view, bundle);
        this.f24912M0.m30383W().m10277i(m9551T2(), new InterfaceC2143d0() { // from class: vt.a
            @Override // androidx.view.InterfaceC2143d0
            /* renamed from: a */
            public final void mo3238a(Object obj) {
                this.f67122a.m30393h5((InterfaceC8095a.a) obj);
            }
        });
        this.f24912M0.m30384X().m10277i(m9551T2(), new InterfaceC2143d0() { // from class: vt.b
            @Override // androidx.view.InterfaceC2143d0
            /* renamed from: a */
            public final void mo3238a(Object obj) {
                this.f67123a.m30394i5((InterfaceC8095a.a) obj);
            }
        });
    }

    @Override // p754xq.AbstractC23029c, p754xq.C23032f
    /* renamed from: O4 */
    public void mo30389O4(BusinessResult businessResult) {
        super.mo30389O4(businessResult);
        if (businessResult.f25195id != 5001) {
            return;
        }
        m30391f5(businessResult);
    }

    /* renamed from: e5 */
    public abstract String mo30390e5();

    /* renamed from: f5 */
    public final void m30391f5(BusinessResult businessResult) {
        if (businessResult == null || businessResult.mResultCode != 0) {
            this.f24911L0 = false;
            mo30365m5();
            if (!this.f24911L0) {
                throw new RuntimeException("Super method onReportSuggestionFailed must be called");
            }
            return;
        }
        this.f24911L0 = false;
        mo30366n5();
        if (!this.f24911L0) {
            throw new RuntimeException("Super method onReportSuggestionSuccess must be called");
        }
    }

    /* renamed from: g5 */
    public final void m30392g5() {
        this.f24912M0 = (FeedbackViewModel) new C2169q0(m9613p4(), new C8096b()).m10405a(FeedbackViewModel.class);
    }

    /* renamed from: h5 */
    public final /* synthetic */ void m30393h5(InterfaceC8095a.a aVar) {
        this.f24913N0--;
        if (aVar instanceof InterfaceC8095a.a.C23678a) {
            InterfaceC8095a.a.C23678a c23678a = (InterfaceC8095a.a.C23678a) aVar;
            if (c23678a.m30385a() != null) {
                this.f24914O0.add(Integer.valueOf(c23678a.m30385a().getId()));
            }
        }
        if (this.f24913N0 == 0) {
            m30396k5(this.f24914O0);
        }
    }

    @Override // p686vt.AbstractC22577d, p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
    }

    /* renamed from: i5 */
    public final /* synthetic */ void m30394i5(InterfaceC8095a.a aVar) {
        if (aVar instanceof InterfaceC8095a.a.c) {
            mo30366n5();
        } else {
            mo30365m5();
        }
    }

    /* renamed from: j5 */
    public void m30395j5(List list) {
        if (list == null || list.isEmpty()) {
            m30396k5(null);
            return;
        }
        int size = list.size();
        this.f24913N0 = size;
        this.f24914O0 = new ArrayList();
        for (int i11 = 0; i11 < size; i11++) {
            this.f24912M0.m30381U((String) list.get(i11));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.aliexpress.service.app.C8162c, androidx.fragment.app.Fragment
    /* renamed from: k3 */
    public void mo9598k3(Activity activity) {
        super.mo9598k3(activity);
        if (activity instanceof c) {
            this.f24909J0 = (c) activity;
        }
    }

    /* renamed from: k5 */
    public final void m30396k5(List list) {
        this.f24912M0.m30382V(m9619r4(), this.f24915P0, mo30390e5(), this.f24910K0, list);
    }

    /* renamed from: l5 */
    public void m30397l5(String str, String str2, List list, String str3, String str4) {
        if (list == null || list.isEmpty()) {
            return;
        }
        AbstractC20523e.m65574b().m65568c(new b(list));
    }

    /* renamed from: m5 */
    public void mo30365m5() {
        this.f24911L0 = true;
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null) {
            ToastUtil.m29425c(fragmentActivityM9576d2, AbstractC20861f.f61764b, ToastUtil.ToastType.FATAL);
        }
    }

    /* renamed from: n5 */
    public void mo30366n5() {
        this.f24911L0 = true;
        m30398o5();
    }

    @Override // p686vt.AbstractC22577d, p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        m30392g5();
        try {
            C7039f c7039f = C7039f.f22165a;
            if (c7039f.mo26839a()) {
                this.f24910K0 = c7039f.m26850i().email;
            } else {
                AbstractC22815a.m72458d(this, new a());
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("BaseSgFeedbackFragment", e11, new Object[0]);
        }
    }

    /* renamed from: o5 */
    public void m30398o5() {
        c cVar = this.f24909J0;
        if (cVar != null) {
            cVar.mo30362z();
        }
    }

    /* renamed from: p5 */
    public void m30399p5(String str, String str2, List list, String str3, String str4) {
        this.f24915P0 = str2;
        m30400q5(str3);
        if (C5291c.m21527j().m21498c()) {
            m30395j5(list);
        } else {
            m30397l5(str, str2, list, str3, str4);
        }
    }

    /* renamed from: q5 */
    public void m30400q5(String str) {
        this.f24910K0 = str;
        mo30367r5(str);
    }

    /* renamed from: r5 */
    public abstract void mo30367r5(String str);

    @Override // p686vt.AbstractC22577d, androidx.fragment.app.Fragment
    /* renamed from: s3 */
    public View mo9621s3(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return super.mo9621s3(layoutInflater, viewGroup, bundle);
    }

    /* renamed from: s5 */
    public void m30401s5(int i11, ToastUtil.ToastType toastType) {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        if (fragmentActivityM9576d2 != null) {
            ToastUtil.m29426d(fragmentActivityM9576d2, i11, toastType);
        }
    }
}
