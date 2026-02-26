package p268hf;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.fusion.engine.FusionView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p268hf.InterfaceC15115c;
import p331jf.AbstractC17497a;
import py.C20302a;

/* renamed from: hf.a */
/* loaded from: classes.dex */
public final class C15113a {

    /* renamed from: b */
    public static Context f44732b;

    /* renamed from: a */
    public static final C15113a f44731a = new C15113a();

    /* renamed from: c */
    public static final Map f44733c = new LinkedHashMap();

    /* renamed from: d */
    public static final List f44734d = new ArrayList();

    /* renamed from: b */
    public static final void m52822b(Activity activity, InterfaceC15115c screenStatus) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(screenStatus, "screenStatus");
        C15113a c15113a = f44731a;
        if (c15113a.m52833k()) {
            String simpleName = activity.getClass().getSimpleName();
            Intrinsics.checkNotNull(simpleName);
            C15114b c15114bM52828a = c15113a.m52828a(simpleName, screenStatus);
            if (c15114bM52828a != null) {
                c15113a.m52835n(c15114bM52828a, simpleName);
            }
            if (Intrinsics.areEqual(screenStatus, InterfaceC15115c.e.f44748a)) {
                c15113a.m52834m(simpleName);
            }
        }
    }

    /* renamed from: c */
    public static final void m52823c(Fragment fragment, String screenId, InterfaceC15115c screenStatus) {
        Intrinsics.checkNotNullParameter(fragment, "<this>");
        Intrinsics.checkNotNullParameter(screenId, "screenId");
        Intrinsics.checkNotNullParameter(screenStatus, "screenStatus");
        C15113a c15113a = f44731a;
        if (c15113a.m52833k()) {
            String strM52831i = c15113a.m52831i(fragment, screenId);
            C15114b c15114bM52828a = c15113a.m52828a(strM52831i, screenStatus);
            if (c15114bM52828a != null) {
                c15113a.m52835n(c15114bM52828a, screenId);
            }
            if (Intrinsics.areEqual(screenStatus, InterfaceC15115c.g.f44752a)) {
                c15113a.m52834m(strM52831i);
            }
        }
    }

    /* renamed from: d */
    public static final void m52824d(FusionView fusionView, String tag, InterfaceC15115c status) {
        Intrinsics.checkNotNullParameter(fusionView, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(status, "status");
        C15113a c15113a = f44731a;
        if (c15113a.m52833k()) {
            c15113a.m52828a(tag + "|" + fusionView.getMoleculeName(), status);
        }
    }

    /* renamed from: f */
    public static final void m52825f(C20302a c20302a, String tag, InterfaceC15115c status) {
        Intrinsics.checkNotNullParameter(c20302a, "<this>");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(status, "status");
        C15113a c15113a = f44731a;
        if (c15113a.m52833k()) {
            c15113a.m52828a(tag + "|" + c20302a, status);
        }
    }

    /* renamed from: g */
    public static /* synthetic */ void m52826g(C15113a c15113a, String str, InterfaceC15115c interfaceC15115c, boolean z11, boolean z12, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        if ((i11 & 8) != 0) {
            z12 = false;
        }
        c15113a.m52829e(str, interfaceC15115c, z11, z12);
    }

    /* renamed from: l */
    public static final boolean m52827l() {
        return f44731a.m52833k();
    }

    /* renamed from: a */
    public final C15114b m52828a(String str, InterfaceC15115c interfaceC15115c) {
        Context context = f44732b;
        if (context == null) {
            return null;
        }
        C15114b c15114bM52830h = m52830h(context, str, interfaceC15115c);
        c15114bM52830h.toString();
        return c15114bM52830h;
    }

    /* renamed from: e */
    public final void m52829e(String id2, InterfaceC15115c status, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(status, "status");
        if (m52833k()) {
            C15114b c15114bM52828a = m52828a(id2, status);
            if (z11 && c15114bM52828a != null) {
                m52835n(c15114bM52828a, id2);
            }
            if (z12) {
                m52834m(id2);
            }
        }
    }

    /* renamed from: h */
    public final C15114b m52830h(Context context, String str, InterfaceC15115c interfaceC15115c) {
        float fM57200e = AbstractC17497a.m57200e(context);
        float fM57199d = AbstractC17497a.m57199d(context);
        float f11 = fM57200e - fM57199d;
        return new C15114b(str, interfaceC15115c, fM57200e, fM57199d, f11, (int) ((100 * f11) / fM57200e));
    }

    /* renamed from: i */
    public final String m52831i(Object obj, String str) {
        return obj.getClass().getSimpleName() + "|" + str;
    }

    /* renamed from: j */
    public final String m52832j(String str) {
        List list = (List) f44733c.get(str);
        C15114b c15114b = list != null ? (C15114b) CollectionsKt.maxOrThrow((Iterable<Double>) list) : null;
        C15114b c15114b2 = list != null ? (C15114b) CollectionsKt.minOrThrow((Iterable<Double>) list) : null;
        if (c15114b == null || c15114b2 == null) {
            return null;
        }
        return c15114b.m52837b(c15114b2);
    }

    /* renamed from: k */
    public final boolean m52833k() {
        return false;
    }

    /* renamed from: m */
    public final void m52834m(String str) {
        String strM52832j = m52832j(str);
        if (strM52832j != null) {
            f44734d.add(strM52832j);
        }
        f44733c.remove(str);
    }

    /* renamed from: n */
    public final void m52835n(C15114b c15114b, String str) {
        Map map = f44733c;
        List listEmptyList = (List) map.get(str);
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        List mutableList = CollectionsKt.toMutableList((Collection) listEmptyList);
        mutableList.add(c15114b);
        map.put(str, mutableList);
    }
}
