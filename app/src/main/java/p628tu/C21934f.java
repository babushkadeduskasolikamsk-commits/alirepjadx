package p628tu;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.alibaba.sky.auth.user.pojo.LoginInfo;
import com.alibaba.sky.exception.SkyNeedLoginException;
import com.aliexpress.sky.user.exception.SkyUserInitializedError;
import com.aliexpress.sky.user.util.Command;
import java.util.HashMap;
import java.util.Map;
import lb.InterfaceC18907b;
import p015ab.C0170f;
import p015ab.C0171g;
import p015ab.InterfaceC0165a;
import p546r7.AbstractC20679a;
import p658uu.InterfaceC22285a;
import p721wu.InterfaceC22834d;
import p721wu.InterfaceC22835e;
import vu.C22588a;
import vu.C22589b;
import za.AbstractC23377a;

/* renamed from: tu.f */
/* loaded from: classes.dex */
public class C21934f {

    /* renamed from: a */
    public static C21934f f65292a;

    /* renamed from: b */
    public static Context f65293b;

    /* renamed from: c */
    public static InterfaceC21929a f65294c;

    /* renamed from: d */
    public static boolean f65295d;

    /* renamed from: e */
    public static final Object f65296e = new Object();

    /* renamed from: f */
    public static final Handler f65297f = new Handler(Looper.getMainLooper());

    /* renamed from: tu.f$a */
    public class a implements InterfaceC22834d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22835e f65298a;

        public a(InterfaceC22835e interfaceC22835e) {
            this.f65298a = interfaceC22835e;
        }

        @Override // p721wu.InterfaceC22834d
        /* renamed from: a */
        public void mo29189a(String str, Map map) {
            if (this.f65298a != null) {
                if (map == null) {
                    map = new HashMap();
                }
                map.put("utdid", AbstractC20679a.m66169c(C21934f.f65293b));
                this.f65298a.mo29189a(str, map);
            }
        }
    }

    /* renamed from: tu.f$b */
    public class b implements InterfaceC18907b {
        @Override // lb.InterfaceC18907b
        /* renamed from: a */
        public void mo60778a(String str, Map map) {
            InterfaceC22834d interfaceC22834dM71983a = C22589b.m71982b().m71983a();
            if (interfaceC22834dM71983a != null) {
                interfaceC22834dM71983a.mo29189a(str, map);
            }
        }
    }

    /* renamed from: tu.f$c */
    /* loaded from: classes4.dex */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22285a f65299a;

        /* renamed from: b */
        public final /* synthetic */ LoginInfo f65300b;

        /* renamed from: c */
        public final /* synthetic */ Object f65301c;

        public c(InterfaceC22285a interfaceC22285a, LoginInfo loginInfo, Object obj) {
            this.f65299a = interfaceC22285a;
            this.f65300b = loginInfo;
            this.f65301c = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC22285a interfaceC22285a = this.f65299a;
            if (interfaceC22285a != null) {
                interfaceC22285a.mo70027b(this.f65300b, this.f65301c);
            }
        }
    }

    /* renamed from: tu.f$d */
    /* loaded from: classes4.dex */
    public class d implements InterfaceC22285a {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22285a f65303a;

        /* renamed from: b */
        public final /* synthetic */ Object f65304b;

        public d(InterfaceC22285a interfaceC22285a, Object obj) {
            this.f65303a = interfaceC22285a;
            this.f65304b = obj;
        }

        @Override // p658uu.InterfaceC22285a
        /* renamed from: a */
        public void mo70026a(Object obj) {
            InterfaceC22285a interfaceC22285a = this.f65303a;
            if (interfaceC22285a != null) {
                interfaceC22285a.mo70026a(this.f65304b);
            }
        }

        @Override // p658uu.InterfaceC22285a
        /* renamed from: b */
        public void mo70027b(LoginInfo loginInfo, Object obj) {
            InterfaceC22285a interfaceC22285a = this.f65303a;
            if (interfaceC22285a != null) {
                interfaceC22285a.mo70027b(loginInfo, this.f65304b);
            }
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m70020a(InterfaceC22285a interfaceC22285a, Object obj) {
        if (interfaceC22285a != null) {
            interfaceC22285a.mo70026a(obj);
        }
    }

    /* renamed from: c */
    public static void m70022c() {
        if (!f65295d) {
            throw new SkyUserInitializedError("You must invoke initialize() first");
        }
    }

    /* renamed from: d */
    public static C21934f m70023d() {
        m70022c();
        if (f65292a == null) {
            synchronized (C21934f.class) {
                try {
                    if (f65292a == null) {
                        f65292a = new C21934f();
                    }
                } finally {
                }
            }
        }
        return f65292a;
    }

    /* renamed from: e */
    public static void m70024e(Context context, InterfaceC22835e interfaceC22835e, InterfaceC21929a interfaceC21929a, InterfaceC0165a interfaceC0165a) {
        if (f65295d) {
            return;
        }
        synchronized (f65296e) {
            try {
                if (!f65295d) {
                    f65293b = context;
                    f65294c = interfaceC21929a;
                    C22589b.m71982b().m71986e(interfaceC22835e);
                    C22589b.m71982b().m71985d(interfaceC22835e);
                    C22589b.m71982b().m71989h(interfaceC22835e);
                    C22589b.m71982b().m71987f(new a(interfaceC22835e));
                    AbstractC23377a.m73998a(context, new b(), interfaceC0165a);
                    C0171g.m589c().m593e(C22588a.m71981a());
                    f65295d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public void m70025f(Context context, HashMap map, final Object obj, final InterfaceC22285a interfaceC22285a) {
        LoginInfo loginInfoM567h;
        boolean zM570l = C0170f.m557g().m570l();
        try {
            loginInfoM567h = C0170f.m557g().m567h();
        } catch (SkyNeedLoginException unused) {
            loginInfoM567h = null;
        }
        if (zM570l && loginInfoM567h != null) {
            f65297f.post(new c(interfaceC22285a, loginInfoM567h, obj));
            return;
        }
        if (context == null) {
            f65297f.post(new Runnable() { // from class: tu.e
                @Override // java.lang.Runnable
                public final void run() {
                    C21934f.m70020a(interfaceC22285a, obj);
                }
            });
            return;
        }
        Intent intentMo29147a = f65294c.mo29147a(context);
        intentMo29147a.addFlags(67108864);
        AbstractC21932d.m70019b(new d(interfaceC22285a, obj));
        intentMo29147a.putExtra("Command", Command.LOGIN.toString());
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry != null) {
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str)) {
                        if (str2 == null) {
                            str2 = "";
                        }
                        intentMo29147a.putExtra(str, str2);
                    }
                }
            }
        }
        if (context instanceof Application) {
            intentMo29147a.addFlags(268435456);
        }
        context.startActivity(intentMo29147a);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(AbstractC21930b.f65287b, AbstractC21930b.f65286a);
        }
    }
}
