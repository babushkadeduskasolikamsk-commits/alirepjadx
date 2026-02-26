package androidx.navigation;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p483p3.AbstractC20042a;

/* renamed from: androidx.navigation.g */
/* loaded from: classes3.dex */
public final class C2252g extends AbstractC2165o0 implements InterfaceC2263r {

    /* renamed from: e */
    public static final b f8195e = new b(null);

    /* renamed from: f */
    public static final C2169q0.b f8196f = new a();

    /* renamed from: d */
    public final Map f8197d = new LinkedHashMap();

    /* renamed from: androidx.navigation.g$a */
    public static final class a implements C2169q0.b {
        @Override // androidx.view.C2169q0.b
        public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
            return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
        }

        @Override // androidx.view.C2169q0.b
        public AbstractC2165o0 create(Class modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C2252g();
        }
    }

    /* renamed from: androidx.navigation.g$b */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C2252g m10796a(C2177u0 viewModelStore) {
            Intrinsics.checkNotNullParameter(viewModelStore, "viewModelStore");
            return (C2252g) new C2169q0(viewModelStore, C2252g.f8196f, null, 4, null).m10405a(C2252g.class);
        }

        public b() {
        }
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        Iterator it = this.f8197d.values().iterator();
        while (it.hasNext()) {
            ((C2177u0) it.next()).m10421a();
        }
        this.f8197d.clear();
    }

    /* renamed from: S */
    public final void m10794S(String backStackEntryId) {
        Intrinsics.checkNotNullParameter(backStackEntryId, "backStackEntryId");
        C2177u0 c2177u0 = (C2177u0) this.f8197d.remove(backStackEntryId);
        if (c2177u0 != null) {
            c2177u0.m10421a();
        }
    }

    @Override // androidx.navigation.InterfaceC2263r
    /* renamed from: d */
    public C2177u0 mo10795d(String backStackEntryId) {
        Intrinsics.checkNotNullParameter(backStackEntryId, "backStackEntryId");
        C2177u0 c2177u0 = (C2177u0) this.f8197d.get(backStackEntryId);
        if (c2177u0 != null) {
            return c2177u0;
        }
        C2177u0 c2177u02 = new C2177u0();
        this.f8197d.put(backStackEntryId, c2177u02);
        return c2177u02;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NavControllerViewModel{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("} ViewModelStores (");
        Iterator it = this.f8197d.keySet().iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            if (it.hasNext()) {
                sb2.append(AVFSCacheConstants.COMMA_SEP);
            }
        }
        sb2.append(')');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }
}
