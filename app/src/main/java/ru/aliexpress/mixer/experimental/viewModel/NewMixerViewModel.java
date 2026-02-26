package ru.aliexpress.mixer.experimental.viewModel;

import ae0.C0203a;
import ae0.C0204b;
import com.fusion.FusionContext;
import ea0.C14207g;
import ea0.C14208h;
import fe0.C14475b;
import fe0.InterfaceC14474a;
import ge0.AbstractC14822d;
import ge0.C14821c;
import ge0.C14823e;
import he0.C15110a;
import he0.C15111b;
import ie0.C15383b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import ke0.C17757b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import kotlinx.serialization.json.JsonElement;
import ne0.C19436e;
import ne0.C19441j;
import ne0.C19442k;
import ne0.C19443l;
import ne0.InterfaceC19448q;
import ne0.InterfaceC19449r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ru.aliexpress.mixer.AbstractC20896b;
import ru.aliexpress.mixer.C20898d;
import ru.aliexpress.mixer.C20901e;
import ru.aliexpress.mixer.InterfaceC20897c;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.data.MixerRequestMeta;
import ru.aliexpress.mixer.experimental.InterfaceC20927e;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.LifecycleState;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;
import ru.aliexpress.mixer.experimental.data.dataSources.C20919c;
import ru.aliexpress.mixer.experimental.data.dataSources.FusionNetworkException;
import ru.aliexpress.mixer.experimental.data.dataSources.InterfaceC20917a;
import ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody;
import yd0.AbstractC23200a;
import zd0.C23396b;

/* loaded from: classes3.dex */
public abstract class NewMixerViewModel extends AbstractC23200a implements InterfaceC19449r {

    /* renamed from: F */
    public static final C20934a f62088F = new C20934a(null);

    /* renamed from: G */
    public static final C15383b f62089G = new C15383b();

    /* renamed from: A */
    public C14475b f62090A;

    /* renamed from: B */
    public String f62091B;

    /* renamed from: C */
    public AbstractC14822d f62092C;

    /* renamed from: D */
    public final C19442k f62093D;

    /* renamed from: E */
    public final C19436e f62094E;

    /* renamed from: e */
    public final InterfaceC20917a f62095e;

    /* renamed from: f */
    public final C19443l f62096f;

    /* renamed from: g */
    public final C15383b f62097g;

    /* renamed from: h */
    public final C20900a f62098h;

    /* renamed from: i */
    public final MetaTemplateFetcher f62099i;

    /* renamed from: j */
    public final C20898d f62100j;

    /* renamed from: k */
    public final C20901e f62101k;

    /* renamed from: l */
    public final List f62102l;

    /* renamed from: m */
    public final List f62103m;

    /* renamed from: n */
    public InterfaceC20935b f62104n;

    /* renamed from: o */
    public final C14208h f62105o;

    /* renamed from: p */
    public final Map f62106p;

    /* renamed from: q */
    public final C0204b f62107q;

    /* renamed from: r */
    public WidgetControllersManager f62108r;

    /* renamed from: s */
    public final String f62109s;

    /* renamed from: t */
    public final String f62110t;

    /* renamed from: u */
    public final C23396b f62111u;

    /* renamed from: v */
    public List f62112v;

    /* renamed from: w */
    public boolean f62113w;

    /* renamed from: x */
    public final InterfaceC18367v0 f62114x;

    /* renamed from: y */
    public final InterfaceC18369w0 f62115y;

    /* renamed from: z */
    public InterfaceC18512v1 f62116z;

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$a */
    public static final class C20934a {
        public /* synthetic */ C20934a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C15383b m67122a() {
            return NewMixerViewModel.f62089G;
        }

