package kd0;

import android.app.Activity;
import android.os.SystemClock;
import com.aliexpress.service.app.BaseApplication;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.aliexpress.mobile.performance.AbstractC21011s;
import ru.aliexpress.mobile.performance.C21009q;
import ru.aliexpress.mobile.performance.InterfaceC21017v;

/* renamed from: kd0.h */
/* loaded from: classes3.dex */
public final class C17749h {

    /* renamed from: a */
    public final InterfaceC17746e f52629a;

    /* renamed from: b */
    public final long f52630b;

    /* renamed from: c */
    public final Lazy f52631c;

    /* renamed from: d */
    public final Set f52632d;

    /* renamed from: e */
    public final Lazy f52633e;

    public C17749h(InterfaceC17746e performanceAnalyticsPage) {
        Intrinsics.checkNotNullParameter(performanceAnalyticsPage, "performanceAnalyticsPage");
        this.f52629a = performanceAnalyticsPage;
        this.f52630b = SystemClock.elapsedRealtime();
        this.f52631c = LazyKt.lazy(new Function0() { // from class: kd0.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C17749h.m57771h(this.f52627a);
            }
        });
        this.f52632d = new LinkedHashSet();
        this.f52633e = LazyKt.lazy(new Function0() { // from class: kd0.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C17749h.m57772i(this.f52628a);
            }
        });
    }

    /* renamed from: h */
    public static final InterfaceC21017v m57771h(C17749h c17749h) {
        return AbstractC21011s.m67327a().mo67292a(c17749h.m57775e(), c17749h.f52630b);
    }

    /* renamed from: i */
    public static final a m57772i(C17749h c17749h) {
        return c17749h.new a();
    }

    /* renamed from: c */
    public final void m57773c(List labels) {
        Intrinsics.checkNotNullParameter(labels, "labels");
        List<C17742a> list = labels;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (C17742a c17742a : list) {
            arrayList.add(new C21009q(c17742a.m57752a(), StringsKt.take(c17742a.m57753b(), 100)));
        }
        InterfaceC21017v interfaceC21017vM57774d = m57774d();
        List listPlus = CollectionsKt.plus((Collection) arrayList, (Iterable) m57774d().mo67231c());
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listPlus) {
            if (hashSet.add(((C21009q) obj).m67322a())) {
                arrayList2.add(obj);
            }
        }
        interfaceC21017vM57774d.mo67230b(arrayList2);
    }

    /* renamed from: d */
    public final InterfaceC21017v m57774d() {
        return (InterfaceC21017v) this.f52631c.getValue();
    }

    /* renamed from: e */
    public final String m57775e() {
        return this.f52629a.getPageName();
    }

    /* renamed from: f */
    public final Set m57776f() {
        return this.f52632d;
    }

    /* renamed from: g */
    public final BaseApplication.InterfaceC8158b m57777g() {
        return (BaseApplication.InterfaceC8158b) this.f52633e.getValue();
    }

    /* renamed from: kd0.h$a */
    public static final class a implements BaseApplication.InterfaceC8158b {
        public a() {
        }

        @Override // com.aliexpress.service.app.BaseApplication.InterfaceC8158b
        /* renamed from: b */
        public void mo30714b(Activity activity) {
            C17749h.this.m57774d().mo67236h();
        }

        @Override // com.aliexpress.service.app.BaseApplication.InterfaceC8158b
        /* renamed from: a */
        public void mo30713a(Activity activity) {
        }
    }
}
