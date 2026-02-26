package com.aliexpress.aer.core.analytics.aer.trackedEventsStorage;

import android.content.Context;
import android.content.SharedPreferences;
import com.aliexpress.aer.core.analytics.aer.C4739m;
import com.aliexpress.aer.core.analytics.aer.InterfaceC4738l;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.collections.ArrayDeque;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.sync.InterfaceC18492a;
import kotlinx.coroutines.sync.MutexKt;
import p364kf.C17759a;
import pe.AbstractC20164a;
import pe.C20167d;
import pe.C20168e;

/* loaded from: classes.dex */
public final class TrackedEventsStorage {

    /* renamed from: j */
    public static final C4757a f17125j = new C4757a(null);

    /* renamed from: a */
    public final int f17126a;

    /* renamed from: b */
    public final InterfaceC4759b f17127b;

    /* renamed from: c */
    public final InterfaceC4766i f17128c;

    /* renamed from: d */
    public final InterfaceC18448n0 f17129d;

    /* renamed from: e */
    public final InterfaceC4738l f17130e;

    /* renamed from: f */
    public final InterfaceC18492a f17131f;

    /* renamed from: g */
    public final ArrayDeque f17132g;

    /* renamed from: h */
    public final SharedPreferences f17133h;

    /* renamed from: i */
    public final boolean f17134i;

    /* renamed from: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$a */
    public static final class C4757a {
        public /* synthetic */ C4757a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4757a() {
        }
    }

    public TrackedEventsStorage(int i11, InterfaceC4759b dao, InterfaceC4766i mapper, InterfaceC18448n0 coroutineScope, InterfaceC4738l logger, Context context) {
        Intrinsics.checkNotNullParameter(dao, "dao");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17126a = i11;
        this.f17127b = dao;
        this.f17128c = mapper;
        this.f17129d = coroutineScope;
        this.f17130e = logger;
        this.f17131f = MutexKt.m59323b(false, 1, null);
        this.f17132g = new ArrayDeque();
        this.f17133h = context.getSharedPreferences("TRACKED_STORAGE_SHARED_PREF", 0);
        m19897o();
        this.f17134i = C17759a.m57814J();
    }