        public C20934a() {
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$b */
    /* loaded from: classes6.dex */
    public interface InterfaceC20935b {

        /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$b$c */
        public static final class c implements InterfaceC20935b {

            /* renamed from: a */
            public final C20919c f62120a;

            public c(C20919c response) {
                Intrinsics.checkNotNullParameter(response, "response");
                this.f62120a = response;
            }

            /* renamed from: a */
            public final C20919c m67126a() {
                return this.f62120a;
            }
        }

        /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$b$b */
        public static final class b implements InterfaceC20935b {

            /* renamed from: a */
            public final MixerResponseBody f62119a;

            public b(MixerResponseBody mixerResponseBody) {
                this.f62119a = mixerResponseBody;
            }

            /* renamed from: a */
            public final MixerResponseBody m67125a() {
                return this.f62119a;
            }

            public /* synthetic */ b(MixerResponseBody mixerResponseBody, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : mixerResponseBody);
            }
        }

        /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$b$a */
        public static final class a implements InterfaceC20935b {

            /* renamed from: a */
            public final Integer f62117a;

            /* renamed from: b */
            public final String f62118b;

            public a(Integer num, String str) {
                this.f62117a = num;
                this.f62118b = str;
            }

            /* renamed from: a */
            public final String m67123a() {
                return this.f62118b;
            }

            /* renamed from: b */
            public final Integer m67124b() {
                return this.f62117a;
            }

            public /* synthetic */ a(Integer num, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
                this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str);
            }
        }
    }

    /* renamed from: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$c */
    /* loaded from: classes6.dex */
    public /* synthetic */ class C20936c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f62121a;

