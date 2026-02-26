package p754xq;

import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import androidx.fragment.app.FragmentActivity;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8192k;
import java.util.ArrayList;
import java.util.Iterator;
import p473ou.InterfaceC19972b;
import p789yp.InterfaceC23252a;
import p789yp.InterfaceC23253b;

/* renamed from: xq.e */
/* loaded from: classes4.dex */
public class C23031e extends DialogInterfaceOnCancelListenerC2066k implements InterfaceC19972b, InterfaceC23253b {

    /* renamed from: J0 */
    public Handler f68365J0 = new Handler(Looper.getMainLooper());

    /* renamed from: K0 */
    public ArrayList f68366K0;

    /* renamed from: xq.e$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ BusinessResult f68367a;

        public a(BusinessResult businessResult) {
            this.f68367a = businessResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23031e.this.m72946e5()) {
                C23031e.this.m72947f5(this.f68367a);
            }
        }
    }

    @Override // p789yp.InterfaceC23253b
    /* renamed from: V */
    public void mo29842V(InterfaceC23252a interfaceC23252a) {
        if (this.f68366K0 == null) {
            this.f68366K0 = new ArrayList();
        }
        if (interfaceC23252a != null) {
            this.f68366K0.add(interfaceC23252a);
        }
    }

    @Override // p473ou.InterfaceC19972b
    /* renamed from: Z */
    public final void mo29843Z(BusinessResult businessResult) {
        if (businessResult != null && m72946e5()) {
            if (AbstractC8192k.m30875b()) {
                m72947f5(businessResult);
            } else {
                m72948g5(new a(businessResult));
            }
        }
    }

    /* renamed from: e5 */
    public boolean m72946e5() {
        FragmentActivity fragmentActivityM9576d2 = m9576d2();
        return (fragmentActivityM9576d2 == null || fragmentActivityM9576d2.isFinishing() || m9580e3() || m9565Z2()) ? false : true;
    }

    /* renamed from: g5 */
    public final void m72948g5(Runnable runnable) {
        this.f68365J0.post(runnable);
    }

    /* renamed from: h5 */
    public final void m72949h5() {
        ArrayList arrayList = this.f68366K0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC23252a) it.next()).onDestroy();
            }
            this.f68366K0.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() {
        super.mo9624t3();
        m72949h5();
    }

    /* renamed from: f5 */
    public void m72947f5(BusinessResult businessResult) {
    }
}
