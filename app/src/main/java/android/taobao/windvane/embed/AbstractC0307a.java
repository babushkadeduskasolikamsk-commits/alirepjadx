package android.taobao.windvane.embed;

import android.text.TextUtils;
import com.p125uc.webview.export.extension.EmbedViewConfig;
import java.util.Map;
import p235g0.AbstractC14671l;
import p315j$.util.concurrent.ConcurrentHashMap;
import p317j0.InterfaceC17370c;

/* renamed from: android.taobao.windvane.embed.a */
/* loaded from: classes.dex */
public abstract class AbstractC0307a {

    /* renamed from: a */
    public static final Map f794a = new ConcurrentHashMap();

    /* renamed from: android.taobao.windvane.embed.a$a */
    public static class a {

        /* renamed from: a */
        public String f795a;

        /* renamed from: b */
        public ClassLoader f796b;

        public a(String str, ClassLoader classLoader) {
            this.f795a = str;
            this.f796b = classLoader;
        }

        /* renamed from: a */
        public ClassLoader m998a() {
            return this.f796b;
        }

        /* renamed from: b */
        public String m999b() {
            return this.f795a;
        }
    }

    /* renamed from: a */
    public static BaseEmbedView m995a(String str, String str2, InterfaceC17370c interfaceC17370c, EmbedViewConfig embedViewConfig) {
        a aVarM996b = m996b(str2);
        if (aVarM996b == null) {
            AbstractC14671l.m51722d("WVEVManager", "no register view with type:[" + str2 + "]");
            return null;
        }
        try {
            ClassLoader classLoaderM998a = aVarM996b.m998a();
            Class<?> cls = classLoaderM998a == null ? Class.forName(aVarM996b.m999b()) : classLoaderM998a.loadClass(aVarM996b.m999b());
            if (cls == null || !BaseEmbedView.class.isAssignableFrom(cls)) {
                AbstractC14671l.m51722d("WVEVManager", "no class found");
            } else {
                BaseEmbedView baseEmbedView = (BaseEmbedView) cls.newInstance();
                if (baseEmbedView.init(str, str2, interfaceC17370c, embedViewConfig)) {
                    return baseEmbedView;
                }
                AbstractC14671l.m51722d("WVEVManager", "type check error, required type:[" + baseEmbedView.getViewType() + "], real type:[" + str2 + "]");
            }
        } catch (Exception e11) {
            AbstractC14671l.m51722d("WVEVManager", "create embed view error, type:" + str2 + " | msg:" + e11.getMessage());
        }
        return null;
    }

    /* renamed from: b */
    public static a m996b(String str) {
        return (a) f794a.get(str);
    }

    /* renamed from: c */
    public static void m997c(String str, Class cls, boolean z11) {
        if (TextUtils.isEmpty(str) || cls == null) {
            return;
        }
        a aVar = new a(cls.getName(), z11 ? cls.getClassLoader() : null);
        Map map = f794a;
        if (map.containsKey(str)) {
            AbstractC14671l.m51722d("WVEVManager", "new view:[" + cls.getSimpleName() + "] will overlap the old view [" + ((a) map.get(str)).m999b() + "]");
        }
        map.put(str, aVar);
    }
}
