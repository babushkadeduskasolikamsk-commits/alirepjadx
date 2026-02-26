package sg;

import android.net.Uri;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5178m;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: sg.e */
/* loaded from: classes4.dex */
public interface InterfaceC21538e {

    /* renamed from: a */
    public static final a f63829a = a.f63830a;

    /* renamed from: sg.e$a */
    public static final class a {

        /* renamed from: a */
        public static final /* synthetic */ a f63830a = new a();
    }

    /* renamed from: sg.e$b */
    public static final class b {
        /* renamed from: a */
        public static boolean m69137a(InterfaceC21538e interfaceC21538e, String uri, Map params, InterfaceC5178m interfaceC5178m) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(params, "params");
            return interfaceC21538e.mo69135a(Uri.parse(uri), params, interfaceC5178m);
        }

        /* renamed from: b */
        public static /* synthetic */ boolean m69138b(InterfaceC21538e interfaceC21538e, Uri uri, Map map, InterfaceC5178m interfaceC5178m, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
            }
            if ((i11 & 2) != 0) {
                map = MapsKt.emptyMap();
            }
            if ((i11 & 4) != 0) {
                interfaceC5178m = null;
            }
            return interfaceC21538e.mo69135a(uri, map, interfaceC5178m);
        }

        /* renamed from: c */
        public static /* synthetic */ boolean m69139c(InterfaceC21538e interfaceC21538e, String str, Map map, InterfaceC5178m interfaceC5178m, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: navigate");
            }
            if ((i11 & 2) != 0) {
                map = MapsKt.emptyMap();
            }
            if ((i11 & 4) != 0) {
                interfaceC5178m = null;
            }
            return interfaceC21538e.mo69136b(str, map, interfaceC5178m);
        }
    }

    /* renamed from: a */
    boolean mo69135a(Uri uri, Map map, InterfaceC5178m interfaceC5178m);

    /* renamed from: b */
    boolean mo69136b(String str, Map map, InterfaceC5178m interfaceC5178m);
}
