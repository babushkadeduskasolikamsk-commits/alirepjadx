package ru.aliexpress.mixer.experimental;

import com.alibaba.wireless.security.SecExceptionCode;
import ee0.AbstractC14227b;
import fe0.C14475b;
import ie0.C15383b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import ru.aliexpress.mixer.experimental.data.dataSources.response.LayoutResponse;
import ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* loaded from: classes3.dex */
public final class MetaTemplateFetcher {

    /* renamed from: a */
    public final InterfaceC20917a f61980a;

    /* renamed from: b */
    public final C20900a f61981b;

    /* renamed from: c */
    public final C15383b f61982c;

    /* renamed from: d */
    public final InterfaceC18448n0 f61983d;

    /* renamed from: e */
    public InterfaceC18512v1 f61984e;

    /* renamed from: f */
    public C14475b f61985f;

    /* renamed from: g */
    public List f61986g;

    /* renamed from: h */
    public MixerResponseBody f61987h;

    public MetaTemplateFetcher(InterfaceC20917a dataSource, C20900a requestInterceptor, C15383b widgetsPreRenderersRegistry) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        Intrinsics.checkNotNullParameter(widgetsPreRenderersRegistry, "widgetsPreRenderersRegistry");
        this.f61980a = dataSource;
        this.f61981b = requestInterceptor;
        this.f61982c = widgetsPreRenderersRegistry;
        this.f61983d = AbstractC18452o0.m59181b();
        this.f61984e = m66919m();
    }

    /* renamed from: i */
    public static /* synthetic */ MixerRequestMeta m66914i(MetaTemplateFetcher metaTemplateFetcher, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return metaTemplateFetcher.m66915h(list);
    }

    /* renamed from: h */
    public final MixerRequestMeta m66915h(List list) {
        MixerRequestMeta mixerRequestMeta = new MixerRequestMeta();
        this.f61981b.m66899d(mixerRequestMeta, list);
        mixerRequestMeta.m66875a(AbstractC20915d.m66984a().m66894c(), AbstractC20915d.m66984a().m66895d());
        return mixerRequestMeta;
    }

    /* renamed from: j */
    public final void m66916j() {
        AbstractC18452o0.m59184e(this.f61983d, null, 1, null);
    }

    /* renamed from: k */
    public final MixerResponseBody m66917k(MixerResponseBody mixerResponseBody) {
        List widgetInstances = mixerResponseBody.getLayout().getWidgetInstances();
        ArrayList arrayList = new ArrayList();
        Iterator it = widgetInstances.iterator();
        while (it.hasNext()) {
            WidgetResponse widgetResponseM67056b = AbstractC20929g.m67056b((WidgetResponse) it.next());
            if (widgetResponseM67056b != null) {
                arrayList.add(widgetResponseM67056b);
            }
        }
        return MixerResponseBody.m66986c(mixerResponseBody, null, LayoutResponse.m67006c(mixerResponseBody.getLayout(), 0, null, 0, arrayList, null, 23, null), null, null, null, null, null, SecExceptionCode.SEC_ERROR_INIT_PARSE_USER_CONFIG_ERROR, null);
    }

    /* renamed from: l */
    public final MixerResponseBody m66918l() {
        return this.f61987h;
    }

    /* renamed from: m */
    public final InterfaceC18512v1 m66919m() {
        return AbstractC18431j.m59116d(this.f61983d, null, null, new MetaTemplateFetcher$loadJob$1(this, null), 3, null);
    }

    /* renamed from: n */
    public final void m66920n(C14475b loaded) {
        LayoutResponse layout;
        C14475b layoutMesh;
        Intrinsics.checkNotNullParameter(loaded, "loaded");
        MixerResponseBody mixerResponseBody = this.f61987h;
        if (mixerResponseBody == null || (layout = mixerResponseBody.getLayout()) == null || (layoutMesh = layout.getLayoutMesh()) == null || layoutMesh.m50958a() != loaded.m50958a() || layoutMesh.m50959b() == loaded.m50959b() || Intrinsics.areEqual(this.f61985f, loaded)) {
            return;
        }
        this.f61985f = loaded;
        m66923q();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m66921o(ie0.InterfaceC15382a r8, java.lang.String r9, java.lang.String r10, kotlin.coroutines.Continuation r11) {
        /*
            r7 = this;
            boolean r0 = r11 instanceof ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidget$1
            if (r0 == 0) goto L13
            r0 = r11
            ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidget$1 r0 = (ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidget$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidget$1 r0 = new ru.aliexpress.mixer.experimental.MetaTemplateFetcher$prepareWidget$1
            r0.<init>(r7, r11)
        L18:
            java.lang.Object r11 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            java.lang.Object r8 = r0.L$0
            r10 = r8
            java.lang.String r10 = (java.lang.String) r10
            kotlin.ResultKt.throwOnFailure(r11)     // Catch: java.lang.Throwable -> L2e
            return r11
        L2e:
            r0 = move-exception
            r8 = r0
            r3 = r8
            goto L49
        L32:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3a:
            kotlin.ResultKt.throwOnFailure(r11)
            r0.L$0 = r10     // Catch: java.lang.Throwable -> L2e
            r0.label = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r8 = r8.mo53426b(r9, r0)     // Catch: java.lang.Throwable -> L2e
            if (r8 != r1) goto L48
            return r1
        L48:
            return r8
        L49:
            ea0.h r0 = ru.aliexpress.mixer.AbstractC20896b.m66873a()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "Meta widget "
            r8.append(r9)
            r8.append(r10)
            java.lang.String r9 = " has failed to prepare"
            r8.append(r9)
            java.lang.String r1 = r8.toString()
            r5 = 10
            r6 = 0
            r2 = 0
            r4 = 0
            ea0.C14208h.m50248g(r0, r1, r2, r3, r4, r5, r6)
            r8 = 0
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.MetaTemplateFetcher.m66921o(ie0.a, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: p */
    public final Object m66922p(LayoutResponse layoutResponse, Continuation continuation) {
        List listEmptyList;
        WidgetResponse widgetResponseM67013h = layoutResponse.m67013h();
        if (widgetResponseM67013h == null || (listEmptyList = AbstractC14227b.m50289a(widgetResponseM67013h)) == null) {
            listEmptyList = CollectionsKt.emptyList();
        }
        return AbstractC18452o0.m59185f(new MetaTemplateFetcher$prepareWidgets$2(listEmptyList, this, null), continuation);
    }

    /* renamed from: q */
    public final void m66923q() {
        this.f61987h = null;
        this.f61986g = null;
        this.f61984e = m66919m();
    }

    public /* synthetic */ MetaTemplateFetcher(InterfaceC20917a interfaceC20917a, C20900a c20900a, C15383b c15383b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC20917a, (i11 & 2) != 0 ? new C20900a() : c20900a, (i11 & 4) != 0 ? NewMixerViewModel.f62088F.m67122a() : c15383b);
    }
}
