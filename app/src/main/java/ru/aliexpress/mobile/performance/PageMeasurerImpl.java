package ru.aliexpress.mobile.performance;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p005a1.AbstractC0051k;
import we0.C22740b;

/* loaded from: classes3.dex */
public class PageMeasurerImpl implements InterfaceC21017v, ViewTreeObserver.OnDrawListener {

    /* renamed from: o */
    public static final C20975b f62261o = new C20975b(null);

    /* renamed from: p */
    public static final C20976c f62262p = new C20976c("", Integer.MAX_VALUE, -1);

    /* renamed from: a */
    public final C20995g0 f62263a;

    /* renamed from: b */
    public final String f62264b;

    /* renamed from: c */
    public final long f62265c;

    /* renamed from: d */
    public boolean f62266d;

    /* renamed from: e */
    public boolean f62267e;

    /* renamed from: f */
    public boolean f62268f;

    /* renamed from: g */
    public boolean f62269g;

    /* renamed from: h */
    public boolean f62270h;

    /* renamed from: i */
    public final List f62271i;

    /* renamed from: j */
    public C20976c f62272j;

    /* renamed from: k */
    public C20976c f62273k;

    /* renamed from: l */
    public long f62274l;

    /* renamed from: m */
    public final C22740b f62275m;

    /* renamed from: n */
    public List f62276n;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lru/aliexpress/mobile/performance/PageMeasurerImpl$PerformanceLargeValueException;", "Ljava/lang/IllegalArgumentException;", "Lkotlin/IllegalArgumentException;", "prefix", "", "<init>", "(Ljava/lang/String;)V", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes6.dex */
    public static final class PerformanceLargeValueException extends IllegalArgumentException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PerformanceLargeValueException(@NotNull String prefix) {
            super("Performance - time_frame " + prefix + " is large value");
            Intrinsics.checkNotNullParameter(prefix, "prefix");
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m57991d2 = {"Lru/aliexpress/mobile/performance/PageMeasurerImpl$ResponseState;", "", "<init>", "(Ljava/lang/String;I)V", "SUCCESS", "ERROR", "client_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class ResponseState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ResponseState[] $VALUES;
        public static final ResponseState SUCCESS = new ResponseState("SUCCESS", 0);
        public static final ResponseState ERROR = new ResponseState("ERROR", 1);

        private static final /* synthetic */ ResponseState[] $values() {
            return new ResponseState[]{SUCCESS, ERROR};
        }

        static {
            ResponseState[] responseStateArr$values = $values();
            $VALUES = responseStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(responseStateArr$values);
        }

        private ResponseState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<ResponseState> getEntries() {
            return $ENTRIES;
        }

        public static ResponseState valueOf(String str) {
            return (ResponseState) Enum.valueOf(ResponseState.class, str);
        }

        public static ResponseState[] values() {
            return (ResponseState[]) $VALUES.clone();
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.PageMeasurerImpl$a */
    public final class ViewOnAttachStateChangeListenerC20974a implements View.OnAttachStateChangeListener, ViewTreeObserver.OnGlobalLayoutListener {

        /* renamed from: a */
        public final Window f62277a;

        /* renamed from: b */
        public final WeakReference f62278b;

        /* renamed from: c */
        public boolean f62279c;

        /* renamed from: d */
        public ViewTreeObserver f62280d;

        /* renamed from: e */
        public final /* synthetic */ PageMeasurerImpl f62281e;

        public ViewOnAttachStateChangeListenerC20974a(PageMeasurerImpl pageMeasurerImpl, View view, Window window) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(window, "window");
            this.f62281e = pageMeasurerImpl;
            this.f62277a = window;
            this.f62278b = new WeakReference(view);
            if (view.isAttachedToWindow()) {
                onViewAttachedToWindow(view);
            }
            view.addOnAttachStateChangeListener(this);
        }

        /* renamed from: a */
        public final void m67251a() {
            this.f62281e.m67247w();
            m67253c(false);
            ViewTreeObserver viewTreeObserver = this.f62280d;
            if (viewTreeObserver != null) {
                viewTreeObserver.removeOnGlobalLayoutListener(this);
            }
            this.f62280d = null;
        }

        /* renamed from: b */
        public final boolean m67252b(View view) {
            while (view != null) {
                if (view.getVisibility() != 0) {
                    return false;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            return true;
        }

        /* renamed from: c */
        public final void m67253c(boolean z11) {
            if (z11 == this.f62279c) {
                return;
            }
            this.f62279c = z11;
            if (z11) {
                ViewTreeObserver viewTreeObserver = this.f62280d;
                if (viewTreeObserver != null) {
                    viewTreeObserver.addOnDrawListener(this.f62281e);
                }
                this.f62281e.mo67248x(this.f62277a);
                return;
            }
            if (z11) {
                throw new NoWhenBranchMatchedException();
            }
            ViewTreeObserver viewTreeObserver2 = this.f62280d;
            if (viewTreeObserver2 != null) {
                viewTreeObserver2.removeOnDrawListener(this.f62281e);
            }
            this.f62281e.mo67249y(this.f62277a);
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            View view = (View) this.f62278b.get();
            if (view == null) {
                return;
            }
            m67253c(m67252b(view));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v11) {
            Intrinsics.checkNotNullParameter(v11, "v");
            m67251a();
            ViewTreeObserver viewTreeObserver = v11.getViewTreeObserver();
            viewTreeObserver.addOnGlobalLayoutListener(this);
            this.f62280d = viewTreeObserver;
            m67253c(m67252b(v11));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v11) {
            Intrinsics.checkNotNullParameter(v11, "v");
            m67251a();
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.PageMeasurerImpl$b */
    public static final class C20975b {
        public /* synthetic */ C20975b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C20975b() {
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.PageMeasurerImpl$c */
    public static final class C20976c {

        /* renamed from: a */
        public final String f62282a;

        /* renamed from: b */
        public final int f62283b;

        /* renamed from: c */
        public final long f62284c;

        public C20976c(String group, int i11, long j11) {
            Intrinsics.checkNotNullParameter(group, "group");
            this.f62282a = group;
            this.f62283b = i11;
            this.f62284c = j11;
        }

        /* renamed from: a */
        public final int m67254a() {
            return this.f62283b;
        }

        /* renamed from: b */
        public final String m67255b() {
            return this.f62282a;
        }

        /* renamed from: c */
        public final long m67256c() {
            return this.f62284c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C20976c)) {
                return false;
            }
            C20976c c20976c = (C20976c) obj;
            return Intrinsics.areEqual(this.f62282a, c20976c.f62282a) && this.f62283b == c20976c.f62283b && this.f62284c == c20976c.f62284c;
        }

        public int hashCode() {
            return (((this.f62282a.hashCode() * 31) + this.f62283b) * 31) + AbstractC0051k.m126a(this.f62284c);
        }

        public String toString() {
            return "ContentData(group=" + this.f62282a + ", area=" + this.f62283b + ", paintTime=" + this.f62284c + ")";
        }
    }

    /* renamed from: ru.aliexpress.mobile.performance.PageMeasurerImpl$d */
    public interface InterfaceC20977d {
        /* renamed from: a */
        void mo67257a(long j11);
    }

    public PageMeasurerImpl(C20995g0 collector, String page, long j11) {
        Intrinsics.checkNotNullParameter(collector, "collector");
        Intrinsics.checkNotNullParameter(page, "page");
        this.f62263a = collector;
        this.f62264b = page;
        this.f62265c = j11;
        this.f62266d = true;
        this.f62271i = new ArrayList();
        this.f62274l = -1L;
        this.f62275m = new C22740b();
        this.f62276n = CollectionsKt.emptyList();
    }

    /* renamed from: p */
    public static final void m67225p(PageMeasurerImpl pageMeasurerImpl, String str, int i11, boolean z11, long j11) {
        if (pageMeasurerImpl.f62268f) {
            long j12 = j11 - pageMeasurerImpl.f62265c;
            C20976c c20976cM67250z = pageMeasurerImpl.m67250z(str, i11, j12);
            C20976c c20976cM67227A = pageMeasurerImpl.m67227A(str, i11, j12);
            if (z11) {
                C20976c c20976c = f62262p;
                pageMeasurerImpl.f62272j = c20976c;
                pageMeasurerImpl.m67228B("time_to_lcp", c20976cM67250z);
                pageMeasurerImpl.f62273k = c20976c;
                pageMeasurerImpl.m67228B("time_to_full_cp", c20976cM67227A);
            }
        }
    }

    /* renamed from: v */
    public static final void m67226v(C22740b.a aVar, String str, double d11) {
        InterfaceC20983a0 interfaceC20983a0M67290a = AbstractC20985b0.m67290a();
        if (interfaceC20983a0M67290a != null) {
            interfaceC20983a0M67290a.mo57274a(aVar.m72367e(), d11, aVar.m72364b(), new PerformanceLargeValueException(str));
        }
    }

    /* renamed from: A */
    public final C20976c m67227A(String str, int i11, long j11) {
        C20976c c20976c = this.f62273k;
        if (i11 <= 0 || c20976c == f62262p) {
            return c20976c;
        }
        C20976c c20976c2 = new C20976c(str, i11, j11);
        this.f62273k = c20976c2;
        return c20976c2;
    }

    /* renamed from: B */
    public final void m67228B(String str, C20976c c20976c) {
        if (c20976c == null || c20976c.m67256c() < 0) {
            return;
        }
        m67244s(str, CollectionsKt.listOf(new C21009q("group", c20976c.m67255b())), c20976c.m67256c());
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: a */
    public void mo67229a(boolean z11) {
        InterfaceC21017v interfaceC21017vM67287b;
        if (this != AbstractC20984b.m67287b() && (interfaceC21017vM67287b = AbstractC20984b.m67287b()) != null) {
            interfaceC21017vM67287b.mo67229a(z11);
        }
        m67243r(z11 ? ResponseState.ERROR : ResponseState.SUCCESS);
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: b */
    public void mo67230b(List list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.f62276n = list;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: c */
    public List mo67231c() {
        return this.f62276n;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: d */
    public void mo67232d() {
        InterfaceC21017v interfaceC21017vM67287b;
        if (this != AbstractC20984b.m67287b() && (interfaceC21017vM67287b = AbstractC20984b.m67287b()) != null) {
            interfaceC21017vM67287b.mo67232d();
        }
        if (this.f62267e) {
            return;
        }
        this.f62267e = true;
        m67245t("time_to_request", SystemClock.elapsedRealtime() - this.f62265c);
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: e */
    public void mo67233e() {
        InterfaceC21017v interfaceC21017vM67287b;
        if (this != AbstractC20984b.m67287b() && (interfaceC21017vM67287b = AbstractC20984b.m67287b()) != null) {
            interfaceC21017vM67287b.mo67233e();
        }
        if (this.f62268f || this.f62274l == -1) {
            return;
        }
        this.f62268f = true;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: f */
    public void mo67234f(View view, Window window) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(window, "window");
        new ViewOnAttachStateChangeListenerC20974a(this, view, window);
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: g */
    public void mo67235g(final String group, final int i11, final boolean z11) {
        Intrinsics.checkNotNullParameter(group, "group");
        m67242q(new InterfaceC20977d() { // from class: ru.aliexpress.mobile.performance.w
            @Override // ru.aliexpress.mobile.performance.PageMeasurerImpl.InterfaceC20977d
            /* renamed from: a */
            public final void mo67257a(long j11) {
                PageMeasurerImpl.m67225p(this.f62345a, group, i11, z11, j11);
            }
        });
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: h */
    public void mo67236h() {
        C20976c c20976c = f62262p;
        this.f62272j = c20976c;
        this.f62273k = c20976c;
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: i */
    public void mo67237i() {
        mo67229a(false);
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    /* renamed from: j */
    public InterfaceC21004l mo67238j(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new C21006n(this, name);
    }

    /* renamed from: m */
    public void m67239m(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Window window = activity.getWindow();
        ViewTreeObserver viewTreeObserver = window.getDecorView().getViewTreeObserver();
        Intrinsics.checkNotNull(window);
        mo67248x(window);
        viewTreeObserver.addOnDrawListener(this);
    }

    /* renamed from: n */
    public final void m67240n(String name, double d11) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (m67241o() && d11 >= 0.0d) {
            this.f62275m.m72361a(name, mo67231c(), d11);
        }
    }

    /* renamed from: o */
    public boolean m67241o() {
        return this.f62266d;
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = jElapsedRealtime - this.f62265c;
        if (!this.f62269g) {
            m67245t("time_to_fp", j11);
            this.f62269g = true;
        }
        if (!this.f62270h && this.f62268f) {
            m67245t("time_to_fcp", j11);
            m67245t("time_response_to_fcp", jElapsedRealtime - this.f62274l);
            this.f62270h = true;
        }
        Iterator it = this.f62271i.iterator();
        while (it.hasNext()) {
            ((InterfaceC20977d) it.next()).mo67257a(jElapsedRealtime);
        }
        this.f62271i.clear();
    }

    /* renamed from: q */
    public final void m67242q(InterfaceC20977d listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f62271i.add(listener);
    }

    /* renamed from: r */
    public final void m67243r(ResponseState responseState) {
        if (this.f62274l == -1 && responseState == ResponseState.SUCCESS) {
            m67245t("time_to_response", SystemClock.elapsedRealtime() - this.f62265c);
            this.f62274l = SystemClock.elapsedRealtime();
        }
    }

    /* renamed from: s */
    public final void m67244s(String str, List list, double d11) {
        if (m67241o() && d11 >= 0.0d) {
            this.f62263a.mo67293b(str, this.f62264b, CollectionsKt.plus((Collection) mo67231c(), (Iterable) list), d11);
        }
    }

    @Override // ru.aliexpress.mobile.performance.InterfaceC21017v
    public void setEnabled(boolean z11) {
        this.f62266d = z11;
    }

    /* renamed from: t */
    public final void m67245t(String name, double d11) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (m67241o() && d11 >= 0.0d) {
            this.f62263a.mo67293b(name, this.f62264b, mo67231c(), d11);
        }
    }

    /* renamed from: u */
    public final boolean m67246u(C22740b.a aVar) {
        boolean z11;
        Double dM72366d = aVar.m72366d();
        Double dM72365c = aVar.m72365c();
        Double dM72363a = aVar.m72363a();
        if (dM72366d == null || dM72366d.doubleValue() < 60000.0d) {
            z11 = false;
        } else {
            m67226v(aVar, "minimum", dM72366d.doubleValue());
            z11 = true;
        }
        if (dM72365c != null && dM72365c.doubleValue() >= 60000.0d) {
            m67226v(aVar, "maximum", dM72365c.doubleValue());
            z11 = true;
        }
        if (dM72363a == null || dM72363a.doubleValue() < 60000.0d) {
            return z11;
        }
        m67226v(aVar, "average", dM72363a.doubleValue());
        return true;
    }

    /* renamed from: w */
    public final void m67247w() {
        for (C22740b.a aVar : this.f62275m.m72362b()) {
            if (!m67246u(aVar)) {
                Double dM72366d = aVar.m72366d();
                if (dM72366d != null) {
                    m67244s(aVar.m72367e() + "_min", aVar.m72364b(), dM72366d.doubleValue());
                }
                Double dM72363a = aVar.m72363a();
                if (dM72363a != null) {
                    m67244s(aVar.m72367e(), aVar.m72364b(), dM72363a.doubleValue());
                }
                Double dM72365c = aVar.m72365c();
                if (dM72365c != null) {
                    m67244s(aVar.m72367e() + "_max", aVar.m72364b(), dM72365c.doubleValue());
                }
            }
        }
    }

    /* renamed from: x */
    public void mo67248x(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
    }

    /* renamed from: y */
    public void mo67249y(Window window) {
        Intrinsics.checkNotNullParameter(window, "window");
    }

    /* renamed from: z */
    public final C20976c m67250z(String str, int i11, long j11) {
        C20976c c20976c = this.f62272j;
        if (i11 <= 0) {
            return c20976c;
        }
        if (c20976c != null && i11 <= c20976c.m67254a()) {
            return c20976c;
        }
        C20976c c20976c2 = new C20976c(str, i11, j11);
        this.f62272j = c20976c2;
        return c20976c2;
    }
}
