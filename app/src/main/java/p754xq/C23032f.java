package p754xq;

import androidx.fragment.app.FragmentActivity;
import com.aliexpress.service.app.C8162c;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import java.util.ArrayList;
import java.util.Iterator;
import p473ou.InterfaceC19972b;
import p789yp.InterfaceC23252a;
import p789yp.InterfaceC23253b;

/* renamed from: xq.f */
/* loaded from: classes4.dex */
public class C23032f extends C8162c implements InterfaceC19972b, InterfaceC23253b {

    /* renamed from: v0 */
    public ArrayList f68369v0;

    /* renamed from: xq.f$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ BusinessResult f68370a;

        public a(BusinessResult businessResult) {
            this.f68370a = businessResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C23032f.this.m72950N4()) {
                C23032f.this.mo30389O4(this.f68370a);
            }
        }
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: I3 */
    public void mo9527I3() {
        super.mo9527I3();
        ArrayList arrayList = this.f68369v0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC23252a) it.next()).onResume();
            }
        }
    }

    /* renamed from: N4 */
    public boolean m72950N4() {
        try {
            FragmentActivity fragmentActivityM9576d2 = m9576d2();
            if (fragmentActivityM9576d2 != null && !fragmentActivityM9576d2.isFinishing() && !m9580e3()) {
                if (!m9565Z2()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
            return false;
        }
    }

    /* renamed from: P4 */
    public void m72951P4() {
        ArrayList arrayList = this.f68369v0;
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((InterfaceC23252a) it.next()).onDestroy();
            }
            this.f68369v0.clear();
        }
    }

    @Override // p789yp.InterfaceC23253b
    /* renamed from: V */
    public void mo29842V(InterfaceC23252a interfaceC23252a) {
        if (this.f68369v0 == null) {
            this.f68369v0 = new ArrayList();
        }
        if (interfaceC23252a != null) {
            this.f68369v0.add(interfaceC23252a);
        }
    }

    @Override // p473ou.InterfaceC19972b
    /* renamed from: Z */
    public final void mo29843Z(BusinessResult businessResult) {
        if (businessResult != null && m72950N4()) {
            if (AbstractC8192k.m30875b()) {
                mo30389O4(businessResult);
            } else {
                m30722M4(new a(businessResult));
            }
        }
    }

    @Override // com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() throws Exception {
        super.mo9624t3();
        m72951P4();
    }

    /* renamed from: O4 */
    public void mo30389O4(BusinessResult businessResult) {
    }
}
