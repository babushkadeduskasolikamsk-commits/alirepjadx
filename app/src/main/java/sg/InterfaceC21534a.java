package sg;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.taobao.orange.OConstant;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import sg.InterfaceC21536c;

/* renamed from: sg.a */
/* loaded from: classes.dex */
public interface InterfaceC21534a {

    /* renamed from: b */
    public static final a f63825b = a.f63826a;

    /* renamed from: sg.a$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f63826a = new a();

        /* renamed from: b */
        public static List f63827b = CollectionsKt.listOf((Object[]) new String[]{OConstant.HTTP, "https"});

        /* renamed from: a */
        public final List m69126a() {
            return f63827b;
        }
    }

    /* renamed from: a */
    List mo16851a();

    /* renamed from: b */
    boolean mo16852b(InterfaceC21536c interfaceC21536c, Uri uri, Map map, InterfaceC5141d interfaceC5141d, InterfaceC21536c.a aVar);
}
