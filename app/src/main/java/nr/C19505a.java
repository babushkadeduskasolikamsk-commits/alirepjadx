package nr;

import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.Map;

/* renamed from: nr.a */
/* loaded from: classes.dex */
public class C19505a {

    /* renamed from: a */
    public static C19505a f57332a = new C19505a();

    /* renamed from: nr.a$a */
    public class a implements OConfigListener {

        /* renamed from: a */
        public final /* synthetic */ String f57333a;

        /* renamed from: b */
        public final /* synthetic */ String f57334b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC19507c f57335c;

        public a(String str, String str2, InterfaceC19507c interfaceC19507c) {
            this.f57333a = str;
            this.f57334b = str2;
            this.f57335c = interfaceC19507c;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map map) {
            if (AbstractC8194m.m30880a(this.f57333a, str)) {
                this.f57335c.onConfigUpdate(OrangeConfig.getInstance().getConfigs(this.f57333a).get(this.f57334b));
            }
        }
    }

    /* renamed from: nr.a$b */
    public class b implements OConfigListener {

        /* renamed from: a */
        public final /* synthetic */ String f57336a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19506b f57337b;

        public b(String str, InterfaceC19506b interfaceC19506b) {
            this.f57336a = str;
            this.f57337b = interfaceC19506b;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map map) {
            AbstractC8190i.m30867e("Config.ConfigManagerHelper", "onConfigUpdate " + str + " args " + map, new Object[0]);
            if (AbstractC8194m.m30880a(this.f57336a, str)) {
                this.f57337b.onConfigUpdate(str, OrangeConfig.getInstance().getConfigs(this.f57336a));
            }
        }
    }

    /* renamed from: nr.a$c */
    public class c implements OConfigListener {

        /* renamed from: a */
        public final /* synthetic */ String f57338a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19507c f57339b;

        public c(String str, InterfaceC19507c interfaceC19507c) {
            this.f57338a = str;
            this.f57339b = interfaceC19507c;
        }

        @Override // com.taobao.orange.OConfigListener
        public void onConfigUpdate(String str, Map map) {
            AbstractC8190i.m30867e("Config.ConfigManagerHelper", "onConfigUpdate " + str + " args " + map, new Object[0]);
            if (AbstractC8194m.m30880a(this.f57338a, str)) {
                this.f57339b.onConfigUpdate(OrangeConfig.getInstance().getCustomConfig(this.f57338a, null));
            }
        }
    }

    /* renamed from: a */
    public static String m62523a(String str, String str2, InterfaceC19507c interfaceC19507c) {
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        OrangeConfig.getInstance().registerListener(new String[]{str}, new a(str, str2, interfaceC19507c), false);
        if (configs != null) {
            return configs.get(str2);
        }
        return null;
    }

    /* renamed from: b */
    public static Map m62524b(String str, InterfaceC19506b interfaceC19506b) {
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs(str);
        b bVar = new b(str, interfaceC19506b);
        AbstractC8190i.m30867e("Config.ConfigManagerHelper", "getConfigValue " + str + " args " + configs, new Object[0]);
        OrangeConfig.getInstance().registerListener(new String[]{str}, bVar, false);
        return configs;
    }

    /* renamed from: c */
    public static String m62525c(String str, InterfaceC19507c interfaceC19507c) {
        String customConfig = OrangeConfig.getInstance().getCustomConfig(str, null);
        c cVar = new c(str, interfaceC19507c);
        AbstractC8190i.m30867e("Config.ConfigManagerHelper", "getConfigValue " + str + " args " + customConfig, new Object[0]);
        OrangeConfig.getInstance().registerListener(new String[]{str}, cVar, false);
        return customConfig;
    }

    /* renamed from: d */
    public static C19505a m62526d() {
        return f57332a;
    }

    /* renamed from: e */
    public void m62527e(String[] strArr) {
        OrangeConfig.getInstance().unregisterListener(strArr);
        AbstractC19508d.f57341b = false;
    }
}
