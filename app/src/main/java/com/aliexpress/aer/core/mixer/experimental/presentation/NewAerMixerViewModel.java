package com.aliexpress.aer.core.mixer.experimental.presentation;

import ag.C0211c;
import ag.C0212d;
import android.os.Handler;
import android.os.Looper;
import androidx.view.AbstractC2167p0;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.PreloaderDataSource;
import com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel;
import com.aliexpress.aer.core.mixer.experimental.view.components.fusion.network.FusionNetworkServiceImpl;
import com.aliexpress.aer.core.mixer.notifications.AerMixerNotificationManager;
import com.aliexpress.aer.core.mixer.notifications.MixerNotification;
import com.aliexpress.service.app.AbstractC8160a;
import com.fusion.FusionContext;
import com.fusion.network.AbstractC8807c;
import com.fusion.network.InterfaceC8806b;
import de0.C14022b;
import ea0.C14208h;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import je0.C17496b;
import kd0.AbstractC17751j;
import kd0.C17749h;
import kd0.InterfaceC17746e;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonObject;
import kw.AbstractC18807q;
import ng.InterfaceC19460a;
import org.jetbrains.annotations.NotNull;
import p219fg.C14483b;
import p297ig.C15390b;
import p563rq.AbstractC20861f;
import p606sf.C21528c;
import ru.aliexpress.mixer.AbstractC20895a;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.InterfaceC20927e;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;
import ru.aliexpress.mixer.experimental.components.fusion.FusionMixerViewModel;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;
import s30.C21415i;
import zd0.C23396b;
import zd0.InterfaceC23395a;

/* loaded from: classes.dex */
public class NewAerMixerViewModel extends FusionMixerViewModel implements InterfaceC17746e {

    /* renamed from: J */
    public final InterfaceC18367v0 f17549J;

    /* renamed from: K */
    public final InterfaceC18367v0 f17550K;

    /* renamed from: L */
    public final C15390b f17551L;

    /* renamed from: M */
    public final Void f17552M;

    /* renamed from: N */
    public final List f17553N;

    /* renamed from: O */
    public final List f17554O;

    /* renamed from: P */
    public final C17749h f17555P;

    /* renamed from: Q */
    public boolean f17556Q;

    /* renamed from: R */
    public String f17557R;

    /* renamed from: S */
    public boolean f17558S;

    public final class CloseEventHandler implements InterfaceC23395a {

        /* renamed from: d */
        public final String f17563d;

        /* renamed from: a */
        public final String f17560a = Reflection.getOrCreateKotlinClass(CloseEventHandler.class).toString();

        /* renamed from: b */
        public final String f17561b = "mixer.close";

        /* renamed from: c */
        public final KClass f17562c = Reflection.getOrCreateKotlinClass(Object.class);

        /* renamed from: e */
        public final Handler f17564e = new Handler(Looper.getMainLooper());

        public CloseEventHandler() {
        }

