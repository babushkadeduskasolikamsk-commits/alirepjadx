package p754xq;

import android.os.Handler;
import android.os.Looper;
import com.aliexpress.service.task.task.BusinessResult;
import com.aliexpress.service.utils.AbstractC8192k;
import p042bq.C3443a;
import p473ou.InterfaceC19972b;
import p498pu.C20288a;
import p498pu.InterfaceC20289b;
import p562rp.AbstractC20854a;
import p789yp.InterfaceC23252a;
import p789yp.InterfaceC23253b;

/* renamed from: xq.g */
/* loaded from: classes4.dex */
public abstract class AbstractC23033g implements InterfaceC19972b, InterfaceC23252a, InterfaceC20289b {

    /* renamed from: a */
    public C20288a f68372a = new C20288a();

    /* renamed from: b */
    public Handler f68373b = new Handler(Looper.getMainLooper());

    /* renamed from: c */
    public boolean f68374c = false;

    /* renamed from: xq.g$a */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ BusinessResult f68375a;

        public a(BusinessResult businessResult) {
            this.f68375a = businessResult;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC23033g.this.f68374c) {
                return;
            }
            AbstractC23033g.this.mo57296d(this.f68375a);
        }
    }

    public AbstractC23033g(InterfaceC23253b interfaceC23253b) {
        if (interfaceC23253b != null) {
            interfaceC23253b.mo29842V(this);
        }
    }

    @Override // p473ou.InterfaceC19972b
    /* renamed from: Z */
    public final void mo29843Z(BusinessResult businessResult) {
        if (AbstractC8192k.m30875b() && !this.f68374c) {
            mo57296d(businessResult);
        } else {
            this.f68373b.post(new a(m72955e(businessResult)));
        }
    }

    /* renamed from: b */
    public void m72953b(int i11, AbstractC20854a abstractC20854a) {
        m72954c(i11, abstractC20854a, true);
    }

    /* renamed from: c */
    public void m72954c(int i11, AbstractC20854a abstractC20854a, boolean z11) {
        C3443a.m15325f().m50130c(i11, this.f68372a, abstractC20854a, this, z11);
    }

    /* renamed from: d */
    public abstract void mo57296d(BusinessResult businessResult);

    @Override // p498pu.InterfaceC20289b
    /* renamed from: j1 */
    public C20288a mo29831j1() {
        return this.f68372a;
    }

    @Override // p789yp.InterfaceC23252a
    public void onDestroy() {
        this.f68372a.m64948b();
        this.f68374c = true;
    }

    @Override // p789yp.InterfaceC23252a
    public void onResume() {
        this.f68374c = false;
    }

    /* renamed from: e */
    public BusinessResult m72955e(BusinessResult businessResult) {
        return businessResult;
    }
}
