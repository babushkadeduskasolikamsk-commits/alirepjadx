package com.alibaba.aliexpress.featuremanager;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.common.monitor.MonitorUtil;
import com.google.android.play.core.splitinstall.SplitInstallException;
import com.google.android.play.core.splitinstall.SplitInstallRequest;
import com.google.android.play.core.tasks.OnCompleteListener;
import com.google.android.play.core.tasks.OnFailureListener;
import com.google.android.play.core.tasks.OnSuccessListener;
import com.google.android.play.core.tasks.Task;
import com.taobao.process.interaction.ipc.IpcMessageConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p315j$.util.Objects;
import t20.AbstractC21680b;
import t20.AbstractC21682c;
import t20.InterfaceC21678a;
import t20.InterfaceC21684d;

/* loaded from: classes3.dex */
public final class FeatureManager {

    /* renamed from: g */
    public static FeatureManager f13702g;

    /* renamed from: h */
    public static final C4038a f13703h = new C4038a(null);

    /* renamed from: a */
    public final Map f13704a;

    /* renamed from: b */
    public final Lazy f13705b;

    /* renamed from: c */
    public AbstractC21682c f13706c;

    /* renamed from: d */
    public final Lazy f13707d;

    /* renamed from: e */
    public final Map f13708e;

    /* renamed from: f */
    public final boolean f13709f;

    /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureManager$a */
    public static final class C4038a {
        public C4038a() {
        }

        /* renamed from: b */
        public static /* synthetic */ FeatureManager m16901b(C4038a c4038a, Context context, boolean z11, int i11, Object obj) {
            if ((i11 & 2) != 0) {
                z11 = true;
            }
            return c4038a.m16902a(context, z11);
        }

        /* renamed from: a */
        public final FeatureManager m16902a(Context context, boolean z11) {
            FeatureManager featureManager;
            Intrinsics.checkParameterIsNotNull(context, "context");
            FeatureManager featureManager2 = FeatureManager.f13702g;
            if (featureManager2 != null) {
                return featureManager2;
            }
            synchronized (this) {
                featureManager = FeatureManager.f13702g;
                if (featureManager == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
                    featureManager = new FeatureManager(applicationContext, z11, null);
                    FeatureManager.f13702g = featureManager;
                }
            }
            return featureManager;
        }

        public /* synthetic */ C4038a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureManager$b */
    public static final class C4039b implements OnSuccessListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4047b f13710a;

        /* renamed from: b */
        public final /* synthetic */ FeatureManager f13711b;

        /* renamed from: c */
        public final /* synthetic */ Task f13712c;

        /* renamed from: d */
        public final /* synthetic */ C4048c f13713d;

        public C4039b(InterfaceC4047b interfaceC4047b, FeatureManager featureManager, Task task, C4048c c4048c) {
            this.f13710a = interfaceC4047b;
            this.f13711b = featureManager;
            this.f13712c = task;
            this.f13713d = c4048c;
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureManager$c */
    public static final class C4040c implements OnFailureListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4047b f13714a;

        /* renamed from: b */
        public final /* synthetic */ FeatureManager f13715b;

        /* renamed from: c */
        public final /* synthetic */ Task f13716c;

        /* renamed from: d */
        public final /* synthetic */ C4048c f13717d;

        public C4040c(InterfaceC4047b interfaceC4047b, FeatureManager featureManager, Task task, C4048c c4048c) {
            this.f13714a = interfaceC4047b;
            this.f13715b = featureManager;
            this.f13716c = task;
            this.f13717d = c4048c;
        }
    }

    /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureManager$d */
    public static final class C4041d implements OnCompleteListener {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4047b f13718a;

        /* renamed from: b */
        public final /* synthetic */ FeatureManager f13719b;

        /* renamed from: c */
        public final /* synthetic */ Task f13720c;

        /* renamed from: d */
        public final /* synthetic */ C4048c f13721d;

        public C4041d(InterfaceC4047b interfaceC4047b, FeatureManager featureManager, Task task, C4048c c4048c) {
            this.f13718a = interfaceC4047b;
            this.f13719b = featureManager;
            this.f13720c = task;
            this.f13721d = c4048c;
        }
    }

