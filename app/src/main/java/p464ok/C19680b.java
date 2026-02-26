package p464ok;

import android.util.Log;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.aliexpress.aer.login.user.data.C7039f;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import gb.AbstractC14807a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p628tu.AbstractC21932d;
import p658uu.InterfaceC22285a;
import p658uu.InterfaceC22286b;

/* renamed from: ok.b */
/* loaded from: classes.dex */
public final class C19680b implements InterfaceC19679a {

    /* renamed from: a */
    public static final a f57667a = new a(null);

    /* renamed from: ok.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // p464ok.InterfaceC19679a
    /* renamed from: a */
    public void mo62814a() {
        LoginInfo loginInfoM26850i;
        InterfaceC22286b interfaceC22286bM70018a = AbstractC21932d.m70018a();
        if (interfaceC22286bM70018a == null) {
            return;
        }
        AbstractC21932d.m70019b(null);
        try {
            loginInfoM26850i = C7039f.f22165a.m26850i();
        } catch (IllegalStateException e11) {
            Log.e("SkyShellCallbackN", "Cannot get LoginInfo", e11);
            loginInfoM26850i = null;
        }
        if (interfaceC22286bM70018a instanceof InterfaceC22285a) {
            if (loginInfoM26850i != null) {
                ((InterfaceC22285a) interfaceC22286bM70018a).mo70027b(loginInfoM26850i, null);
            } else {
                ((InterfaceC22285a) interfaceC22286bM70018a).mo70026a(null);
            }
        }
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC14807a.f43793a, 100)));
    }

    @Override // p464ok.InterfaceC19679a
    public void cancel() {
        EventCenter.m30729a().m30733e(EventBean.build(EventType.build(AbstractC14807a.f43793a, 101)));
        InterfaceC22286b interfaceC22286bM70018a = AbstractC21932d.m70018a();
        AbstractC21932d.m70019b(null);
        if (interfaceC22286bM70018a instanceof InterfaceC22285a) {
            ((InterfaceC22285a) interfaceC22286bM70018a).mo70026a(null);
        }
    }
}