        static {
            int[] iArr = new int[MixerRequestMeta.ErrorPolicy.values().length];
            try {
                iArr[MixerRequestMeta.ErrorPolicy.IGNORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MixerRequestMeta.ErrorPolicy.IGNORE_CANCELLATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f62121a = iArr;
        }
    }

    public NewMixerViewModel(InterfaceC20917a dataSource, C19443l sharedStatesHolder, C15383b widgetsPreRenderersRegistry, C20900a requestInterceptor, MetaTemplateFetcher metaTemplateFetcher) {
        Intrinsics.checkNotNullParameter(dataSource, "dataSource");
        Intrinsics.checkNotNullParameter(sharedStatesHolder, "sharedStatesHolder");
        Intrinsics.checkNotNullParameter(widgetsPreRenderersRegistry, "widgetsPreRenderersRegistry");
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        this.f62095e = dataSource;
        this.f62096f = sharedStatesHolder;
        this.f62097g = widgetsPreRenderersRegistry;
        this.f62098h = requestInterceptor;
        this.f62099i = metaTemplateFetcher;
        C20898d c20898d = new C20898d(new InterfaceC20897c[0]);
        this.f62100j = c20898d;
        this.f62101k = new C20901e(c20898d);
        this.f62102l = new ArrayList();
        this.f62103m = new ArrayList();
        this.f62104n = new InterfaceC20935b.b(null, 1, 0 == true ? 1 : 0);
        this.f62105o = AbstractC20896b.m66873a();
        this.f62106p = new LinkedHashMap();
        this.f62107q = new C0204b(new Function1<C0203a, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$templateStorage$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C0203a c0203a) {
                invoke2(c0203a);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable C0203a c0203a) {
                this.this$0.m67111d1(c0203a);
            }
        });
        this.f62108r = new WidgetControllersManager(this);
        UUID uuidRandomUUID = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID()");
        String string = uuidRandomUUID.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.f62109s = string;
        String strM62350b = C19441j.m62350b(string);
        this.f62110t = strM62350b;
        this.f62111u = new C23396b(string);
        this.f62112v = CollectionsKt.emptyList();
        this.f62114x = AbstractC18290b1.m58764b(1, 0, null, 6, null);
        this.f62115y = AbstractC18311i1.m58842a(Boolean.FALSE);
        C19442k c19442k = new C19442k();
        this.f62093D = c19442k;
        this.f62094E = new C19436e(strM62350b, sharedStatesHolder, 0 == true ? 1 : 0);
        sharedStatesHolder.m62357b(strM62350b, c19442k);
    }

    /* renamed from: Q0 */
    public static /* synthetic */ void m67060Q0(NewMixerViewModel newMixerViewModel, boolean z11, List list, Function1 function1, Function0 function0, Function0 function02, Function1 function12, boolean z12, int i11, Object obj) {
        boolean z13;
        Function1 function13;
        Function0 function03;
        Function0 function04;
        List list2;
        Function1 function14;
        NewMixerViewModel newMixerViewModel2;
        boolean z14;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reloadTemplate");
        }
        if ((i11 & 1) != 0) {
            z11 = true;
        }
        if ((i11 & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i11 & 4) != 0) {
            function1 = new Function1<MixerRequestMeta, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$reloadTemplate$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull MixerRequestMeta it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MixerRequestMeta mixerRequestMeta) {
                    invoke2(mixerRequestMeta);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i11 & 8) != 0) {
            function0 = null;
        }
        if ((i11 & 16) != 0) {
            function02 = new Function0<Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$reloadTemplate$2
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i11 & 32) != 0) {
            function12 = new Function1<Exception, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$reloadTemplate$3
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull Exception it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    invoke2(exc);
                    return Unit.INSTANCE;
                }
            };
        }
        if ((i11 & 64) != 0) {
            z13 = false;
            function04 = function02;
            function13 = function12;
            function14 = function1;
            function03 = function0;
            z14 = z11;
            list2 = list;
            newMixerViewModel2 = newMixerViewModel;
        } else {
            z13 = z12;
            function13 = function12;
            function03 = function0;
            function04 = function02;
            list2 = list;
            function14 = function1;
            newMixerViewModel2 = newMixerViewModel;
            z14 = z11;
        }
        newMixerViewModel2.m67098P0(z14, list2, function14, function03, function04, function13, z13);
    }

    /* renamed from: W0 */
    public static /* synthetic */ boolean m67065W0(NewMixerViewModel newMixerViewModel, MixerRequestMeta.LoadingPolicy loadingPolicy, boolean z11, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: shouldShowLoading");
        }
        if ((i11 & 2) != 0) {
            z11 = false;
        }
        return newMixerViewModel.m67104V0(loadingPolicy, z11);
    }

    /* renamed from: v0 */
    public static /* synthetic */ MixerRequestMeta m67084v0(NewMixerViewModel newMixerViewModel, List list, int i11, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createTemplateRequestMeta");
        }
        if ((i11 & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return newMixerViewModel.m67117u0(list);
    }

    /* renamed from: A0 */
    public final C19436e m67085A0() {
        return this.f62094E;
    }

    /* renamed from: B0 */
    public abstract C14208h mo20555B0();

    /* renamed from: C0 */
    public final C20900a m67086C0() {
        return this.f62098h;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: E0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m67087E0(ru.aliexpress.mixer.data.MixerRequestMeta r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$getResponse$1
            if (r0 == 0) goto L13
            r0 = r6
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$getResponse$1 r0 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$getResponse$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$getResponse$1 r0 = new ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$getResponse$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r5 = r0.L$1
            ru.aliexpress.mixer.data.MixerRequestMeta r5 = (ru.aliexpress.mixer.data.MixerRequestMeta) r5
            java.lang.Object r0 = r0.L$0
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r0 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel) r0
            kotlin.ResultKt.throwOnFailure(r6)     // Catch: java.lang.Throwable -> L31
            goto L55
        L31:
            r6 = move-exception
            goto L5e
        L33:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3b:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L5c
            ru.aliexpress.mixer.e r6 = r4.f62101k     // Catch: java.lang.Throwable -> L5c
            r6.m66905f(r5)     // Catch: java.lang.Throwable -> L5c
            ru.aliexpress.mixer.experimental.data.dataSources.a r6 = r4.f62095e     // Catch: java.lang.Throwable -> L5c
            r0.L$0 = r4     // Catch: java.lang.Throwable -> L5c
            r0.L$1 = r5     // Catch: java.lang.Throwable -> L5c
            r0.label = r3     // Catch: java.lang.Throwable -> L5c
            java.lang.Object r6 = r6.mo20538a(r5, r0)     // Catch: java.lang.Throwable -> L5c
            if (r6 != r1) goto L54
            return r1
        L54:
            r0 = r4
        L55:
            ru.aliexpress.mixer.experimental.data.dataSources.c r6 = (ru.aliexpress.mixer.experimental.data.dataSources.C20919c) r6     // Catch: java.lang.Throwable -> L31
            java.lang.Object r6 = kotlin.Result.m74317constructorimpl(r6)     // Catch: java.lang.Throwable -> L31
            goto L68
        L5c:
            r6 = move-exception
            r0 = r4
        L5e:
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
            java.lang.Object r6 = kotlin.Result.m74317constructorimpl(r6)
        L68:
            boolean r1 = kotlin.Result.m74324isSuccessimpl(r6)
            r2 = 0
            if (r1 == 0) goto L83
            r1 = r6
            ru.aliexpress.mixer.experimental.data.dataSources.c r1 = (ru.aliexpress.mixer.experimental.data.dataSources.C20919c) r1
            ru.aliexpress.mixer.e r3 = r0.f62101k
            ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody r1 = r1.m66998a()
            ru.aliexpress.mixer.experimental.data.dataSources.response.LayoutResponse r1 = r1.getLayout()
            fe0.b r1 = r1.getLayoutMesh()
            r3.m66904e(r5, r1, r2)
        L83:
            java.lang.Throwable r1 = kotlin.Result.m74320exceptionOrNullimpl(r6)
            if (r1 == 0) goto L92
            ru.aliexpress.mixer.e r0 = r0.f62101k
            java.lang.String r1 = r1.getMessage()
            r0.m66904e(r5, r2, r1)
        L92:
            kotlin.ResultKt.throwOnFailure(r6)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel.m67087E0(ru.aliexpress.mixer.data.MixerRequestMeta, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: F0 */
    public final String m67088F0() {
        return this.f62091B;
    }

    /* renamed from: G0 */
    public final InterfaceC20930h m67089G0(InterfaceC20933k key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f62108r.mo62370a(key);
    }

    /* renamed from: H0 */
    public final void m67090H0(List list, AbstractC14822d abstractC14822d) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Function1) it.next()).invoke(abstractC14822d);
        }
    }

    /* renamed from: I0 */
    public final List m67091I0() {
        return this.f62108r.m67150u();
    }

    @Override // ne0.InterfaceC19449r
    /* renamed from: J */
    public void mo62386J(String callee, InterfaceC19448q target) {
        String strMo50957b;
        InterfaceC14474a interfaceC14474aM666d;
        Intrinsics.checkNotNullParameter(callee, "callee");
        Intrinsics.checkNotNullParameter(target, "target");
        if (target instanceof InterfaceC19448q.a) {
            strMo50957b = ((InterfaceC19448q.a) target).m62379f();
        } else if (target instanceof InterfaceC19448q.b) {
            C0203a c0203aM669a = this.f62107q.m669a();
            strMo50957b = (c0203aM669a == null || (interfaceC14474aM666d = c0203aM669a.m666d(((InterfaceC19448q.b) target).m62385f())) == null) ? null : interfaceC14474aM666d.mo50957b();
        } else {
            if (!(target instanceof InterfaceC19448q.c)) {
                throw new NoWhenBranchMatchedException();
            }
            strMo50957b = callee;
        }
        if (strMo50957b != null) {
            AbstractC18431j.m59116d(m73522R(), null, null, new NewMixerViewModel$reloadWidget$1(this, strMo50957b, null), 3, null);
            return;
        }
        C14208h.m50248g(mo20555B0(), "Widget " + target + " is not found", null, null, null, 14, null);
    }

    /* renamed from: J0 */
    public final void m67092J0(MixerRequestMeta mixerRequestMeta) {
        if (this.f62116z != null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (this.f62108r.m67147r() != LifecycleState.Initial) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f62108r.m67151v(LifecycleState.Created);
        this.f62101k.m66902c();
        this.f62116z = AbstractC18431j.m59116d(m73522R(), null, null, new NewMixerViewModel$loadTemplate$1(this, mixerRequestMeta, null), 3, null);
    }

    /* renamed from: K0 */
    public final void m67093K0() {
        if (this.f62108r.m67147r() == LifecycleState.Destroyed) {
            throw new IllegalArgumentException("ViewModel is already destroyed");
        }
        if (!this.f62108r.m67147r().isAtLeast(LifecycleState.Created)) {
            throw new IllegalArgumentException("Loading must be started first");
        }
        this.f62108r.m67151v(LifecycleState.Started);
    }

    /* renamed from: L0 */
    public final void m67094L0() {
        LifecycleState lifecycleStateM67147r = this.f62108r.m67147r();
        LifecycleState lifecycleState = LifecycleState.Created;
        if (!lifecycleStateM67147r.isAtLeast(lifecycleState)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this.f62108r.m67151v(lifecycleState);
    }

    /* renamed from: M0 */
    public final AbstractC14822d m67095M0() {
        InterfaceC20935b interfaceC20935b = this.f62104n;
        if (interfaceC20935b instanceof InterfaceC20935b.a) {
            Iterator it = this.f62103m.iterator();
            while (it.hasNext()) {
                InterfaceC20935b.a aVar = (InterfaceC20935b.a) interfaceC20935b;
                ((InterfaceC20943a) it.next()).mo15932f(aVar.m67124b(), aVar.m67123a());
            }
        } else if (interfaceC20935b instanceof InterfaceC20935b.b) {
            InterfaceC20935b.b bVar = (InterfaceC20935b.b) interfaceC20935b;
            if (bVar.m67125a() != null) {
                Iterator it2 = this.f62103m.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC20943a) it2.next()).mo15929c(bVar.m67125a());
                }
            }
        } else if (interfaceC20935b instanceof InterfaceC20935b.c) {
            Iterator it3 = this.f62103m.iterator();
            while (it3.hasNext()) {
                ((InterfaceC20943a) it3.next()).mo15928b(((InterfaceC20935b.c) interfaceC20935b).m67126a());
            }
        }
        AbstractC14822d abstractC14822d = this.f62092C;
        if (abstractC14822d == null) {
            return null;
        }
        this.f62092C = null;
        return abstractC14822d;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: N0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m67096N0(ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$prepareMetaResponseToRender$1
            if (r0 == 0) goto L14
            r0 = r10
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$prepareMetaResponseToRender$1 r0 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$prepareMetaResponseToRender$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r7 = r0
            goto L1a
        L14:
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$prepareMetaResponseToRender$1 r0 = new ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$prepareMetaResponseToRender$1
            r0.<init>(r8, r10)
            goto L12
        L1a:
            java.lang.Object r10 = r7.result
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 1
            if (r1 == 0) goto L3b
            if (r1 != r2) goto L33
            java.lang.Object r9 = r7.L$0
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r9 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L2f
            goto L66
        L2f:
            r0 = move-exception
            r10 = r0
        L31:
            r3 = r10
            goto L58
        L33:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3b:
            kotlin.ResultKt.throwOnFailure(r10)
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Exception -> L54
            r4.<init>()     // Catch: java.lang.Exception -> L54
            java.lang.String r6 = "meta"
            r7.L$0 = r8     // Catch: java.lang.Exception -> L54
            r7.label = r2     // Catch: java.lang.Exception -> L54
            r3 = 0
            r5 = 0
            r1 = r8
            r2 = r9
            java.lang.Object r9 = r1.m67097O0(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L54
            if (r9 != r0) goto L66
            return r0
        L54:
            r0 = move-exception
            r10 = r0
            r9 = r8
            goto L31
        L58:
            ea0.h r0 = r9.mo20555B0()
            r5 = 10
            r6 = 0
            java.lang.String r1 = "Meta template has failed to load"
            r2 = 0
            r4 = 0
            ea0.C14208h.m50248g(r0, r1, r2, r3, r4, r5, r6)
        L66:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel.m67096N0(ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m67097O0(ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody r7, java.util.Map r8, final java.util.List r9, boolean r10, java.lang.String r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel.m67097O0(ru.aliexpress.mixer.experimental.data.dataSources.MixerResponseBody, java.util.Map, java.util.List, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: P0 */
    public final void m67098P0(boolean z11, List interceptorKeys, Function1 configure, Function0 function0, Function0 onReloadingSuccess, Function1 onReloadingError, boolean z12) {
        Intrinsics.checkNotNullParameter(interceptorKeys, "interceptorKeys");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(onReloadingSuccess, "onReloadingSuccess");
        Intrinsics.checkNotNullParameter(onReloadingError, "onReloadingError");
        InterfaceC18512v1 interfaceC18512v1 = this.f62116z;
        if (interfaceC18512v1 == null || interfaceC18512v1.mo58265h()) {
            MixerRequestMeta mixerRequestMetaM67117u0 = m67117u0(interceptorKeys);
            mixerRequestMetaM67117u0.m66888n(MixerRequestMeta.CachePolicy.IGNORE_CACHE);
            configure.invoke(mixerRequestMetaM67117u0);
            this.f62101k.m66902c();
            InterfaceC18512v1 interfaceC18512v12 = this.f62116z;
            if (interfaceC18512v12 != null) {
                InterfaceC18512v1.a.m59396a(interfaceC18512v12, null, 1, null);
            }
            this.f62116z = AbstractC18431j.m59116d(m73522R(), null, null, new NewMixerViewModel$reloadTemplate$4(this, mixerRequestMetaM67117u0, z12, function0, z11, onReloadingSuccess, onReloadingError, null), 3, null);
        }
    }

    /* renamed from: R0 */
    public final void m67099R0(InterfaceC20943a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f62103m.remove(observer);
    }

    @Override // yd0.AbstractC23200a
    /* renamed from: S */
    public void mo67100S() {
        super.mo67100S();
        this.f62096f.m62358c(this.f62110t);
        InterfaceC18512v1 interfaceC18512v1 = this.f62116z;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f62116z = null;
        this.f62108r.m67151v(LifecycleState.Destroyed);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068 A[Catch: Exception -> 0x0032, TryCatch #1 {Exception -> 0x0032, blocks: (B:12:0x002e, B:24:0x0056, B:26:0x0068, B:28:0x006b, B:30:0x0074, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0086, B:40:0x008c), top: B:49:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006b A[Catch: Exception -> 0x0032, TryCatch #1 {Exception -> 0x0032, blocks: (B:12:0x002e, B:24:0x0056, B:26:0x0068, B:28:0x006b, B:30:0x0074, B:32:0x007a, B:34:0x007e, B:36:0x0083, B:38:0x0086, B:40:0x008c), top: B:49:0x002e }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: S0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m67101S0(ru.aliexpress.mixer.data.MixerRequestMeta r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$renderAndUpdateWidget$1
            if (r0 == 0) goto L13
            r0 = r10
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$renderAndUpdateWidget$1 r0 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$renderAndUpdateWidget$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$renderAndUpdateWidget$1 r0 = new ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$renderAndUpdateWidget$1
            r0.<init>(r7, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3e
            if (r2 != r3) goto L36
            java.lang.Object r8 = r0.L$1
            r9 = r8
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r8 = r0.L$0
            ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel r8 = (ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel) r8
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L32
            goto L56
        L32:
            r0 = move-exception
            r10 = r0
        L34:
            r3 = r10
            goto L9b
        L36:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L3e:
            kotlin.ResultKt.throwOnFailure(r10)
            ru.aliexpress.mixer.experimental.data.dataSources.a r10 = r7.f62095e     // Catch: java.lang.Exception -> L97
            fe0.c r2 = new fe0.c     // Catch: java.lang.Exception -> L97
            r2.<init>(r9)     // Catch: java.lang.Exception -> L97
            r0.L$0 = r7     // Catch: java.lang.Exception -> L97
            r0.L$1 = r9     // Catch: java.lang.Exception -> L97
            r0.label = r3     // Catch: java.lang.Exception -> L97
            java.lang.Object r10 = r10.mo20539b(r8, r2, r0)     // Catch: java.lang.Exception -> L97
            if (r10 != r1) goto L55
            return r1
        L55:
            r8 = r7
        L56:
            ru.aliexpress.mixer.experimental.data.dataSources.response.AsyncWidgetsResponse r10 = (ru.aliexpress.mixer.experimental.data.dataSources.response.AsyncWidgetsResponse) r10     // Catch: java.lang.Exception -> L32
            java.util.List r10 = r10.getWidgets()     // Catch: java.lang.Exception -> L32
            java.lang.Object r10 = kotlin.collections.CollectionsKt.first(r10)     // Catch: java.lang.Exception -> L32
            ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse r10 = (ru.aliexpress.mixer.experimental.data.dataSources.response.WidgetResponse) r10     // Catch: java.lang.Exception -> L32
            he0.b r10 = ee0.AbstractC14227b.m50290b(r10)     // Catch: java.lang.Exception -> L32
            if (r10 != 0) goto L6b
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L32
            return r8
        L6b:
            ae0.b r0 = r8.f62107q     // Catch: java.lang.Exception -> L32
            ae0.a r0 = r0.m669a()     // Catch: java.lang.Exception -> L32
            r1 = 0
            if (r0 == 0) goto L79
            fe0.a r0 = r0.m668f()     // Catch: java.lang.Exception -> L32
            goto L7a
        L79:
            r0 = r1
        L7a:
            boolean r2 = r0 instanceof he0.C15111b     // Catch: java.lang.Exception -> L32
            if (r2 == 0) goto L81
            r1 = r0
            he0.b r1 = (he0.C15111b) r1     // Catch: java.lang.Exception -> L32
        L81:
            if (r1 != 0) goto L86
            kotlin.Unit r8 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L32
            return r8
        L86:
            he0.b r0 = fe0.AbstractC14477d.m50962b(r1, r10)     // Catch: java.lang.Exception -> L32
            if (r0 == 0) goto Lb8
            ru.aliexpress.mixer.experimental.viewModel.WidgetControllersManager r1 = r8.f62108r     // Catch: java.lang.Exception -> L32
            r1.m67139B(r10)     // Catch: java.lang.Exception -> L32
            ae0.b r10 = r8.f62107q     // Catch: java.lang.Exception -> L32
            r10.m673e(r0)     // Catch: java.lang.Exception -> L32
            goto Lb8
        L97:
            r0 = move-exception
            r10 = r0
            r8 = r7
            goto L34
        L9b:
            ea0.h r0 = r8.mo20555B0()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r10 = "Async widget failed "
            r8.append(r10)
            r8.append(r9)
            java.lang.String r1 = r8.toString()
            r5 = 10
            r6 = 0
            r2 = 0
            r4 = 0
            ea0.C14208h.m50248g(r0, r1, r2, r3, r4, r5, r6)
        Lb8:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel.m67101S0(ru.aliexpress.mixer.data.MixerRequestMeta, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: T0 */
    public final void m67102T0(boolean z11) {
        this.f62115y.setValue(Boolean.valueOf(z11));
    }

    /* renamed from: U0 */
    public final boolean m67103U0(MixerRequestMeta.ErrorPolicy errorPolicy) {
        int i11 = errorPolicy == null ? -1 : C20936c.f62121a[errorPolicy.ordinal()];
        if (i11 == -1) {
            return true;
        }
        if (i11 == 1) {
            return false;
        }
        if (i11 == 2) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: V0 */
    public final boolean m67104V0(MixerRequestMeta.LoadingPolicy loadingPolicy, boolean z11) {
        if (z11) {
            return false;
        }
        return loadingPolicy.shouldShow(this.f62113w);
    }

    /* renamed from: X0 */
    public final void m67105X0(JsonElement jsonElement) {
        if (this.f62116z != null) {
            return;
        }
        this.f62094E.m62342e(jsonElement);
        m67092J0(m67084v0(this, null, 1, null));
    }

    /* renamed from: Y0 */
    public final InterfaceC18512v1 m67106Y0(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return AbstractC18431j.m59116d(m73522R(), null, null, new NewMixerViewModel$subscribeOnLoadingState$2(this, action, null), 3, null);
    }

    /* renamed from: Z0 */
    public final InterfaceC18512v1 m67107Z0(Function1 action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return AbstractC18431j.m59116d(AbstractC18452o0.m59180a(C18527z0.m59438c().mo57683w0()), null, null, new NewMixerViewModel$subscribeOnTemplateState$2(this, action, null), 3, null);
    }

    /* renamed from: a1 */
    public final C14821c m67108a1(Exception exc) {
        return exc instanceof FusionNetworkException ? new C14821c(((FusionNetworkException) exc).getCode(), exc.getMessage()) : new C14821c(null, null);
    }

    /* renamed from: b1 */
    public final C14823e m67109b1(C20919c c20919c) {
        return new C14823e(c20919c);
    }

    /* renamed from: c1 */
    public final void m67110c1(Exception exc, MixerRequestMeta mixerRequestMeta) {
        if (m67103U0(mixerRequestMeta.m66882h())) {
            this.f62107q.m670b(m67120y0(exc));
        }
    }

    /* renamed from: d1 */
    public final void m67111d1(C0203a c0203a) {
        this.f62113w = this.f62114x.mo58744b(c0203a);
    }

    /* renamed from: p0 */
    public final void m67112p0(InterfaceC20897c analytics) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f62100j.m66874e(analytics);
    }

    /* renamed from: q0 */
    public final Map m67113q0(Map map) {
        String str = this.f62091B;
        if (str != null) {
            map.put("mixer-identifier", str);
        }
        return map;
    }

    /* renamed from: r0 */
    public final void m67114r0(InterfaceC20943a observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.f62103m.add(observer);
    }

    /* renamed from: s0 */
    public final void m67115s0(Object key, InterfaceC20927e extension) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extension, "extension");
        this.f62106p.put(key, extension);
        for (InterfaceC20930h interfaceC20930h : m67091I0()) {
            if (interfaceC20930h instanceof C17757b) {
                extension.mo20570a(((C17757b) interfaceC20930h).m57792f());
            }
        }
    }

    /* renamed from: t0 */
    public final void m67116t0(FusionContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Iterator it = this.f62106p.entrySet().iterator();
        while (it.hasNext()) {
            ((InterfaceC20927e) ((Map.Entry) it.next()).getValue()).mo20570a(context);
        }
    }

    /* renamed from: u0 */
    public final MixerRequestMeta m67117u0(List list) {
        MixerRequestMeta mixerRequestMeta = new MixerRequestMeta();
        this.f62098h.m66899d(mixerRequestMeta, list);
        this.f62091B = mixerRequestMeta.m66885k();
        return mixerRequestMeta;
    }

    /* renamed from: w0 */
    public final void m67118w0(String str) {
        this.f62104n = new InterfaceC20935b.a(null, str, 1, 0 == true ? 1 : 0);
        this.f62107q.m670b(m67120y0(new RuntimeException(str)));
    }

    /* renamed from: x0 */
    public final Object m67119x0(MixerRequestMeta mixerRequestMeta, C15111b c15111b, Continuation continuation) {
        return AbstractC18452o0.m59185f(new NewMixerViewModel$fetchAsyncWidgets$2(c15111b, this, mixerRequestMeta, null), continuation);
    }

    /* renamed from: y0 */
    public final InterfaceC14474a m67120y0(Throwable th2) {
        mo20555B0().m50253f("Error widget shown on " + this.f62091B + " screen", "NewMixerViewModel", null, new Function1<C14207g, Unit>() { // from class: ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel$getErrorWidget$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C14207g c14207g) {
                invoke2(c14207g);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C14207g it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.m67113q0(it.m50240a());
            }
        });
        return new C15110a(th2);
    }

    /* renamed from: z0 */
    public final C23396b m67121z0() {
        return this.f62111u;
    }
}
