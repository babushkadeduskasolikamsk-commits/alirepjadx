package com.aliexpress.aer.core.navigation.tracer;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.Nullable;
import p364kf.C17759a;
import pd0.InterfaceC20157f;
import pd0.InterfaceC20163l;

/* loaded from: classes.dex */
public final class NavigationTracer {

    /* renamed from: a */
    public static final NavigationTracer f17993a = new NavigationTracer();

    /* renamed from: b */
    public static final Map f17994b = new LinkedHashMap();

    /* renamed from: c */
    public static final Set f17995c = new LinkedHashSet();

    /* renamed from: d */
    public static final Set f17996d = new LinkedHashSet();

    /* renamed from: e */
    public static final Map f17997e = new LinkedHashMap();

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/tracer/NavigationTracer$NavigationTraceException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class NavigationTraceException extends Exception {
        public NavigationTraceException(@Nullable String str) {
            super(str);
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.tracer.NavigationTracer$a */
    public interface InterfaceC5179a {
        /* renamed from: a */
        void mo21129a();

        /* renamed from: b */
        void mo21130b(Intent intent);
    }

    /* renamed from: com.aliexpress.aer.core.navigation.tracer.NavigationTracer$b */
    public static final class C5180b implements InterfaceC20163l {
        @Override // pd0.InterfaceC20163l
        /* renamed from: a */
        public void mo21091a(Intent intent) {
            InterfaceC20163l.a.m64615a(this, intent);
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: b */
        public void mo21092b(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            NavigationTracer.m21121w(intent, NavigationTracer.f17993a.m21122g(intent), false, 4, null);
        }
    }

    /* renamed from: d */
    public static final void m21109d(InterfaceC5179a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (C17759a.m57854m0()) {
            f17996d.add(listener);
        }
    }

    /* renamed from: e */
    public static final void m21110e(Activity sourceActivity, Intent targetIntent) {
        Intrinsics.checkNotNullParameter(sourceActivity, "sourceActivity");
        Intrinsics.checkNotNullParameter(targetIntent, "targetIntent");
        if (C17759a.m57854m0()) {
            Intent intent = sourceActivity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            m21111f(intent, targetIntent);
        }
    }

    /* renamed from: f */
    public static final void m21111f(Intent sourceIntent, Intent targetIntent) {
        NavigationTracer navigationTracer;
        String strM21124i;
        Intrinsics.checkNotNullParameter(sourceIntent, "sourceIntent");
        Intrinsics.checkNotNullParameter(targetIntent, "targetIntent");
        if (C17759a.m57854m0() && (strM21124i = (navigationTracer = f17993a).m21124i(sourceIntent)) != null && navigationTracer.m21124i(targetIntent) == null) {
            navigationTracer.m21127q(targetIntent, strM21124i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final void m21112j(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (C17759a.m57854m0()) {
            InterfaceC20157f interfaceC20157f = application instanceof InterfaceC20157f ? (InterfaceC20157f) application : null;
            if (interfaceC20157f != null) {
                interfaceC20157f.mo29106S(new C5180b());
            }
            application.registerActivityLifecycleCallbacks(new NavigationTracer$install$2());
        }
    }

    /* renamed from: k */
    public static final void m21113k(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C17759a.m57854m0()) {
            f17995c.add(activity);
        }
    }

    /* renamed from: l */
    public static final void m21114l(InterfaceC5179a listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        f17996d.remove(listener);
    }

    /* renamed from: m */
    public static final void m21115m(Activity finalActivity) {
        Intrinsics.checkNotNullParameter(finalActivity, "finalActivity");
        if (C17759a.m57854m0()) {
            String localClassName = finalActivity.getLocalClassName();
            Intrinsics.checkNotNullExpressionValue(localClassName, "getLocalClassName(...)");
            m21120v(finalActivity, StringsKt.substringAfterLast$default(localClassName, '.', (String) null, 2, (Object) null), false, 4, null);
            m21116n(finalActivity.getIntent());
        }
    }

    /* renamed from: n */
    public static final void m21116n(Intent intent) {
        if (C17759a.m57854m0()) {
            f17993a.m21125o(intent != null ? f17993a.m21124i(intent) : null);
        }
    }

    /* renamed from: r */
    public static final void m21117r(Activity sourceActivity, String str, boolean z11) {
        Intrinsics.checkNotNullParameter(sourceActivity, "sourceActivity");
        if (C17759a.m57854m0()) {
            Intent intent = sourceActivity.getIntent();
            Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
            m21119u(intent, str, z11);
        }
    }

    /* renamed from: t */
    public static final void m21118t(Intent sourceIntent, String str) {
        Intrinsics.checkNotNullParameter(sourceIntent, "sourceIntent");
        m21121w(sourceIntent, str, false, 4, null);
    }

    /* renamed from: u */
    public static final void m21119u(Intent sourceIntent, String str, boolean z11) {
        Intrinsics.checkNotNullParameter(sourceIntent, "sourceIntent");
        if (C17759a.m57854m0()) {
            if (z11) {
                Iterator it = f17996d.iterator();
                while (it.hasNext()) {
                    ((InterfaceC5179a) it.next()).mo21129a();
                }
            }
            Iterator it2 = f17996d.iterator();
            while (it2.hasNext()) {
                ((InterfaceC5179a) it2.next()).mo21130b(sourceIntent);
            }
            String strM21123h = f17993a.m21123h(sourceIntent);
            Map map = f17994b;
            List listEmptyList = (List) map.get(strM21123h);
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            if (listEmptyList.isEmpty()) {
                Iterator it3 = CollectionsKt.toSet(map.keySet()).iterator();
                while (it3.hasNext()) {
                    f17993a.m21125o((String) it3.next());
                }
            }
            Map map2 = f17994b;
            Object arrayList = map2.get(strM21123h);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map2.put(strM21123h, arrayList);
            }
            List list = (List) arrayList;
            if (Intrinsics.areEqual(CollectionsKt.lastOrNull(list), str)) {
                return;
            }
            list.add(str);
        }
    }

    /* renamed from: v */
    public static /* synthetic */ void m21120v(Activity activity, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        m21117r(activity, str, z11);
    }

    /* renamed from: w */
    public static /* synthetic */ void m21121w(Intent intent, String str, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = true;
        }
        m21119u(intent, str, z11);
    }

    /* renamed from: g */
    public final String m21122g(Intent intent) {
        String className;
        String dataString = intent.getDataString();
        if (dataString == null) {
            ComponentName component = intent.getComponent();
            dataString = null;
            if (component != null && (className = component.getClassName()) != null) {
                return StringsKt.substringAfterLast$default(className, '.', (String) null, 2, (Object) null);
            }
        }
        return dataString;
    }

    /* renamed from: h */
    public final String m21123h(Intent intent) {
        String strM21124i = m21124i(intent);
        if (strM21124i != null) {
            f17993a.m21126p(intent);
            return strM21124i;
        }
        String string = UUID.randomUUID().toString();
        f17993a.m21127q(intent, string);
        Intrinsics.checkNotNullExpressionValue(string, "also(...)");
        return string;
    }

    /* renamed from: i */
    public final String m21124i(Intent intent) {
        return intent.getStringExtra("navigationTraceId");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m21125o(java.lang.String r13) {
        /*
            r12 = this;
            boolean r0 = p364kf.C17759a.m57854m0()
            if (r0 != 0) goto L7
            return
        L7:
            java.util.Map r0 = com.aliexpress.aer.core.navigation.tracer.NavigationTracer.f17997e
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            java.lang.Object r0 = r0.remove(r13)
            java.util.Set r0 = (java.util.Set) r0
            if (r0 == 0) goto L2b
            java.util.Iterator r0 = r0.iterator()
        L19:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L2b
            java.lang.Object r1 = r0.next()
            android.content.Intent r1 = (android.content.Intent) r1
            java.lang.String r2 = "navigationTraceId"
            r1.removeExtra(r2)
            goto L19
        L2b:
            java.util.Map r0 = com.aliexpress.aer.core.navigation.tracer.NavigationTracer.f17994b
            java.util.Map r0 = kotlin.jvm.internal.TypeIntrinsics.asMutableMap(r0)
            java.lang.Object r0 = r0.remove(r13)
            java.util.List r0 = (java.util.List) r0
            r1 = 0
            if (r0 == 0) goto L46
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L43
            r0 = r1
        L43:
            java.util.List r0 = (java.util.List) r0
            goto L47
        L46:
            r0 = r1
        L47:
            if (r0 == 0) goto L6d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r13)
            java.lang.String r13 = ": "
            r2.append(r13)
            java.lang.String r5 = r2.toString()
            r3 = r0
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            r10 = 60
            r11 = 0
            java.lang.String r4 = " -> "
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            java.lang.String r13 = kotlin.collections.CollectionsKt.joinToString$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L6d
            goto L6f
        L6d:
            java.lang.String r13 = "No trace"
        L6f:
            com.aliexpress.aer.core.navigation.tracer.NavigationTracer$NavigationTraceException r0 = new com.aliexpress.aer.core.navigation.tracer.NavigationTracer$NavigationTraceException
            r0.<init>(r13)
            s30.i r13 = s30.C21415i.m68740b()
            java.lang.String r2 = "getInstance(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r13, r2)
            r2 = 2
            com.aliexpress.aer.core.firebase.utils.AbstractC4882b.m20318f(r13, r0, r1, r2, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.navigation.tracer.NavigationTracer.m21125o(java.lang.String):void");
    }

    /* renamed from: p */
    public final void m21126p(Intent intent) {
        String strM21124i = m21124i(intent);
        if (strM21124i != null) {
            Map map = f17997e;
            Object linkedHashSet = map.get(strM21124i);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                map.put(strM21124i, linkedHashSet);
            }
            ((Collection) linkedHashSet).add(intent);
        }
    }

    /* renamed from: q */
    public final void m21127q(Intent intent, String str) {
        intent.putExtra("navigationTraceId", str);
        m21126p(intent);
    }

    /* renamed from: s */
    public final void m21128s(Intent intent) {
        m21121w(intent, m21122g(intent), false, 4, null);
    }
}