    /* renamed from: k */
    public final void m19893k(AbstractC20164a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f17134i && (event instanceof C20168e)) {
            C20168e c20168e = (C20168e) event;
            if (Intrinsics.areEqual(c20168e.getActionType(), "page_view") || Intrinsics.areEqual(c20168e.getActionType(), "page_leave")) {
                return;
            }
            AbstractC18431j.m59116d(this.f17129d, null, null, new TrackedEventsStorage$checkEventHasCorrectPvId$1(event, this, null), 3, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m19894l(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$getCurrentEvents$1
            if (r0 == 0) goto L13
            r0 = r6
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$getCurrentEvents$1 r0 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$getCurrentEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$getCurrentEvents$1 r0 = new com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$getCurrentEvents$1
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L36
            if (r2 != r3) goto L2e
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.InterfaceC18492a) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L47
        L2e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L36:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.sync.a r6 = r5.f17131f
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r0 = r6.mo12825g(r4, r0)
            if (r0 != r1) goto L46
            return r1
        L46:
            r0 = r6
        L47:
            kotlin.collections.ArrayDeque r6 = r5.f17132g     // Catch: java.lang.Throwable -> L51
            java.util.List r6 = kotlin.collections.CollectionsKt.toList(r6)     // Catch: java.lang.Throwable -> L51
            r0.mo12826h(r4)
            return r6
        L51:
            r6 = move-exception
            r0.mo12826h(r4)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19894l(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: m */
    public final String m19895m() {
        return this.f17133h.getString("LAST_TRACKED_PV_NAME", null);
    }

    /* renamed from: n */
    public final String m19896n() {
        return this.f17133h.getString("LAST_TRACKED_PV_ID", null);
    }

    /* renamed from: o */
    public final void m19897o() {
        if (this.f17134i) {
            AbstractC18431j.m59116d(this.f17129d, null, null, new TrackedEventsStorage$loadPersistedEvents$1(this, null), 3, null);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(6:12|41|13|33|36|37)(2:17|18))(1:19))(3:20|(0)|31)|43|23|(2:26|24)|47|29|(4:32|33|36|37)|31|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0086, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0087, code lost:
    
        r0 = r11;
        r11 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m19898p(kotlin.coroutines.Continuation r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$persistEvents$1
            if (r0 == 0) goto L13
            r0 = r11
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$persistEvents$1 r0 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$persistEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$persistEvents$1 r0 = new com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$persistEvents$1
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L45
            if (r2 == r4) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r0 = r0.L$0
            kotlinx.coroutines.sync.a r0 = (kotlinx.coroutines.sync.InterfaceC18492a) r0
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L31
            goto L97
        L31:
            r11 = move-exception
            goto L9d
        L34:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L3c:
            java.lang.Object r2 = r0.L$0
            kotlinx.coroutines.sync.a r2 = (kotlinx.coroutines.sync.InterfaceC18492a) r2
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r2
            goto L55
        L45:
            kotlin.ResultKt.throwOnFailure(r11)
            kotlinx.coroutines.sync.a r11 = r10.f17131f
            r0.L$0 = r11
            r0.label = r4
            java.lang.Object r2 = r11.mo12825g(r5, r0)
            if (r2 != r1) goto L55
            goto L95
        L55:
            kotlin.Result$Companion r2 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L86
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.b r2 = r10.f17127b     // Catch: java.lang.Throwable -> L86
            kotlin.collections.ArrayDeque r4 = r10.f17132g     // Catch: java.lang.Throwable -> L86
            java.util.List r4 = kotlin.collections.CollectionsKt.toList(r4)     // Catch: java.lang.Throwable -> L86
            java.lang.Iterable r4 = (java.lang.Iterable) r4     // Catch: java.lang.Throwable -> L86
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.i r6 = r10.f17128c     // Catch: java.lang.Throwable -> L86
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L86
            r8 = 10
            int r8 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r8)     // Catch: java.lang.Throwable -> L86
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L86
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L86
        L72:
            boolean r8 = r4.hasNext()     // Catch: java.lang.Throwable -> L86
            if (r8 == 0) goto L8b
            java.lang.Object r8 = r4.next()     // Catch: java.lang.Throwable -> L86
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.a r8 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.C4758a) r8     // Catch: java.lang.Throwable -> L86
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.g r8 = r6.mo19923a(r8)     // Catch: java.lang.Throwable -> L86
            r7.add(r8)     // Catch: java.lang.Throwable -> L86
            goto L72
        L86:
            r0 = move-exception
            r9 = r0
            r0 = r11
            r11 = r9
            goto L9d
        L8b:
            r0.L$0 = r11     // Catch: java.lang.Throwable -> L86
            r0.label = r3     // Catch: java.lang.Throwable -> L86
            java.lang.Object r0 = r2.mo19905b(r7, r0)     // Catch: java.lang.Throwable -> L86
            if (r0 != r1) goto L96
        L95:
            return r1
        L96:
            r0 = r11
        L97:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L31
            kotlin.Result.m74317constructorimpl(r11)     // Catch: java.lang.Throwable -> L31
            goto La6
        L9d:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> Lac
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r11)     // Catch: java.lang.Throwable -> Lac
            kotlin.Result.m74317constructorimpl(r11)     // Catch: java.lang.Throwable -> Lac
        La6:
            r0.mo12826h(r5)
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        Lac:
            r11 = move-exception
            r0.mo12826h(r5)
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19898p(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: q */
    public final void m19899q(AbstractC20164a event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f17134i && (event instanceof C20168e)) {
            C20168e c20168e = (C20168e) event;
            if (Intrinsics.areEqual(c20168e.getActionType(), "page_view")) {
                m19902t(C20167d.m75821getPageLoadIdimpl(c20168e.m75833getPagerSyTqfU()));
                m19901s(C20167d.m75819getNameimpl(c20168e.m75833getPagerSyTqfU()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c3, code lost:
    
        if (m19898p(r0) == r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m19900r(java.util.List r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$saveEvents$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$saveEvents$1 r0 = (com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$saveEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$saveEvents$1 r0 = new com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage$saveEvents$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L44
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lc6
        L2e:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L36:
            java.lang.Object r9 = r0.L$1
            kotlinx.coroutines.sync.a r9 = (kotlinx.coroutines.sync.InterfaceC18492a) r9
            java.lang.Object r2 = r0.L$0
            java.util.List r2 = (java.util.List) r2
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r2
            goto L5d
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
            boolean r10 = r8.f17134i
            if (r10 != 0) goto L4e
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L4e:
            kotlinx.coroutines.sync.a r10 = r8.f17131f
            r0.L$0 = r9
            r0.L$1 = r10
            r0.label = r4
            java.lang.Object r2 = r10.mo12825g(r5, r0)
            if (r2 != r1) goto L5d
            goto Lc5
        L5d:
            kotlin.collections.ArrayDeque r2 = r8.f17132g     // Catch: java.lang.Throwable -> L7c
            java.lang.Iterable r9 = (java.lang.Iterable) r9     // Catch: java.lang.Throwable -> L7c
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7c
            r4.<init>()     // Catch: java.lang.Throwable -> L7c
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L7c
        L6a:
            boolean r6 = r9.hasNext()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto L7e
            java.lang.Object r6 = r9.next()     // Catch: java.lang.Throwable -> L7c
            boolean r7 = r6 instanceof pe.C20168e     // Catch: java.lang.Throwable -> L7c
            if (r7 == 0) goto L6a
            r4.add(r6)     // Catch: java.lang.Throwable -> L7c
            goto L6a
        L7c:
            r9 = move-exception
            goto Lc9
        L7e:
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L7c
            r6 = 10
            int r6 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r4, r6)     // Catch: java.lang.Throwable -> L7c
            r9.<init>(r6)     // Catch: java.lang.Throwable -> L7c
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L7c
        L8d:
            boolean r6 = r4.hasNext()     // Catch: java.lang.Throwable -> L7c
            if (r6 == 0) goto La1
            java.lang.Object r6 = r4.next()     // Catch: java.lang.Throwable -> L7c
            pe.e r6 = (pe.C20168e) r6     // Catch: java.lang.Throwable -> L7c
            com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.a r6 = com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.AbstractC4765h.m19922a(r6)     // Catch: java.lang.Throwable -> L7c
            r9.add(r6)     // Catch: java.lang.Throwable -> L7c
            goto L8d
        La1:
            r2.addAll(r9)     // Catch: java.lang.Throwable -> L7c
        La4:
            kotlin.collections.ArrayDeque r9 = r8.f17132g     // Catch: java.lang.Throwable -> L7c
            int r9 = r9.size()     // Catch: java.lang.Throwable -> L7c
            int r2 = r8.f17126a     // Catch: java.lang.Throwable -> L7c
            if (r9 <= r2) goto Lb4
            kotlin.collections.ArrayDeque r9 = r8.f17132g     // Catch: java.lang.Throwable -> L7c
            r9.removeFirst()     // Catch: java.lang.Throwable -> L7c
            goto La4
        Lb4:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L7c
            r10.mo12826h(r5)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r9 = r8.m19898p(r0)
            if (r9 != r1) goto Lc6
        Lc5:
            return r1
        Lc6:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        Lc9:
            r10.mo12826h(r5)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.analytics.aer.trackedEventsStorage.TrackedEventsStorage.m19900r(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: s */
    public final void m19901s(String str) {
        SharedPreferences sharedPrefs = this.f17133h;
        Intrinsics.checkNotNullExpressionValue(sharedPrefs, "sharedPrefs");
        SharedPreferences.Editor editorEdit = sharedPrefs.edit();
        editorEdit.putString("LAST_TRACKED_PV_NAME", str);
        editorEdit.apply();
    }

    /* renamed from: t */
    public final void m19902t(String str) {
        SharedPreferences sharedPrefs = this.f17133h;
        Intrinsics.checkNotNullExpressionValue(sharedPrefs, "sharedPrefs");
        SharedPreferences.Editor editorEdit = sharedPrefs.edit();
        editorEdit.putString("LAST_TRACKED_PV_ID", str);
        editorEdit.apply();
    }

    public /* synthetic */ TrackedEventsStorage(int i11, InterfaceC4759b interfaceC4759b, InterfaceC4766i interfaceC4766i, InterfaceC18448n0 interfaceC18448n0, InterfaceC4738l interfaceC4738l, Context context, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 300 : i11, interfaceC4759b, interfaceC4766i, interfaceC18448n0, (i12 & 16) != 0 ? C4739m.f17068a : interfaceC4738l, (i12 & 32) != 0 ? AbstractC8160a.m30717b() : context);
    }
}