        /* renamed from: d */
        public static final void m20572d(NewAerMixerViewModel newAerMixerViewModel, String str) {
            AbstractC18431j.m59116d(AbstractC2167p0.m10401a(newAerMixerViewModel), null, null, new NewAerMixerViewModel$CloseEventHandler$onEvent$1$1(str, newAerMixerViewModel, null), 3, null);
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: a */
        public KClass mo698a() {
            return this.f17562c;
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: b */
        public String mo699b() {
            return this.f17563d;
        }

        @Override // zd0.InterfaceC23395a
        public String getId() {
            return this.f17560a;
        }

        @Override // zd0.InterfaceC23395a
        public String getKey() {
            return this.f17561b;
        }

        @Override // zd0.InterfaceC23395a
        public void onEvent(@NotNull Object params) {
            Intrinsics.checkNotNullParameter(params, "params");
            final String strM60513h = params instanceof JsonObject ? AbstractC18807q.m60513h(((JsonObject) params).get("what")) : params instanceof JSONObject ? ((JSONObject) params).getString("what") : null;
            Handler handler = this.f17564e;
            final NewAerMixerViewModel newAerMixerViewModel = NewAerMixerViewModel.this;
            handler.post(new Runnable() { // from class: com.aliexpress.aer.core.mixer.experimental.presentation.d
                @Override // java.lang.Runnable
                public final void run() {
                    NewAerMixerViewModel.CloseEventHandler.m20572d(newAerMixerViewModel, strM60513h);
                }
            });
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel$a */
    public final class C4962a implements InterfaceC23395a {

        /* renamed from: a */
        public final String f17566a = Reflection.getOrCreateKotlinClass(C4962a.class).toString();

        /* renamed from: b */
        public final String f17567b = "mixer.displayError";

        /* renamed from: c */
        public final KClass f17568c = Reflection.getOrCreateKotlinClass(Object.class);

        /* renamed from: d */
        public final String f17569d;

        public C4962a() {
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: a */
        public KClass mo698a() {
            return this.f17568c;
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: b */
        public String mo699b() {
            return this.f17569d;
        }

        @Override // zd0.InterfaceC23395a
        public String getId() {
            return this.f17566a;
        }

        @Override // zd0.InterfaceC23395a
        public String getKey() {
            return this.f17567b;
        }

        @Override // zd0.InterfaceC23395a
        public void onEvent(@NotNull Object params) {
            Intrinsics.checkNotNullParameter(params, "params");
            String strM60513h = params instanceof JsonObject ? AbstractC18807q.m60513h(((JsonObject) params).get("text")) : params instanceof JSONObject ? ((JSONObject) params).getString("text") : null;
            if (strM60513h == null) {
                strM60513h = AbstractC8160a.m30717b().getString(AbstractC20861f.f61767e);
                Intrinsics.checkNotNullExpressionValue(strM60513h, "getString(...)");
            }
            NewAerMixerViewModel.this.m67118w0(strM60513h);
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel$b */
    public final class C4963b implements InterfaceC23395a {

        /* renamed from: a */
        public final String f17571a = Reflection.getOrCreateKotlinClass(C4963b.class).toString();

        /* renamed from: b */
        public final String f17572b = "mixer.reloadTemplate";

        /* renamed from: c */
        public final KClass f17573c = Reflection.getOrCreateKotlinClass(Object.class);

        /* renamed from: d */
        public final String f17574d;

        public C4963b() {
            this.f17574d = NewAerMixerViewModel.this.m67121z0().m74048b();
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: a */
        public KClass mo698a() {
            return this.f17573c;
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: b */
        public String mo699b() {
            return this.f17574d;
        }

        @Override // zd0.InterfaceC23395a
        public String getId() {
            return this.f17571a;
        }

        @Override // zd0.InterfaceC23395a
        public String getKey() {
            return this.f17572b;
        }

        @Override // zd0.InterfaceC23395a
        public void onEvent(@NotNull Object params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (!(params instanceof JsonObject)) {
                NewMixerViewModel.m67060Q0(NewAerMixerViewModel.this, false, null, null, null, null, null, false, 127, null);
                return;
            }
            JsonObject jsonObject = (JsonObject) params;
            JsonElement jsonElement = (JsonElement) jsonObject.get("isPullToRefresh");
            boolean zM60508c = jsonElement != null ? AbstractC18807q.m60508c(jsonElement) : false;
            JsonElement jsonElement2 = (JsonElement) jsonObject.get("useOnReturnPolicyOptimization");
            if (!(jsonElement2 != null ? AbstractC18807q.m60508c(jsonElement2) : false) || NewAerMixerViewModel.this.f17556Q) {
                NewMixerViewModel.m67060Q0(NewAerMixerViewModel.this, false, null, null, null, null, null, zM60508c, 63, null);
            } else {
                C23396b.m74045g(NewAerMixerViewModel.this.m67121z0(), "mixer.setReloadOnReturnPolicy", "screen", null, 4, null);
            }
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel$c */
    /* loaded from: classes4.dex */
    public final class C4964c implements InterfaceC23395a {

        /* renamed from: a */
        public final String f17576a = Reflection.getOrCreateKotlinClass(C4964c.class).toString();

        /* renamed from: b */
        public final String f17577b = "mixer.setReloadOnReturnPolicy";

        /* renamed from: c */
        public final KClass f17578c = Reflection.getOrCreateKotlinClass(Object.class);

        /* renamed from: d */
        public final String f17579d;

        public C4964c() {
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: a */
        public KClass mo698a() {
            return this.f17578c;
        }

        @Override // zd0.InterfaceC23395a
        /* renamed from: b */
        public String mo699b() {
            return this.f17579d;
        }

        @Override // zd0.InterfaceC23395a
        public String getId() {
            return this.f17576a;
        }

        @Override // zd0.InterfaceC23395a
        public String getKey() {
            return this.f17577b;
        }

        @Override // zd0.InterfaceC23395a
        public void onEvent(@NotNull Object params) {
            Intrinsics.checkNotNullParameter(params, "params");
            NewAerMixerViewModel.this.m20567x1(params instanceof String ? (String) params : params instanceof JsonElement ? AbstractC18807q.m60513h(params) : null);
        }
    }

    public NewAerMixerViewModel() {
        this(null, null, null, 7, null);
    }

    /* renamed from: t1 */
    public static final Unit m20552t1(NewAerMixerViewModel newAerMixerViewModel, MixerNotification.ReloadTemplateNotification it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getMixerId(), newAerMixerViewModel.m67121z0().m74048b())) {
            newAerMixerViewModel.f17558S = true;
        }
        return Unit.INSTANCE;
    }

    /* renamed from: u1 */
    public static final Unit m20553u1(NewAerMixerViewModel newAerMixerViewModel, MixerNotification.ForceReloadScreenNotification it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getMixerId(), newAerMixerViewModel.m67121z0().m74048b())) {
            NewMixerViewModel.m67060Q0(newAerMixerViewModel, false, null, null, null, null, null, false, 127, null);
        }
        return Unit.INSTANCE;
    }

    /* renamed from: v1 */
    public static final Unit m20554v1(NewAerMixerViewModel newAerMixerViewModel, MixerNotification.WebViewMixerEvent it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.getMixerId(), newAerMixerViewModel.m67121z0().m74048b())) {
            newAerMixerViewModel.m67121z0().m74051f(it.getEventName(), it.getParams(), it.getMixerId());
        }
        return Unit.INSTANCE;
    }

    @Override // ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel
    /* renamed from: B0 */
    public C14208h mo20555B0() {
        return C21528c.f63788a.m69079a();
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.FusionMixerViewModel, yd0.AbstractC23200a, androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        Iterator it = this.f17553N.iterator();
        while (it.hasNext()) {
            m67121z0().m74053j((InterfaceC23395a) it.next());
        }
        Iterator it2 = this.f17554O.iterator();
        while (it2.hasNext()) {
            ((InterfaceC19460a) it2.next()).cancel();
        }
    }

    @Override // kd0.InterfaceC17746e
    /* renamed from: c */
    public final C17749h mo20556c() {
        return this.f17555P;
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.FusionMixerViewModel
    /* renamed from: e1 */
    public /* bridge */ /* synthetic */ InterfaceC8806b mo20557e1() {
        return (InterfaceC8806b) m20562p1();
    }

    @Override // ru.aliexpress.mixer.experimental.components.fusion.FusionMixerViewModel
    /* renamed from: f1 */
    public void mo20558f1(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        C14483b.f42840a.m50985e(path);
    }

    @Override // kd0.InterfaceC17746e
    public String getPageName() {
        C20900a c20900aM67086C0 = m67086C0();
        MixerRequestMeta mixerRequestMeta = new MixerRequestMeta();
        c20900aM67086C0.m66899d(mixerRequestMeta, CollectionsKt.emptyList());
        return StringsKt.removePrefix(mixerRequestMeta.m66885k(), (CharSequence) "/");
    }

    /* renamed from: m1 */
    public final InterfaceC18367v0 m20559m1() {
        return this.f17549J;
    }

    /* renamed from: n1 */
    public final InterfaceC18367v0 m20560n1() {
        return this.f17550K;
    }

    /* renamed from: o1 */
    public final boolean m20561o1() {
        return this.f17558S;
    }

    /* renamed from: p1 */
    public Void m20562p1() {
        return this.f17552M;
    }

    /* renamed from: q1 */
    public final String m20563q1() {
        return this.f17557R;
    }

    /* renamed from: r1 */
    public final C15390b m20564r1() {
        return this.f17551L;
    }

    /* renamed from: s1 */
    public final void m20565s1() {
        AerMixerNotificationManager aerMixerNotificationManager = AerMixerNotificationManager.f17877a;
        this.f17554O.addAll(CollectionsKt.listOf((Object[]) new InterfaceC19460a[]{aerMixerNotificationManager.m20951c(Reflection.getOrCreateKotlinClass(MixerNotification.ReloadTemplateNotification.class), new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.presentation.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NewAerMixerViewModel.m20552t1(this.f17581a, (MixerNotification.ReloadTemplateNotification) obj);
            }
        }), aerMixerNotificationManager.m20951c(Reflection.getOrCreateKotlinClass(MixerNotification.ForceReloadScreenNotification.class), new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.presentation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NewAerMixerViewModel.m20553u1(this.f17582a, (MixerNotification.ForceReloadScreenNotification) obj);
            }
        }), aerMixerNotificationManager.m20951c(Reflection.getOrCreateKotlinClass(MixerNotification.WebViewMixerEvent.class), new Function1() { // from class: com.aliexpress.aer.core.mixer.experimental.presentation.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NewAerMixerViewModel.m20554v1(this.f17583a, (MixerNotification.WebViewMixerEvent) obj);
            }
        })}));
    }

    /* renamed from: w1 */
    public final void m20566w1(boolean z11) {
        this.f17558S = z11;
    }

    /* renamed from: x1 */
    public final void m20567x1(String str) {
        this.f17557R = str;
    }

    /* renamed from: y1 */
    public final void m20568y1() {
        this.f17556Q = false;
        C21415i.m68740b().m68750l("template-path", "");
    }

    /* renamed from: z1 */
    public final void m20569z1() {
        this.f17556Q = true;
        C21415i c21415iM68740b = C21415i.m68740b();
        String strM67088F0 = m67088F0();
        if (strM67088F0 == null) {
            strM67088F0 = "";
        }
        c21415iM68740b.m68750l("template-path", strM67088F0);
    }

    public /* synthetic */ NewAerMixerViewModel(InterfaceC20917a interfaceC20917a, C20900a c20900a, MetaTemplateFetcher metaTemplateFetcher, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new PreloaderDataSource(new AerMixerBackendImpl(), new C14022b(AbstractC20895a.m66872a(C17496b.f50573a.m57195a()).m66871a())) : interfaceC20917a, (i11 & 2) != 0 ? new C20900a() : c20900a, (i11 & 4) != 0 ? null : metaTemplateFetcher);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewAerMixerViewModel(InterfaceC20917a dataSource, final C20900a requestInterceptor, MetaTemplateFetcher metaTemplateFetcher) {
        super(C0211c.f508a.m694a(), null, dataSource, requestInterceptor, metaTemplateFetcher, 2, null);
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        this.f17549J = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f17550K = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f17551L = new C15390b(0, 0, null, 7, null);
        List listListOf = CollectionsKt.listOf((Object[]) new InterfaceC23395a[]{new C4964c(), new C4963b(), new C4962a(), new CloseEventHandler()});
        this.f17553N = listListOf;
        this.f17554O = new ArrayList();
        this.f17555P = AbstractC17751j.m57778a(this);
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            C23396b.m74046i(m67121z0(), (InterfaceC23395a) it.next(), false, false, 6, null);
        }
        m20565s1();
        C21415i c21415iM68740b = C21415i.m68740b();
        String strM67088F0 = m67088F0();
        c21415iM68740b.m68750l("template-path", strM67088F0 == null ? "" : strM67088F0);
        m67112p0(new C4973i(this.f17555P.m57774d()));
        m67115s0(C49612.class, new InterfaceC20927e() { // from class: com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModel.2
            @Override // ru.aliexpress.mixer.experimental.InterfaceC20927e
            /* renamed from: a */
            public void mo20570a(FusionContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                C0212d.f510a.m695a(context.mo32416g(), context.mo32415f());
                FusionNetworkServiceImpl fusionNetworkServiceImpl = new FusionNetworkServiceImpl(requestInterceptor, context.mo32424p());
                AbstractC8807c.m33108a(context, fusionNetworkServiceImpl);
                context.mo32427s(new NewAerMixerViewModel$2$applyExtension$1(fusionNetworkServiceImpl));
            }
        });
    }
}
