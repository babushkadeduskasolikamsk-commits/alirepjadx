package com.aliexpress.aer.core.analytics.aer.page;

import androidx.paging.AbstractC2394o;
import androidx.view.AbstractC2150h;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2176u;
import androidx.view.InterfaceC2178v;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import com.aliexpress.aer.core.analytics.aer.OpenAppReason;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.media.MessageID;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18450n2;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.AbstractC18522y;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18514w;
import org.jetbrains.annotations.NotNull;
import p186ef.C14228a;
import p252h.AbstractC14982b;
import p364kf.C17759a;
import p516qe.C20468e;
import p623te.C21850b;
import pe.C20167d;
import pe.C20168e;
import pe.C20170g;
import s30.C21415i;

/* loaded from: classes.dex */
public final class LocalPageTracker {

    /* renamed from: m */
    public static final C4744a f17072m = new C4744a(null);

    /* renamed from: n */
    public static final Map f17073n = MapsKt.mapOf(TuplesKt.m57998to("type", "page"));

    /* renamed from: a */
    public final InterfaceC18448n0 f17074a;

    /* renamed from: b */
    public InterfaceC18514w f17075b;

    /* renamed from: c */
    public final Map f17076c;

    /* renamed from: d */
    public Map f17077d;

    /* renamed from: e */
    public String f17078e;

    /* renamed from: f */
    public String f17079f;

    /* renamed from: g */
    public String f17080g;

    /* renamed from: h */
    public String f17081h;

    /* renamed from: i */
    public AppState f17082i;

    /* renamed from: j */
    public OpenAppReason f17083j;

    /* renamed from: k */
    public InterfaceC18512v1 f17084k;

    /* renamed from: l */
    public C4745b f17085l;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/page/LocalPageTracker$AppState;", "", "<init>", "(Ljava/lang/String;I)V", "Initialization", "Foreground", "Background", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class AppState {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ AppState[] $VALUES;
        public static final AppState Initialization = new AppState("Initialization", 0);
        public static final AppState Foreground = new AppState("Foreground", 1);
        public static final AppState Background = new AppState("Background", 2);

        private static final /* synthetic */ AppState[] $values() {
            return new AppState[]{Initialization, Foreground, Background};
        }

        static {
            AppState[] appStateArr$values = $values();
            $VALUES = appStateArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(appStateArr$values);
        }

        private AppState(String str, int i11) {
        }

        @NotNull
        public static EnumEntries<AppState> getEntries() {
            return $ENTRIES;
        }

        public static AppState valueOf(String str) {
            return (AppState) Enum.valueOf(AppState.class, str);
        }

        public static AppState[] values() {
            return (AppState[]) $VALUES.clone();
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/page/LocalPageTracker$OpenAppEventInForegroundState;", "Ljava/lang/IllegalStateException;", "Lkotlin/IllegalStateException;", "<init>", "()V", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class OpenAppEventInForegroundState extends IllegalStateException {
    }

