package com.aliexpress.aer.core.toggle.legacy;

import android.support.v4.media.AbstractC0272a;
import com.aliexpress.aer.core.toggle.legacy.C5287a;
import com.aliexpress.aer.core.toggle.legacy.ForceFlag;
import fi.InterfaceC14501a;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p188ei.AbstractC14261d;
import p188ei.C14263f;
import p188ei.C14264g;
import p188ei.InterfaceC14259b;
import p364kf.AbstractC17761c;
import p459of.InterfaceC19653i;
import p745xh.C22991a;

/* renamed from: com.aliexpress.aer.core.toggle.legacy.a */
/* loaded from: classes.dex */
public class C5287a implements InterfaceC19653i {

    /* renamed from: a */
    public final InterfaceC14259b f18264a;

    /* renamed from: b */
    public final InterfaceC14259b f18265b;

    /* renamed from: c */
    public final ForceFlag f18266c;

    /* renamed from: d */
    public final List f18267d;

    /* renamed from: e */
    public final boolean f18268e;

    /* renamed from: f */
    public final String f18269f;

    /* renamed from: g */
    public boolean f18270g;

    /* renamed from: h */
    public Boolean f18271h;

    /* renamed from: i */
    public Map f18272i;

    /* renamed from: j */
    public final String f18273j;

    /* renamed from: com.aliexpress.aer.core.toggle.legacy.a$a */
    public static final class a {

        /* renamed from: e */
        public Boolean f18278e;

        /* renamed from: f */
        public String f18279f;

        /* renamed from: a */
        public InterfaceC14259b f18274a = new C14264g(true);

        /* renamed from: b */
        public InterfaceC14259b f18275b = new C14264g(true);

        /* renamed from: c */
        public ForceFlag f18276c = new C5288b(false);

        /* renamed from: d */
        public List f18277d = CollectionsKt.emptyList();

        /* renamed from: g */
        public boolean f18280g = true;

