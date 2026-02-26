package p718wq;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import java.util.HashMap;
import p628tu.C21934f;
import p658uu.InterfaceC22285a;

/* renamed from: wq.a */
/* loaded from: classes4.dex */
public abstract class AbstractC22815a {

    /* renamed from: wq.a$a */
    public class a implements InterfaceC22285a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22816b f67718a;

        public a(InterfaceC22816b interfaceC22816b) {
            this.f67718a = interfaceC22816b;
        }

        @Override // p658uu.InterfaceC22285a
        /* renamed from: a */
        public void mo70026a(Object obj) {
            InterfaceC22816b interfaceC22816b = this.f67718a;
            if (interfaceC22816b != null) {
                interfaceC22816b.onLoginCancel();
            }
        }

        @Override // p658uu.InterfaceC22285a
        /* renamed from: b */
        public void mo70027b(LoginInfo loginInfo, Object obj) {
            InterfaceC22816b interfaceC22816b = this.f67718a;
            if (interfaceC22816b != null) {
                interfaceC22816b.onLoginSuccess();
            }
        }
    }

    /* renamed from: a */
    public static void m72455a(Context context, HashMap map, InterfaceC22816b interfaceC22816b) {
        C21934f.m70023d().m70025f(context, map, null, new a(interfaceC22816b));
    }

    /* renamed from: b */
    public static void m72456b(Context context, InterfaceC22816b interfaceC22816b) {
        m72455a(context, null, interfaceC22816b);
    }

    /* renamed from: c */
    public static void m72457c(Fragment fragment, HashMap map, InterfaceC22816b interfaceC22816b) {
        if (fragment == null || !fragment.m9562Y2()) {
            if (interfaceC22816b != null) {
                interfaceC22816b.onLoginCancel();
                return;
            }
            return;
        }
        FragmentActivity fragmentActivityM9576d2 = fragment.m9576d2();
        if (fragmentActivityM9576d2 != null) {
            m72455a(fragmentActivityM9576d2, map, interfaceC22816b);
        } else if (interfaceC22816b != null) {
            interfaceC22816b.onLoginCancel();
        }
    }

    /* renamed from: d */
    public static void m72458d(Fragment fragment, InterfaceC22816b interfaceC22816b) {
        m72457c(fragment, null, interfaceC22816b);
    }
}
