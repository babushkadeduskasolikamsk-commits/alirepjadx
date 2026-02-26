package p683vq;

import android.os.Bundle;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.utils.AbstractC8190i;
import gb.AbstractC14807a;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;
import p754xq.AbstractC23029c;

/* renamed from: vq.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22570a extends AbstractC23029c implements InterfaceC8163a {

    /* renamed from: J0 */
    public String f67114J0 = "BaseAuthFragment";

    /* renamed from: K0 */
    public boolean f67115K0 = false;

    /* renamed from: vq.a$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC22570a.this.m71957e5();
        }
    }

    /* renamed from: vq.a$b */
    public class b implements InterfaceC22816b {
        public b() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            AbstractC22570a.this.m71956d5();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            AbstractC22570a.this.m71957e5();
        }
    }

    /* renamed from: vq.a$c */
    public class c implements InterfaceC22816b {
        public c() {
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            AbstractC22570a.this.m71956d5();
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            AbstractC22570a.this.m71957e5();
        }
    }

    /* renamed from: d5 */
    public final void m71956d5() {
        try {
            mo71958f5();
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.f67114J0, th2, new Object[0]);
        }
    }

    /* renamed from: e5 */
    public final void m71957e5() {
        try {
            mo71959g5();
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.f67114J0, th2, new Object[0]);
        }
    }

    /* renamed from: f5 */
    public abstract void mo71958f5();

    /* renamed from: g5 */
    public abstract void mo71959g5();

    @Override // p754xq.AbstractC23029c, androidx.fragment.app.Fragment
    /* renamed from: i3 */
    public void mo9592i3(Bundle bundle) {
        super.mo9592i3(bundle);
        try {
            if (C7039f.f22165a.mo26839a()) {
                m30722M4(new a());
            } else {
                this.f67115K0 = true;
                AbstractC22815a.m72458d(this, new b());
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30866d(this.f67114J0, th2, new Object[0]);
        }
    }

    @Override // p754xq.AbstractC23029c, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle bundle) {
        super.mo791o3(bundle);
        AbstractC8190i.m30867e(this.f67114J0, this + " onCreate", new Object[0]);
        EventCenter.m30729a().m30735g(this, EventType.build(AbstractC14807a.f43793a, 103));
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(EventBean eventBean) {
        if (eventBean != null && AbstractC14807a.f43793a.equals(eventBean.getEventName()) && eventBean.getEventId() == 103) {
            AbstractC8190i.m30867e(this.f67114J0, this + " showLoginView when token invalid", new Object[0]);
            AbstractC22815a.m72458d(this, new c());
        }
    }

    @Override // p754xq.C23032f, com.aliexpress.service.app.C8162c, com.aliexpress.service.app.C8161b, androidx.fragment.app.Fragment
    /* renamed from: t3 */
    public void mo9624t3() throws Exception {
        super.mo9624t3();
        AbstractC8190i.m30867e(this.f67114J0, this + " onDestroy", new Object[0]);
        EventCenter.m30729a().m30737i(this);
    }
}