    public FeatureManager(final Context context, boolean z11) {
        this.f13709f = z11;
        this.f13704a = new LinkedHashMap();
        this.f13705b = LazyKt.lazy(new Function0<InterfaceC21678a>() { // from class: com.alibaba.aliexpress.featuremanager.FeatureManager$installManager$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final InterfaceC21678a invoke() {
                InterfaceC21678a interfaceC21678aM69476a = AbstractC21680b.m69476a(context);
                interfaceC21678aM69476a.mo69472a(this.this$0.m16897q());
                return interfaceC21678aM69476a;
            }
        });
        this.f13707d = LazyKt.lazy(new Function0<InterfaceC21684d>() { // from class: com.alibaba.aliexpress.featuremanager.FeatureManager$installStateListener$2

            /* renamed from: com.alibaba.aliexpress.featuremanager.FeatureManager$installStateListener$2$a */
            public static final class C4042a implements InterfaceC21684d {
                public C4042a() {
                }

                @Override // q20.InterfaceC20351a
                /* renamed from: b, reason: merged with bridge method [inline-methods] */
                public final void mo16903a(AbstractC21682c state) {
                    C4053h c4053hM16924g;
                    C4053h c4053hM16924g2;
                    C4053h c4053hM16924g3;
                    C4053h c4053hM16924g4;
                    C4053h c4053hM16924g5;
                    Intrinsics.checkExpressionValueIsNotNull(state, "state");
                    AbstractC4055j.m16966b(state);
                    int iMo69483f = state.mo69483f();
                    C4048c c4048c = (C4048c) FeatureManager$installStateListener$2.this.this$0.f13704a.get(Integer.valueOf(iMo69483f));
                    if (c4048c != null) {
                        switch (state.mo69484g()) {
                            case 2:
                                C4048c c4048c2 = (C4048c) FeatureManager$installStateListener$2.this.this$0.f13704a.get(Integer.valueOf(iMo69483f));
                                if (c4048c2 != null && (c4053hM16924g = c4048c2.m16924g()) != null) {
                                    c4053hM16924g.m16954p(state.mo69478a());
                                    c4053hM16924g.m16960v(state.mo69485h());
                                    if (c4053hM16924g.m16940b() < 0) {
                                        c4053hM16924g.m16952n(System.currentTimeMillis());
                                        break;
                                    }
                                }
                                break;
                            case 3:
                            case 4:
                                C4048c c4048c3 = (C4048c) FeatureManager$installStateListener$2.this.this$0.f13704a.get(Integer.valueOf(iMo69483f));
                                if (c4048c3 != null && (c4053hM16924g2 = c4048c3.m16924g()) != null) {
                                    c4053hM16924g2.m16954p(state.mo69478a());
                                    c4053hM16924g2.m16960v(state.mo69485h());
                                    if (c4053hM16924g2.m16941c() < 0) {
                                        c4053hM16924g2.m16953o(System.currentTimeMillis());
                                        break;
                                    }
                                }
                                break;
                            case 5:
                                c4048c.m16927j(0);
                                C4048c c4048c4 = (C4048c) FeatureManager$installStateListener$2.this.this$0.f13704a.remove(Integer.valueOf(iMo69483f));
                                if (c4048c4 != null && (c4053hM16924g3 = c4048c4.m16924g()) != null) {
                                    c4053hM16924g3.m16954p(state.mo69485h());
                                    c4053hM16924g3.m16960v(state.mo69485h());
                                    FeatureManager.m16886t(FeatureManager$installStateListener$2.this.this$0, c4053hM16924g3, 1, null, 4, null);
                                    break;
                                }
                                break;
                            case 6:
                                c4048c.m16927j(1);
                                c4048c.m16926i(new SplitInstallException(state.mo69479b()));
                                C4048c c4048c5 = (C4048c) FeatureManager$installStateListener$2.this.this$0.f13704a.remove(Integer.valueOf(iMo69483f));
                                if (c4048c5 != null && (c4053hM16924g4 = c4048c5.m16924g()) != null) {
                                    FeatureManager$installStateListener$2.this.this$0.m16899s(c4053hM16924g4, 2, Integer.valueOf(state.mo69479b()));
                                    break;
                                }
                                break;
                            case 7:
                                c4048c.m16927j(2);
                                C4048c c4048c6 = (C4048c) FeatureManager$installStateListener$2.this.this$0.f13704a.remove(Integer.valueOf(iMo69483f));
                                if (c4048c6 != null && (c4053hM16924g5 = c4048c6.m16924g()) != null) {
                                    FeatureManager.m16886t(FeatureManager$installStateListener$2.this.this$0, c4053hM16924g5, 3, null, 4, null);
                                    break;
                                }
                                break;
                        }
                        InterfaceC4047b interfaceC4047bM16922e = c4048c.m16922e();
                        if (interfaceC4047bM16922e != null) {
                            interfaceC4047bM16922e.mo16857a(c4048c, state);
                        }
                    }
                    FeatureManager$installStateListener$2.this.this$0.f13706c = state;
                }
            }

            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final InterfaceC21684d invoke() {
                return new C4042a();
            }
        });
        this.f13708e = new LinkedHashMap();
    }