        /* renamed from: g */
        public static /* synthetic */ a m21500g(a aVar, String str, final boolean z11, Function1 function1, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = false;
            }
            if ((i11 & 4) != 0) {
                function1 = new Function1() { // from class: ei.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Boolean.valueOf(C5287a.a.m21501h(z11, (String) obj2));
                    }
                };
            }
            return aVar.m21506f(str, z11, function1);
        }

        /* renamed from: h */
        public static final boolean m21501h(boolean z11, String _key) {
            Intrinsics.checkNotNullParameter(_key, "_key");
            return C22991a.f68269m.m72850i(_key, z11);
        }

        /* renamed from: b */
        public final void m21502b(String str) {
        }

        /* renamed from: c */
        public final C5287a m21503c() {
            InterfaceC14259b interfaceC14259b = this.f18274a;
            if ((interfaceC14259b instanceof C14264g) && (this.f18275b instanceof C14264g)) {
                throw new IllegalStateException("At least, AB test or feature flag should be defined for feature.");
            }
            if (this.f18278e == null) {
                throw new IllegalStateException("isDevInProgress parameter must be defined explicitly.");
            }
            if (!(interfaceC14259b instanceof C14264g)) {
                Iterator it = CollectionsKt.filterIsInstance(this.f18277d, AbstractC14261d.class).iterator();
                if (it.hasNext()) {
                    AbstractC0272a.m854a(it.next());
                    throw null;
                }
            } else if (!this.f18277d.isEmpty()) {
                throw new IllegalStateException("To work with forceSwitcherAbVariantFlags, you need to define abFlag.");
            }
            InterfaceC14259b interfaceC14259b2 = this.f18274a;
            InterfaceC14259b interfaceC14259b3 = this.f18275b;
            ForceFlag forceFlag = this.f18276c;
            List list = this.f18277d;
            Boolean bool = this.f18278e;
            Intrinsics.checkNotNull(bool);
            C5287a c5287a = new C5287a(interfaceC14259b2, interfaceC14259b3, forceFlag, list, bool.booleanValue(), this.f18279f, this.f18280g, null);
            AbstractC17761c.m57885a(c5287a);
            return c5287a;
        }

        /* renamed from: d */
        public final a m21504d(InterfaceC14501a interfaceC14501a) {
            this.f18278e = interfaceC14501a != null ? Boolean.valueOf(interfaceC14501a.getDevInProgress()) : null;
            return this;
        }

        /* renamed from: e */
        public final a m21505e(Boolean bool) {
            this.f18278e = bool;
            return this;
        }

        /* renamed from: f */
        public final a m21506f(String key, boolean z11, Function1 extractor) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(extractor, "extractor");
            m21502b(key);
            this.f18275b = new C14263f(key, extractor);
            return this;
        }

        /* renamed from: i */
        public final a m21507i(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            this.f18276c = new ForceFlag(key);
            return this;
        }

        /* renamed from: j */
        public final a m21508j(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f18279f = name;
            return this;
        }
    }

    public /* synthetic */ C5287a(InterfaceC14259b interfaceC14259b, InterfaceC14259b interfaceC14259b2, ForceFlag forceFlag, List list, boolean z11, String str, boolean z12, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC14259b, interfaceC14259b2, forceFlag, list, z11, str, z12);
    }

    /* renamed from: d */
    private final boolean m21496d() {
        boolean zMo21493a = this.f18264a.mo21493a();
        boolean zMo21493a2 = this.f18265b.mo21493a();
        boolean zMo21493a3 = this.f18266c.mo21493a();
        if (this.f18266c.mo21494b() != ForceFlag.State.DONT_FORCED) {
            return zMo21493a3;
        }
        if (zMo21493a3) {
            return true;
        }
        return !this.f18268e && zMo21493a && zMo21493a2;
    }

    @Override // p459of.InterfaceC19653i
    /* renamed from: a */
    public boolean mo15240a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Intrinsics.areEqual(this.f18269f, key) || Intrinsics.areEqual(this.f18265b.getName(), key) || Intrinsics.areEqual(this.f18264a.getName(), key) || Intrinsics.areEqual(this.f18266c.getName(), key);
    }

    /* renamed from: b */
    public final Boolean m21497b(String featureKey) {
        Intrinsics.checkNotNullParameter(featureKey, "featureKey");
        if (mo15240a(featureKey)) {
            return Boolean.valueOf(m21498c());
        }
        return null;
    }

    /* renamed from: c */
    public final synchronized boolean m21498c() {
        if (this.f18270g) {
            return m21496d();
        }
        if (this.f18271h == null) {
            this.f18271h = Boolean.valueOf(m21496d());
        }
        Boolean bool = this.f18271h;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public String toString() {
        InterfaceC14259b interfaceC14259b = this.f18264a;
        InterfaceC14259b interfaceC14259b2 = this.f18265b;
        ForceFlag forceFlag = this.f18266c;
        boolean z11 = this.f18268e;
        boolean z12 = this.f18270g;
        return "AB: " + interfaceC14259b + " featureFlag: " + interfaceC14259b2 + " force: " + forceFlag + " isDevInProgress: " + z11 + " canValueBeChanged: " + z12 + (z12 ? "" : "\n(!) Reload app to apply new flag value");
    }

    public C5287a(InterfaceC14259b interfaceC14259b, InterfaceC14259b interfaceC14259b2, ForceFlag forceFlag, List list, boolean z11, String str, boolean z12) {
        this.f18264a = interfaceC14259b;
        this.f18265b = interfaceC14259b2;
        this.f18266c = forceFlag;
        this.f18267d = list;
        this.f18268e = z11;
        this.f18269f = str;
        this.f18270g = z12;
        this.f18272i = new LinkedHashMap();
        this.f18273j = interfaceC14259b2.getName() + interfaceC14259b.getName() + forceFlag.getName();
    }
}
