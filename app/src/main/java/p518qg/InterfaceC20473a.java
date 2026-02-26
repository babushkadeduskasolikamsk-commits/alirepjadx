package p518qg;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import com.taobao.orange.OConstant;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* renamed from: qg.a */
/* loaded from: classes.dex */
public interface InterfaceC20473a {

    /* renamed from: a */
    public static final a f60215a = a.f60216a;

    /* renamed from: qg.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f60216a = new a();

        /* renamed from: b */
        public static List f60217b = CollectionsKt.listOf((Object[]) new String[]{OConstant.HTTP, "https"});

        /* renamed from: c */
        public static List f60218c = CollectionsKt.emptyList();

        /* renamed from: a */
        public final List m65469a() {
            return f60218c;
        }

        /* renamed from: b */
        public final List m65470b() {
            return f60217b;
        }
    }

    /* renamed from: a */
    List mo17402a();

    /* renamed from: b */
    boolean mo17443b(Uri uri, Map map, InterfaceC5141d interfaceC5141d, InterfaceC5178m interfaceC5178m);
}