    @Metadata(m57990d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m57991d2 = {"Lcom/aliexpress/aer/core/analytics/aer/page/LocalPageTracker$PageTrackerAppLifecycleObserver;", "Landroidx/lifecycle/i;", "<init>", "(Lcom/aliexpress/aer/core/analytics/aer/page/LocalPageTracker;)V", "Landroidx/lifecycle/v;", "owner", "", MessageID.onStop, "(Landroidx/lifecycle/v;)V", "onResume", "core-analytics_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public final class PageTrackerAppLifecycleObserver implements InterfaceC2152i {
        public PageTrackerAppLifecycleObserver() {
        }

        @Override // androidx.view.InterfaceC2152i
        /* renamed from: b */
        public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10350a(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10351b(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10352c(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public void onResume(InterfaceC2178v owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            LocalPageTracker.this.m19823m();
        }

        @Override // androidx.view.InterfaceC2152i
        public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
            AbstractC2150h.m10354e(this, interfaceC2178v);
        }

        @Override // androidx.view.InterfaceC2152i
        public void onStop(InterfaceC2178v owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            LocalPageTracker.this.m19822l();
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker$a */
    public static final class C4744a {
        public /* synthetic */ C4744a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4744a() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker$c */
    /* loaded from: classes4.dex */
    public static final class C4746c {

        /* renamed from: a */
        public final boolean f17090a;

        /* renamed from: b */
        public final Map f17091b;

        public /* synthetic */ C4746c(boolean z11, Map map, DefaultConstructorMarker defaultConstructorMarker) {
            this(z11, map);
        }

        /* renamed from: a */
        public final Map m19837a() {
            return this.f17091b;
        }

        /* renamed from: b */
        public final boolean m19838b() {
            return this.f17090a;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean equals(java.lang.Object r5) {
            /*
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker.C4746c
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker$c r5 = (com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker.C4746c) r5
                boolean r1 = r4.f17090a
                boolean r3 = r5.f17090a
                if (r1 == r3) goto L13
                return r2
            L13:
                java.util.Map r1 = r4.f17091b
                java.util.Map r5 = r5.f17091b
                if (r1 != 0) goto L1f
                if (r5 != 0) goto L1d
                r5 = 1
                goto L26
            L1d:
                r5 = 0
                goto L26
            L1f:
                if (r5 != 0) goto L22
                goto L1d
            L22:
                boolean r5 = pe.C20167d.m75815equalsimpl0(r1, r5)
            L26:
                if (r5 != 0) goto L29
                return r2
            L29:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker.C4746c.equals(java.lang.Object):boolean");
        }

        public int hashCode() {
            int iM11299a = AbstractC2394o.m11299a(this.f17090a) * 31;
            Map map = this.f17091b;
            return iM11299a + (map == null ? 0 : C20167d.m75827hashCodeimpl(map));
        }

        public String toString() {
            boolean z11 = this.f17090a;
            Map map = this.f17091b;
            return "UpdateParamsResult(isPageViewTracked=" + z11 + ", page=" + (map == null ? "null" : C20167d.m75829toStringimpl(map)) + ")";
        }

        public C4746c(boolean z11, Map map) {
            this.f17090a = z11;
            this.f17091b = map;
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker$d */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C4747d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f17092a;

        static {
            int[] iArr = new int[AppState.values().length];
            try {
                iArr[AppState.Initialization.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppState.Background.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppState.Foreground.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17092a = iArr;
        }
    }

    public LocalPageTracker(InterfaceC18448n0 coroutineScope) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.f17074a = coroutineScope;
        this.f17075b = AbstractC18522y.m59429b(null, 1, null);
        this.f17076c = new LinkedHashMap();
        this.f17082i = AppState.Initialization;
        this.f17085l = new C4745b(null, null, null, 7, null);
    }

    /* renamed from: C */
    public static /* synthetic */ void m19805C(LocalPageTracker localPageTracker, String str, Map map, Map map2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            map = localPageTracker.f17077d;
        }
        if ((i11 & 4) != 0) {
            map2 = f17073n;
        }
        localPageTracker.m19812B(str, map, map2);
    }

    /* renamed from: o */
    public static /* synthetic */ void m19808o(LocalPageTracker localPageTracker, OpenAppReason openAppReason, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = null;
        }
        localPageTracker.m19824n(openAppReason, str);
    }

    /* renamed from: x */
    public static final boolean m19809x(String str) {
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt == '_' || cCharAt == '-' || cCharAt == ' ') {
                return false;
            }
        }
        return true;
    }

    /* renamed from: z */
    public static /* synthetic */ void m19810z(LocalPageTracker localPageTracker, Map map, AppState appState, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            appState = localPageTracker.f17082i;
        }
        localPageTracker.m19833y(map, appState);
    }

    /* renamed from: A */
    public final void m19811A(C4749b c4749b) {
        m19812B("page_view", m19815e(), MapsKt.plus(f17073n, c4749b.m19857o()));
    }

    /* renamed from: B */
    public final void m19812B(String str, Map map, Map map2) {
        C20170g c20170gM65461b;
        if (map == null) {
            return;
        }
        String strM75821getPageLoadIdimpl = C20167d.m75821getPageLoadIdimpl(map);
        if (strM75821getPageLoadIdimpl == null || (c20170gM65461b = (C20170g) this.f17076c.get(strM75821getPageLoadIdimpl)) == null) {
            c20170gM65461b = C20468e.f60192a.m65461b();
        }
        AbstractC4737k.m19790c(new C20168e(str, map, null, null, map2, c20170gM65461b, null, 72, null), Intrinsics.areEqual(str, "page_view") || Intrinsics.areEqual(str, "click_open_app"));
    }

    /* renamed from: c */
    public final void m19813c(C20168e event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C14228a.f42041a.m50291a(event.getActionType())) {
            this.f17079f = event.getUuid();
        }
    }

    /* renamed from: d */
    public final void m19814d(C4749b c4749b) {
        if (Intrinsics.areEqual(c4749b.m19853k(), "Error")) {
            return;
        }
        String strM19846d = c4749b.m19846d();
        if (strM19846d == null || strM19846d.length() == 0) {
            C21850b.f64903a.m69827h("Missing aerAbTestIds for page " + c4749b.m19853k() + " (" + c4749b.m19847e() + ")");
        }
    }

    /* renamed from: e */
    public final Map m19815e() {
        Map map = this.f17077d;
        C20167d c20167dM75808boximpl = map != null ? C20167d.m75808boximpl(map) : null;
        if (c20167dM75808boximpl != null) {
            return C20167d.m75812copyrBeSY1c$core_analytics_release(c20167dM75808boximpl.m75830unboximpl(), (1048383 & 1) != 0 ? null : null, (1048383 & 2) != 0 ? null : null, (1048383 & 4) != 0 ? null : null, (1048383 & 8) != 0 ? null : null, (1048383 & 16) != 0 ? null : null, (1048383 & 32) != 0 ? null : null, (1048383 & 64) != 0 ? null : this.f17085l.m19835b(), (1048383 & 128) != 0 ? null : this.f17085l.m19836c(), (1048383 & 256) != 0 ? null : null, (1048383 & 512) != 0 ? null : null, (1048383 & 1024) != 0 ? null : null, (1048383 & 2048) != 0 ? null : null, (1048383 & 4096) != 0 ? null : null, (1048383 & 8192) != 0 ? null : null, (1048383 & 16384) != 0 ? null : null, (1048383 & 32768) != 0 ? null : null, (1048383 & 65536) != 0 ? null : null, (1048383 & 131072) != 0 ? null : null, (1048383 & 262144) != 0 ? null : null, (1048383 & 524288) != 0 ? null : null, (1048383 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : MapsKt.mapOf(TuplesKt.m57998to("clickId", this.f17085l.m19834a())));
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: f */
    public final InterfaceC2176u m19816f() {
        return new PageTrackerAppLifecycleObserver();
    }

    /* renamed from: g */
    public final Map m19817g() {
        Map map = this.f17077d;
        return map == null ? C20167d.m75809constructorimpl("Unknown", (2097150 & 2) != 0 ? null : null, (2097150 & 4) != 0 ? null : null, (2097150 & 8) != 0 ? null : null, (2097150 & 16) != 0 ? null : null, (2097150 & 32) != 0 ? null : null, (2097150 & 64) != 0 ? null : null, (2097150 & 128) != 0 ? null : null, (2097150 & 256) != 0 ? null : null, (2097150 & 512) != 0 ? null : null, (2097150 & 1024) != 0 ? null : null, (2097150 & 2048) != 0 ? null : null, (2097150 & 4096) != 0 ? null : null, (2097150 & 8192) != 0 ? null : null, (2097150 & 16384) != 0 ? null : null, (2097150 & 32768) != 0 ? null : null, (2097150 & 65536) != 0 ? null : null, (2097150 & 131072) != 0 ? null : null, (2097150 & 262144) != 0 ? null : null, (2097150 & 524288) == 0 ? null : null, (2097150 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : null) : map;
    }

    /* renamed from: h */
    public final String m19818h() {
        if (C17759a.m57821Q()) {
            return this.f17081h;
        }
        String str = this.f17081h;
        if (Intrinsics.areEqual(this.f17080g, str)) {
            return null;
        }
        return str;
    }

    /* renamed from: i */
    public final boolean m19819i() {
        return this.f17078e != null;
    }

    /* renamed from: j */
    public final boolean m19820j(C4749b pageParameters) {
        Intrinsics.checkNotNullParameter(pageParameters, "pageParameters");
        return Intrinsics.areEqual(pageParameters.m19855m(), this.f17078e);
    }

    /* renamed from: k */
    public final void m19821k() {
        this.f17078e = null;
    }

    /* renamed from: l */
    public final void m19822l() {
        m19805C(this, "click_close_app", null, null, 6, null);
        InterfaceC18512v1 interfaceC18512v1 = this.f17084k;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        if (this.f17075b.mo58265h()) {
            this.f17075b = AbstractC18522y.m59429b(null, 1, null);
        }
        this.f17083j = null;
        this.f17081h = null;
        this.f17080g = null;
        this.f17079f = null;
        this.f17082i = AppState.Background;
    }

    /* renamed from: m */
    public final void m19823m() {
        if (C17759a.m57821Q()) {
            if (this.f17083j != null) {
                return;
            } else {
                this.f17083j = OpenAppReason.FromIcon;
            }
        } else if (this.f17083j == null) {
            this.f17083j = OpenAppReason.FromBackground;
        }
        InterfaceC18512v1 interfaceC18512v1 = this.f17084k;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f17084k = AbstractC18431j.m59116d(this.f17074a, null, null, new LocalPageTracker$onAppMovedToForeground$1(this, null), 3, null);
        this.f17082i = AppState.Foreground;
    }

    /* renamed from: n */
    public final void m19824n(OpenAppReason reason, String str) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f17083j = reason;
        this.f17081h = str;
        this.f17080g = str;
        if (C17759a.m57821Q()) {
            m19810z(this, C20167d.m75809constructorimpl(null, (2097150 & 2) != 0 ? null : null, (2097150 & 4) != 0 ? null : null, (2097150 & 8) != 0 ? null : null, (2097150 & 16) != 0 ? null : null, (2097150 & 32) != 0 ? null : null, (2097150 & 64) != 0 ? null : null, (2097150 & 128) != 0 ? null : str, (2097150 & 256) != 0 ? null : null, (2097150 & 512) != 0 ? null : null, (2097150 & 1024) != 0 ? null : null, (2097150 & 2048) != 0 ? null : null, (2097150 & 4096) != 0 ? null : null, (2097150 & 8192) != 0 ? null : null, (2097150 & 16384) != 0 ? null : null, (2097150 & 32768) != 0 ? null : null, (2097150 & 65536) != 0 ? null : null, (2097150 & 131072) != 0 ? null : null, (2097150 & 262144) != 0 ? null : null, (2097150 & 524288) == 0 ? null : null, (2097150 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : null), null, 2, null);
        }
    }

    /* renamed from: p */
    public final void m19825p(C4749b c4749b) {
        if (c4749b.m19845c() != null || c4749b.m19846d() != null) {
            C20468e c20468e = C20468e.f60192a;
            c20468e.m65462c(C20170g.copy$default(c20468e.m65461b(), null, null, null, false, null, null, null, null, null, c4749b.m19845c(), c4749b.m19846d(), null, null, 6655, null));
        }
        m19814d(c4749b);
    }

    /* renamed from: q */
    public final boolean m19826q(C4749b pageParameters, boolean z11) {
        Intrinsics.checkNotNullParameter(pageParameters, "pageParameters");
        m19825p(pageParameters);
        String strM19818h = m19818h();
        String str = this.f17080g;
        String str2 = this.f17079f;
        Map mapM75830unboximpl = null;
        if (str2 != null) {
            this.f17079f = null;
            Unit unit = Unit.INSTANCE;
        } else {
            str2 = null;
        }
        this.f17085l = new C4745b(strM19818h, str, str2);
        if (m19820j(pageParameters)) {
            m19830u(AbstractC4751d.m19867b(pageParameters, this.f17077d));
            return false;
        }
        if (!pageParameters.m19864v()) {
            return false;
        }
        Map map = this.f17077d;
        if (map != null) {
            C20167d c20167dM75808boximpl = C20167d.m75808boximpl(map);
            c20167dM75808boximpl.m75830unboximpl();
            if (!m19819i()) {
                c20167dM75808boximpl = null;
            }
            if (c20167dM75808boximpl != null) {
                mapM75830unboximpl = c20167dM75808boximpl.m75830unboximpl();
            }
        }
        m19805C(this, "page_leave", mapM75830unboximpl, null, 4, null);
        m19821k();
        m19830u(AbstractC4751d.m19866a(pageParameters, this.f17077d));
        this.f17078e = pageParameters.m19855m();
        if (!z11 || pageParameters.m19853k() == null) {
            return false;
        }
        m19811A(pageParameters);
        return true;
    }

    /* renamed from: r */
    public final C4746c m19827r(C4749b pageParameters, boolean z11) {
        Intrinsics.checkNotNullParameter(pageParameters, "pageParameters");
        m19825p(pageParameters);
        boolean z12 = false;
        DefaultConstructorMarker defaultConstructorMarker = null;
        if (!pageParameters.m19864v()) {
            return new C4746c(z12, this.f17077d, defaultConstructorMarker);
        }
        m19828s(pageParameters);
        if (m19820j(pageParameters)) {
            Map mapM19867b = AbstractC4751d.m19867b(pageParameters, this.f17077d);
            m19830u(mapM19867b);
            if (z11) {
                m19811A(pageParameters);
                return new C4746c(true, mapM19867b, defaultConstructorMarker);
            }
        }
        return new C4746c(z12, this.f17077d, defaultConstructorMarker);
    }

    /* renamed from: s */
    public final void m19828s(C4749b c4749b) {
        if (c4749b.m19856n() == null) {
            return;
        }
        if (!C17759a.m57852l0()) {
            if (this.f17076c.containsKey(c4749b.m19856n())) {
                return;
            }
            this.f17076c.put(c4749b.m19856n(), C20468e.f60192a.m65461b());
        } else {
            Map map = this.f17076c;
            String strM19856n = c4749b.m19856n();
            C20170g c20170gM19860r = c4749b.m19860r();
            if (c20170gM19860r == null) {
                return;
            }
            map.put(strM19856n, c20170gM19860r);
        }
    }

    /* renamed from: t */
    public final void m19829t(Map page, Map extraData) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        m19830u(C20167d.m75812copyrBeSY1c$core_analytics_release(page, (1048383 & 1) != 0 ? null : null, (1048383 & 2) != 0 ? null : null, (1048383 & 4) != 0 ? null : null, (1048383 & 8) != 0 ? null : null, (1048383 & 16) != 0 ? null : null, (1048383 & 32) != 0 ? null : null, (1048383 & 64) != 0 ? null : null, (1048383 & 128) != 0 ? null : null, (1048383 & 256) != 0 ? null : null, (1048383 & 512) != 0 ? null : null, (1048383 & 1024) != 0 ? null : null, (1048383 & 2048) != 0 ? null : null, (1048383 & 4096) != 0 ? null : null, (1048383 & 8192) != 0 ? null : null, (1048383 & 16384) != 0 ? null : null, (1048383 & 32768) != 0 ? null : null, (1048383 & 65536) != 0 ? null : null, (1048383 & 131072) != 0 ? null : null, (1048383 & 262144) != 0 ? null : null, (1048383 & 524288) != 0 ? null : null, (1048383 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : extraData));
        m19821k();
    }

    /* renamed from: u */
    public final void m19830u(Map map) {
        this.f17077d = map;
        this.f17075b.mo59406I(C20167d.m75808boximpl(m19815e()));
    }

    /* renamed from: v */
    public final void m19831v(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.f17080g = url;
    }

    /* renamed from: w */
    public final void m19832w(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Set setKeySet = params.keySet();
        if (!AbstractC14982b.m52392a(setKeySet) || !setKeySet.isEmpty()) {
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                if (!m19809x((String) it.next())) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
            }
        }
        Map map = this.f17077d;
        m19830u(map != null ? C20167d.m75812copyrBeSY1c$core_analytics_release(map, (1048383 & 1) != 0 ? null : null, (1048383 & 2) != 0 ? null : null, (1048383 & 4) != 0 ? null : null, (1048383 & 8) != 0 ? null : null, (1048383 & 16) != 0 ? null : null, (1048383 & 32) != 0 ? null : null, (1048383 & 64) != 0 ? null : null, (1048383 & 128) != 0 ? null : null, (1048383 & 256) != 0 ? null : null, (1048383 & 512) != 0 ? null : null, (1048383 & 1024) != 0 ? null : null, (1048383 & 2048) != 0 ? null : null, (1048383 & 4096) != 0 ? null : null, (1048383 & 8192) != 0 ? null : null, (1048383 & 16384) != 0 ? null : null, (1048383 & 32768) != 0 ? null : null, (1048383 & 65536) != 0 ? null : null, (1048383 & 131072) != 0 ? null : null, (1048383 & 262144) != 0 ? null : null, (1048383 & 524288) != 0 ? null : null, (1048383 & UCCore.VERIFY_POLICY_WITH_MD5) != 0 ? MapsKt.emptyMap() : params) : null);
    }

    /* renamed from: y */
    public final void m19833y(Map map, AppState appState) {
        String str;
        OpenAppReason openAppReason = this.f17083j;
        if (openAppReason != null) {
            String reason$core_analytics_release = C17759a.m57821Q() ? openAppReason.getReason() : openAppReason.getOldReason();
            if (reason$core_analytics_release == null) {
                return;
            }
            if (C17759a.m57821Q()) {
                int i11 = C4747d.f17092a[appState.ordinal()];
                if (i11 == 1) {
                    str = "_terminated";
                } else {
                    if (i11 != 2) {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        C21415i.m68740b().m68743e(new OpenAppEventInForegroundState());
                        return;
                    }
                    str = "_background";
                }
            } else {
                str = "";
            }
            m19812B("click_open_app", map, MapsKt.plus(f17073n, MapsKt.mapOf(TuplesKt.m57998to("reason", reason$core_analytics_release + str))));
        }
    }

    /* renamed from: com.aliexpress.aer.core.analytics.aer.page.LocalPageTracker$b */
    /* loaded from: classes4.dex */
    public static final class C4745b {

        /* renamed from: a */
        public final String f17087a;

        /* renamed from: b */
        public final String f17088b;

        /* renamed from: c */
        public final String f17089c;

        public C4745b(String str, String str2, String str3) {
            this.f17087a = str;
            this.f17088b = str2;
            this.f17089c = str3;
        }

        /* renamed from: a */
        public final String m19834a() {
            return this.f17089c;
        }

        /* renamed from: b */
        public final String m19835b() {
            return this.f17088b;
        }

        /* renamed from: c */
        public final String m19836c() {
            return this.f17087a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C4745b)) {
                return false;
            }
            C4745b c4745b = (C4745b) obj;
            return Intrinsics.areEqual(this.f17087a, c4745b.f17087a) && Intrinsics.areEqual(this.f17088b, c4745b.f17088b) && Intrinsics.areEqual(this.f17089c, c4745b.f17089c);
        }

        public int hashCode() {
            String str = this.f17087a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f17088b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f17089c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "PageEnterData(shortExternalUrl=" + this.f17087a + ", externalUrl=" + this.f17088b + ", clickId=" + this.f17089c + ")";
        }

        public /* synthetic */ C4745b(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
        }
    }

    public /* synthetic */ LocalPageTracker(InterfaceC18448n0 interfaceC18448n0, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? AbstractC18452o0.m59180a(C18527z0.m59436a().plus(AbstractC18450n2.m59144b(null, 1, null))) : interfaceC18448n0);
    }
}