    /* renamed from: t */
    public static /* synthetic */ void m16886t(FeatureManager featureManager, C4053h c4053h, int i11, Integer num, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            num = null;
        }
        featureManager.m16899s(c4053h, i11, num);
    }

    /* renamed from: g */
    public final void m16887g(Task task, C4048c c4048c) {
        AbstractC4055j.m16968d(task);
        Objects.toString(c4048c.m16922e());
        InterfaceC4047b interfaceC4047bM16922e = c4048c.m16922e();
        if (interfaceC4047bM16922e != null) {
            task.addOnSuccessListener(new C4039b(interfaceC4047bM16922e, this, task, c4048c));
            task.addOnFailureListener(new C4040c(interfaceC4047bM16922e, this, task, c4048c));
            task.addOnCompleteListener(new C4041d(interfaceC4047bM16922e, this, task, c4048c));
        }
    }

    /* renamed from: h */
    public final void m16888h(C4048c c4048c) {
        Set setMo69473b = m16896p().mo69473b();
        List listM16919b = c4048c.m16919b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16919b) {
            if (!setMo69473b.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Task taskDeferredInstall = m16896p().deferredInstall(arrayList);
        Intrinsics.checkExpressionValueIsNotNull(taskDeferredInstall, "installManager.deferredInstall(features)");
        m16887g(taskDeferredInstall, c4048c);
    }

    /* renamed from: i */
    public final void m16889i(C4048c c4048c) {
        Set setMo69473b = m16896p().mo69473b();
        List listM16919b = c4048c.m16919b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16919b) {
            if (setMo69473b.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        Task taskDeferredUninstall = m16896p().deferredUninstall(arrayList);
        Intrinsics.checkExpressionValueIsNotNull(taskDeferredUninstall, "installManager.deferredUninstall(features)");
        m16887g(taskDeferredUninstall, c4048c);
    }

    /* renamed from: j */
    public final void m16890j(C4048c c4048c) {
        Set setMo69475d = m16896p().mo69475d();
        List listM16921d = c4048c.m16921d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16921d) {
            if (!setMo69475d.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Locale.forLanguageTag((String) it.next()));
        }
        Task taskDeferredLanguageInstall = m16896p().deferredLanguageInstall(arrayList2);
        Intrinsics.checkExpressionValueIsNotNull(taskDeferredLanguageInstall, "installManager.deferredLanguageInstall(languages)");
        m16887g(taskDeferredLanguageInstall, c4048c);
    }

    /* renamed from: k */
    public final void m16891k(C4048c c4048c) {
        Set setMo69475d = m16896p().mo69475d();
        List listM16921d = c4048c.m16921d();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM16921d) {
            if (setMo69475d.contains((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Locale.forLanguageTag((String) it.next()));
        }
        m16896p().deferredLanguageUninstall(arrayList2);
    }

    /* renamed from: l */
    public final void m16892l(C4048c request) {
        Intrinsics.checkParameterIsNotNull(request, "request");
        if (this.f13709f) {
            Objects.toString(request.m16919b());
            request.m16924g().m16951m();
            request.m16924g().m16958t(System.currentTimeMillis());
            if (request.m16925h()) {
                if (request.m16919b().isEmpty()) {
                    m16891k(request);
                    return;
                } else {
                    m16889i(request);
                    return;
                }
            }
            if (request.m16918a()) {
                if (request.m16919b().isEmpty()) {
                    m16890j(request);
                    return;
                } else {
                    m16888h(request);
                    return;
                }
            }
            if (request.m16919b().isEmpty()) {
                m16898r(request);
            } else {
                m16893m(request);
            }
        }
    }

    /* renamed from: m */
    public final void m16893m(C4048c c4048c) {
        Set setMo69473b = m16896p().mo69473b();
        SplitInstallRequest.C11163a c11163aM40435b = SplitInstallRequest.m40435b();
        for (String str : c4048c.m16919b()) {
            if (!setMo69473b.contains(str)) {
                c11163aM40435b.m40440b(str);
            }
        }
        SplitInstallRequest r11 = c11163aM40435b.m40441c();
        Intrinsics.checkExpressionValueIsNotNull(r11, "r");
        Objects.toString(r11.m40436a());
        Task taskStartInstall = m16896p().startInstall(r11);
        Intrinsics.checkExpressionValueIsNotNull(taskStartInstall, "installManager.startInstall(r)");
        m16887g(taskStartInstall, c4048c);
    }

    /* renamed from: n */
    public final AbstractC4046a m16894n(String command) {
        Intrinsics.checkParameterIsNotNull(command, "command");
        if (!this.f13709f) {
            return null;
        }
        Iterator it = this.f13708e.entrySet().iterator();
        if (!it.hasNext()) {
            return null;
        }
        AbstractC0272a.m854a(((Map.Entry) it.next()).getValue());
        throw null;
    }

    /* renamed from: o */
    public final AbstractC4046a m16895o(String name) {
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (this.f13709f) {
            AbstractC0272a.m854a(this.f13708e.get(name));
        }
        return null;
    }

    /* renamed from: p */
    public final InterfaceC21678a m16896p() {
        return (InterfaceC21678a) this.f13705b.getValue();
    }

    /* renamed from: q */
    public final InterfaceC21684d m16897q() {
        return (InterfaceC21684d) this.f13707d.getValue();
    }

    /* renamed from: r */
    public final void m16898r(C4048c c4048c) {
        Set setMo69475d = m16896p().mo69475d();
        SplitInstallRequest.C11163a c11163aM40435b = SplitInstallRequest.m40435b();
        for (String str : c4048c.m16921d()) {
            if (!setMo69475d.contains(str)) {
                c11163aM40435b.m40439a(Locale.forLanguageTag(str));
            }
        }
        Task taskStartInstall = m16896p().startInstall(c11163aM40435b.m40441c());
        Intrinsics.checkExpressionValueIsNotNull(taskStartInstall, "installManager.startInstall(builder.build())");
        m16887g(taskStartInstall, c4048c);
    }

    /* renamed from: s */
    public final void m16899s(C4053h c4053h, int i11, Integer num) {
        if (c4053h.m16944f() > 0) {
            return;
        }
        c4053h.m16959u(i11);
        c4053h.m16956r(System.currentTimeMillis());
        if (num != null && (c4053h.m16945g() == 0 || c4053h.m16945g() == -9999)) {
            c4053h.m16957s(num.intValue());
        }
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("splits", c4053h.m16947i()), TuplesKt.m57998to("status", AbstractC4054i.m16964c(c4053h.m16949k())), TuplesKt.m57998to("confirmation", AbstractC4054i.m16962a(c4053h.m16943e())), TuplesKt.m57998to("errorCode", AbstractC4055j.m16965a(c4053h.m16945g())), TuplesKt.m57998to("size", AbstractC4054i.m16963b(c4053h.m16946h())));
        Map mapMutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.m57998to("bytesDownloaded", String.valueOf(c4053h.m16942d())), TuplesKt.m57998to("totalBytesToDownload", String.valueOf(c4053h.m16950l())), TuplesKt.m57998to("time", String.valueOf(Math.max(c4053h.m16944f() - c4053h.m16948j(), -1L))), TuplesKt.m57998to(IpcMessageConstants.EXTRA_START_TIME, String.valueOf(c4053h.m16948j())), TuplesKt.m57998to("endTime", String.valueOf(c4053h.m16944f())), TuplesKt.m57998to("beginDownloadingTime", String.valueOf(c4053h.m16940b())), TuplesKt.m57998to("beginInstallingTime", String.valueOf(c4053h.m16941c())));
        MonitorUtil.commit("FeatureManager", "featureInstall", mapMutableMapOf, mapMutableMapOf2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapMutableMapOf);
        linkedHashMap.putAll(mapMutableMapOf2);
        TrackUtil.onCommitEvent("featureInstall", linkedHashMap);
    }

    /* renamed from: u */
    public final void m16900u(String feature, boolean z11, boolean z12) {
        Intrinsics.checkParameterIsNotNull(feature, "feature");
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("splits", feature));
        Map mapMutableMapOf2 = MapsKt.mutableMapOf(TuplesKt.m57998to("needInstall", z11 ? "1" : "0"), TuplesKt.m57998to("installed", z12 ? "1" : "0"));
        MonitorUtil.commit("FeatureManager", "featureUsage", mapMutableMapOf, mapMutableMapOf2);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mapMutableMapOf);
        linkedHashMap.putAll(mapMutableMapOf2);
        TrackUtil.onCommitEvent("featureUsage", linkedHashMap);
    }

    public /* synthetic */ FeatureManager(Context context, boolean z11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, z11);
    }
}
