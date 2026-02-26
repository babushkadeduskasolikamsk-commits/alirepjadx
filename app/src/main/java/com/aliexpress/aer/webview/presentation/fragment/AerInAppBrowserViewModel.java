package com.aliexpress.aer.webview.presentation.fragment;

import android.net.Uri;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import ao.C3077a;
import ao.C3078b;
import com.aliexpress.aer.core.analytics.UnifiedBusinessAnalytics;
import com.aliexpress.aer.core.mediapicker.InterfaceC4902o;
import com.aliexpress.aer.core.mediapicker.model.GalleryInput;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import com.aliexpress.aer.kernel.design.errorviews.AbstractC5593a;
import com.aliexpress.aer.webview.data.HttpClient;
import com.aliexpress.aer.webview.domain.bridge.C7516a;
import com.aliexpress.aer.webview.domain.bridge.C7517b;
import com.aliexpress.aer.webview.domain.bridge.C7518c;
import com.aliexpress.aer.webview.domain.bridge.C7520e;
import com.aliexpress.aer.webview.domain.bridge.C7521f;
import com.aliexpress.aer.webview.domain.bridge.C7522g;
import com.aliexpress.aer.webview.domain.bridge.C7523h;
import com.aliexpress.aer.webview.domain.bridge.C7524i;
import com.aliexpress.aer.webview.domain.bridge.C7525j;
import com.aliexpress.aer.webview.domain.bridge.C7526k;
import com.aliexpress.aer.webview.domain.bridge.C7527l;
import com.aliexpress.aer.webview.domain.bridge.C7528m;
import com.aliexpress.aer.webview.domain.bridge.C7529n;
import com.aliexpress.aer.webview.domain.bridge.CaptchaResultEventHandler;
import com.aliexpress.aer.webview.domain.bridge.CopyToClipboardEventHandler;
import com.aliexpress.aer.webview.domain.bridge.DismissEventHandler;
import com.aliexpress.aer.webview.domain.bridge.GeolocationEventHandler;
import com.aliexpress.aer.webview.domain.bridge.GetAppLocalAnalyticsStateHandler;
import com.aliexpress.aer.webview.domain.bridge.GetContactsEventHandler;
import com.aliexpress.aer.webview.domain.bridge.LoginEventHandler;
import com.aliexpress.aer.webview.domain.bridge.OpenAppSettingsEventHandler;
import com.aliexpress.aer.webview.domain.bridge.OpenBlobFileEventHandler;
import com.aliexpress.aer.webview.domain.bridge.ProvideHeadersEventHandler;
import com.aliexpress.aer.webview.domain.bridge.SharingEventHandler;
import com.aliexpress.aer.webview.domain.bridge.SharingFileEventHandler;
import com.aliexpress.aer.webview.domain.bridge.VerifyResultEventHandler;
import com.aliexpress.aer.webview.domain.interceptors.InterceptionError;
import com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters;
import com.aliexpress.aer.webview.domain.usecase.C7546c;
import com.aliexpress.aer.webview.domain.usecase.C7547d;
import com.aliexpress.aer.webview.domain.usecase.C7548e;
import com.aliexpress.aer.webview.domain.usecase.C7549f;
import com.aliexpress.aer.webview.domain.usecase.C7550g;
import com.aliexpress.aer.webview.domain.usecase.C7551h;
import com.aliexpress.aer.webview.domain.usecase.C7552i;
import com.aliexpress.aer.webview.domain.usecase.C7562s;
import com.aliexpress.aer.webview.domain.usecase.C7566w;
import com.aliexpress.aer.webview.presentation.fragment.InterfaceC7582a;
import com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge;
import com.aliexpress.service.app.AbstractC8160a;
import com.google.gson.Gson;
import fo.C14525g;
import io.C16829e;
import io.C16834j;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kd0.C17749h;
import kd0.C17750i;
import kd0.InterfaceC17746e;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.InterfaceC18514w;
import kotlinx.coroutines.channels.AbstractC18212i;
import kotlinx.coroutines.channels.InterfaceC18210g;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.AbstractC18311i1;
import kotlinx.coroutines.flow.InterfaceC18308h1;
import kotlinx.coroutines.flow.InterfaceC18369w0;
import no.InterfaceC19490a;
import no.InterfaceC19492c;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import p194eo.AbstractC14282g;
import p194eo.C14279d;
import p194eo.C14283h;
import p194eo.C14284i;
import p248go.C14936a;
import p248go.InterfaceC14937b;
import p315j$.util.Objects;
import p350k0.C17622e;
import p364kf.C17759a;
import ru.aliexpress.aer.performance.webview.C20879a;

/* loaded from: classes4.dex */
public final class AerInAppBrowserViewModel extends AbstractC2165o0 implements InterfaceC4902o, InterfaceC17746e {

    /* renamed from: C */
    public static final C7578a f23487C = new C7578a(null);

    /* renamed from: D */
    public static boolean f23488D = true;

    /* renamed from: A */
    public final C7580c f23489A;

    /* renamed from: B */
    public final C7552i f23490B;

    /* renamed from: d */
    public final /* synthetic */ C17750i f23491d;

    /* renamed from: e */
    public final HttpClient f23492e;

    /* renamed from: f */
    public final Gson f23493f;

    /* renamed from: g */
    public final Function0 f23494g;

    /* renamed from: h */
    public final C14936a f23495h;

    /* renamed from: i */
    public final C16834j f23496i;

    /* renamed from: j */
    public final InterfaceC18369w0 f23497j;

    /* renamed from: k */
    public final InterfaceC18308h1 f23498k;

    /* renamed from: l */
    public final InterfaceC18210g f23499l;

    /* renamed from: m */
    public final C20879a f23500m;

    /* renamed from: n */
    public final C7566w f23501n;

    /* renamed from: o */
    public final C14525g f23502o;

    /* renamed from: p */
    public final C7547d f23503p;

    /* renamed from: q */
    public final Map f23504q;

    /* renamed from: r */
    public AerWebViewParameters f23505r;

    /* renamed from: s */
    public final AndroidJavaScriptBridge f23506s;

    /* renamed from: t */
    public final C7562s f23507t;

    /* renamed from: u */
    public final C7546c f23508u;

    /* renamed from: v */
    public final Lazy f23509v;

    /* renamed from: w */
    public final C16829e f23510w;

    /* renamed from: x */
    public Boolean f23511x;

    /* renamed from: y */
    public InterfaceC18512v1 f23512y;

    /* renamed from: z */
    public final C7581d f23513z;

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$a */
    public static final class C7578a {
        public /* synthetic */ C7578a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final boolean m28869a() {
            return AerInAppBrowserViewModel.f23488D;
        }

        /* renamed from: b */
        public final void m28870b(boolean z11) {
            AerInAppBrowserViewModel.f23488D = z11;
        }

        public C7578a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$b */
    public /* synthetic */ class C7579b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f23514a;

        static {
            int[] iArr = new int[InterceptionError.values().length];
            try {
                iArr[InterceptionError.CanNotOpenExternalDeeplink.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f23514a = iArr;
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$c */
    public static final class C7580c implements InterfaceC19490a {
        public C7580c() {
        }

        @Override // no.InterfaceC19490a
        /* renamed from: a */
        public void mo28871a(GalleryInput galleryInput) {
            Intrinsics.checkNotNullParameter(galleryInput, "galleryInput");
            AerInAppBrowserViewModel.this.m28823F0().mo58426f(new InterfaceC7582a.g(galleryInput));
        }

        @Override // no.InterfaceC19490a
        /* renamed from: b */
        public void mo28872b() {
            AerInAppBrowserViewModel.this.m28823F0().mo58426f(InterfaceC7582a.f.f23522a);
        }

        @Override // no.InterfaceC19490a
        /* renamed from: c */
        public void mo28873c(C17622e.d mediaType, boolean z11) {
            Intrinsics.checkNotNullParameter(mediaType, "mediaType");
            AerInAppBrowserViewModel.this.m28823F0().mo58426f(new InterfaceC7582a.h(mediaType, z11));
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$d */
    public static final class C7581d implements InterfaceC19492c {
        public C7581d() {
        }

        @Override // no.InterfaceC19492c
        /* renamed from: a */
        public void mo28874a() {
            AerInAppBrowserViewModel.this.m28823F0().mo58426f(InterfaceC7582a.x.f23547a);
        }
    }

    public AerInAppBrowserViewModel(HttpClient httpClient, Gson gsonProcessingExposeAnnotation, Function0 provideGeolocationService, C14936a analyticsService, C16834j postUrlPageProcessor, Function1 onPageViewParamsUpdatedEventHandler) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        Intrinsics.checkNotNullParameter(gsonProcessingExposeAnnotation, "gsonProcessingExposeAnnotation");
        Intrinsics.checkNotNullParameter(provideGeolocationService, "provideGeolocationService");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        Intrinsics.checkNotNullParameter(postUrlPageProcessor, "postUrlPageProcessor");
        Intrinsics.checkNotNullParameter(onPageViewParamsUpdatedEventHandler, "onPageViewParamsUpdatedEventHandler");
        this.f23491d = new C17750i("AerInAppWebView");
        this.f23492e = httpClient;
        this.f23493f = gsonProcessingExposeAnnotation;
        this.f23494g = provideGeolocationService;
        this.f23495h = analyticsService;
        this.f23496i = postUrlPageProcessor;
        InterfaceC18369w0 interfaceC18369w0M58842a = AbstractC18311i1.m58842a(new C7606y(null, null, null, false, null, 31, null));
        this.f23497j = interfaceC18369w0M58842a;
        this.f23498k = AbstractC18300f.m58811e(interfaceC18369w0M58842a);
        this.f23499l = AbstractC18212i.m58545b(0, null, null, 7, null);
        C20879a c20879a = new C20879a(getPageName());
        this.f23500m = c20879a;
        C7566w c7566w = new C7566w(new C3078b());
        this.f23501n = c7566w;
        this.f23502o = new C14525g(c7566w);
        C7547d c7547d = new C7547d(new C7548e(), new C7550g(), new C7551h(null, 1, null));
        this.f23503p = c7547d;
        Map mapMutableMapOf = MapsKt.mutableMapOf(TuplesKt.m57998to("APP_INFO", new C7516a(c7547d)), TuplesKt.m57998to("CALL_PHONE", new C7518c(new AerInAppBrowserViewModel$eventHandlersMap$1(this))), TuplesKt.m57998to("BAXIA_SLIDER_VERIFY", new CaptchaResultEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$2(this))), TuplesKt.m57998to("SESSION_VERIFY", new VerifyResultEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$3(this), new AerInAppBrowserViewModel$eventHandlersMap$4(this))), TuplesKt.m57998to("CLIPBOARD_COPY", new CopyToClipboardEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$5(this))), TuplesKt.m57998to("DISMISS", new DismissEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$6(this))), TuplesKt.m57998to("GEOLOCATION", new GeolocationEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$7(this))), TuplesKt.m57998to("LOGIN", new LoginEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$8(this))), TuplesKt.m57998to("SET_TOOLBAR_CONFIG", new C7521f(new AerInAppBrowserViewModel$eventHandlersMap$9(this))), TuplesKt.m57998to("OPEN_BLOB_FILE", new OpenBlobFileEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$10(this))), TuplesKt.m57998to("OPEN_URL", new C7522g(new AerInAppBrowserViewModel$eventHandlersMap$11(this))), TuplesKt.m57998to("PING", new C7524i()), TuplesKt.m57998to("SET_PROGRESS_VISIBILITY", new C7525j(new AerInAppBrowserViewModel$eventHandlersMap$12(this))), TuplesKt.m57998to("SET_PAGE_VIEW_EVENT_PARAMETERS", new C7527l(onPageViewParamsUpdatedEventHandler)), TuplesKt.m57998to("SHARE", new SharingEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$13(this), analyticsService)), TuplesKt.m57998to("SHARE_FILE", new SharingFileEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$14(this))), TuplesKt.m57998to("GET_CONTACTS", new GetContactsEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$15(this))), TuplesKt.m57998to("OPEN_APP_SETTINGS", new OpenAppSettingsEventHandler(new AerInAppBrowserViewModel$eventHandlersMap$16(this))), TuplesKt.m57998to("UPDATE_PASSPORT_DATA", new C7529n(new AerInAppBrowserViewModel$eventHandlersMap$17(this))), TuplesKt.m57998to("UT_TRACK_EVENT", new C7528m(new UnifiedBusinessAnalytics(new WeakReference(null)))), TuplesKt.m57998to("PROVIDE_HEADERS", new ProvideHeadersEventHandler(httpClient)), TuplesKt.m57998to("SEND_MIXER_EVENT", new C7526k(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserViewModel.m28815y0(this.f23567a);
            }
        })), TuplesKt.m57998to("ON_BACK_PRESSED", new C7517b(new AerInAppBrowserViewModel$eventHandlersMap$19(this))), TuplesKt.m57998to("GET_APP_LOCAL_ANALYTICS_STATE", new GetAppLocalAnalyticsStateHandler()), TuplesKt.m57998to("LOCAL_ANALYTICS_WEB_PAGE_VIEW", new C7520e()));
        if (C17759a.m57848j0()) {
            mapMutableMapOf.put("PERFORMANCE_EVENT", new C7523h(f23488D, c20879a));
        }
        this.f23504q = mapMutableMapOf;
        this.f23506s = new AndroidJavaScriptBridge(AbstractC2167p0.m10401a(this), C18527z0.m59436a(), mapMutableMapOf, analyticsService);
        this.f23507t = new C7562s(new C3077a(null, 1, null));
        this.f23508u = new C7546c();
        this.f23509v = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.webview.presentation.fragment.w
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerInAppBrowserViewModel.m28781J0(this.f23568a);
            }
        });
        this.f23510w = new C16829e();
        C7581d c7581d = new C7581d();
        this.f23513z = c7581d;
        C7580c c7580c = new C7580c();
        this.f23489A = c7580c;
        this.f23490B = new C7552i(c7580c, c7581d, analyticsService);
    }

    /* renamed from: A0 */
    public static final /* synthetic */ Object m28777A0(AerInAppBrowserViewModel aerInAppBrowserViewModel, String str, Continuation continuation) {
        aerInAppBrowserViewModel.m28849h1(str);
        return Unit.INSTANCE;
    }

    /* renamed from: B0 */
    public static final /* synthetic */ Object m28778B0(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation continuation) {
        aerInAppBrowserViewModel.m28850i1();
        return Unit.INSTANCE;
    }

    /* renamed from: C0 */
    public static final /* synthetic */ Object m28779C0(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation continuation) {
        aerInAppBrowserViewModel.m28860s1();
        return Unit.INSTANCE;
    }

    /* renamed from: E0 */
    public static final /* synthetic */ Object m28780E0(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation continuation) {
        aerInAppBrowserViewModel.m28861t1();
        return Unit.INSTANCE;
    }

    /* renamed from: J0 */
    public static final C7549f m28781J0(AerInAppBrowserViewModel aerInAppBrowserViewModel) {
        return new C7549f((InterfaceC14937b) aerInAppBrowserViewModel.f23494g.invoke());
    }

    /* renamed from: a1 */
    public static /* synthetic */ void m28792a1(AerInAppBrowserViewModel aerInAppBrowserViewModel, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = 300;
        }
        aerInAppBrowserViewModel.m28843Z0(j11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d1 */
    public final void m28796d1(String str) {
        this.f23499l.mo58426f(new InterfaceC7582a.i(str));
    }

    /* renamed from: x0 */
    public static /* synthetic */ File m28814x0(AerInAppBrowserViewModel aerInAppBrowserViewModel, String str, String str2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str2 = null;
        }
        return aerInAppBrowserViewModel.m28865w0(str, str2);
    }

    /* renamed from: y0 */
    public static final List m28815y0(AerInAppBrowserViewModel aerInAppBrowserViewModel) {
        return aerInAppBrowserViewModel.m28825G0().m28513b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y1 */
    public final void m28816y1(String str, byte[] bArr) {
        this.f23496i.m55712b(str, AbstractC19771z.a.m63682k(AbstractC19771z.Companion, bArr, C19767v.f58299g.m63553b(MimeType.FORM), 0, 0, 6, null));
        this.f23499l.mo58426f(new InterfaceC7582a.o(str, bArr));
    }

    /* renamed from: z0 */
    public static final /* synthetic */ Object m28817z0(AerInAppBrowserViewModel aerInAppBrowserViewModel, Continuation continuation) {
        aerInAppBrowserViewModel.m28848g1();
        return Unit.INSTANCE;
    }

    /* renamed from: A1 */
    public final String m28818A1(String str) {
        Set of2 = SetsKt.setOf((Object[]) new String[]{"png", "jpg", "jpeg", "gif", "webp", "heic", "heif", "bmp"});
        String lowerCase = str.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (of2.contains(lowerCase)) {
            return str;
        }
        throw new RuntimeException("Unsupported image format - " + str + ". Watch more details at https://developer.android.com/guide/topics/media/media-formats");
    }

    /* renamed from: B1 */
    public final void m28819B1(AerWebViewParameters aerWebViewParameters) {
        Intrinsics.checkNotNullParameter(aerWebViewParameters, "<set-?>");
        this.f23505r = aerWebViewParameters;
    }

    /* renamed from: C1 */
    public final void m28820C1(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        m28819B1(new AerWebViewParameters(uri, this.f23507t));
    }

    /* renamed from: D1 */
    public final void m28821D1(boolean z11) {
        Boolean bool = this.f23511x;
        if (bool != null) {
            z11 = bool.booleanValue();
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f23497j;
        interfaceC18369w0.mo58744b(C7606y.m28897b((C7606y) interfaceC18369w0.getValue(), null, new C14279d(z11), null, false, null, 29, null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0088, code lost:
    
        if (r2.mo11151B(r4, r0) == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: E1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28822E1(p194eo.C14283h r9, kotlin.coroutines.Continuation r10) throws java.lang.Exception {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$shareImage$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$shareImage$1 r0 = (com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$shareImage$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$shareImage$1 r0 = new com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$shareImage$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 1
            r5 = 0
            r6 = 2
            if (r2 == 0) goto L4b
            if (r2 == r4) goto L43
            if (r2 == r6) goto L3d
            if (r2 == r3) goto L34
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L34:
            java.lang.Object r9 = r0.L$0
            java.lang.Exception r9 = (java.lang.Exception) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lac
        L3d:
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L41
            goto L8b
        L41:
            r9 = move-exception
            goto L96
        L43:
            java.lang.Object r9 = r0.L$0
            eo.h r9 = (p194eo.C14283h) r9
            kotlin.ResultKt.throwOnFailure(r10)     // Catch: java.lang.Exception -> L41
            goto L75
        L4b:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r9.m50422d()     // Catch: java.lang.Exception -> L41
            if (r10 == 0) goto L8e
            java.lang.String r10 = r9.m50422d()     // Catch: java.lang.Exception -> L41
            java.lang.String r10 = r8.m28827I0(r10)     // Catch: java.lang.Exception -> L41
            java.lang.String r10 = r8.m28818A1(r10)     // Catch: java.lang.Exception -> L41
            com.aliexpress.aer.webview.data.HttpClient r2 = r8.f23492e     // Catch: java.lang.Exception -> L41
            java.io.File r10 = m28814x0(r8, r10, r5, r6, r5)     // Catch: java.lang.Exception -> L41
            java.lang.String r7 = r9.m50422d()     // Catch: java.lang.Exception -> L41
            r0.L$0 = r9     // Catch: java.lang.Exception -> L41
            r0.label = r4     // Catch: java.lang.Exception -> L41
            java.lang.Object r10 = r2.m28480h(r10, r7, r0)     // Catch: java.lang.Exception -> L41
            if (r10 != r1) goto L75
            goto Lab
        L75:
            java.io.File r10 = (java.io.File) r10     // Catch: java.lang.Exception -> L41
            kotlinx.coroutines.channels.g r2 = r8.f23499l     // Catch: java.lang.Exception -> L41
            com.aliexpress.aer.webview.presentation.fragment.a$t r4 = new com.aliexpress.aer.webview.presentation.fragment.a$t     // Catch: java.lang.Exception -> L41
            java.lang.String r7 = "image/*"
            r4.<init>(r9, r10, r7)     // Catch: java.lang.Exception -> L41
            r0.L$0 = r5     // Catch: java.lang.Exception -> L41
            r0.label = r6     // Catch: java.lang.Exception -> L41
            java.lang.Object r9 = r2.mo11151B(r4, r0)     // Catch: java.lang.Exception -> L41
            if (r9 != r1) goto L8b
            goto Lab
        L8b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L8e:
            java.lang.String r9 = "Required value was null."
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException     // Catch: java.lang.Exception -> L41
            r10.<init>(r9)     // Catch: java.lang.Exception -> L41
            throw r10     // Catch: java.lang.Exception -> L41
        L96:
            go.a r10 = r8.f23495h
            java.lang.String r2 = "Can't share image"
            r10.m52292c(r2, r9)
            kotlinx.coroutines.channels.g r10 = r8.f23499l
            com.aliexpress.aer.webview.presentation.fragment.a$x r2 = com.aliexpress.aer.webview.presentation.fragment.InterfaceC7582a.x.f23547a
            r0.L$0 = r9
            r0.label = r3
            java.lang.Object r10 = r10.mo11151B(r2, r0)
            if (r10 != r1) goto Lac
        Lab:
            return r1
        Lac:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28822E1(eo.h, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: F0 */
    public final InterfaceC18210g m28823F0() {
        return this.f23499l;
    }

    /* renamed from: F1 */
    public final void m28824F1() {
        InterfaceC18512v1 interfaceC18512v1 = this.f23512y;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        InterfaceC18369w0 interfaceC18369w0 = this.f23497j;
        interfaceC18369w0.mo58744b(C7606y.m28897b((C7606y) interfaceC18369w0.getValue(), null, null, null, true, null, 23, null));
    }

    /* renamed from: G0 */
    public final AerWebViewParameters m28825G0() {
        AerWebViewParameters aerWebViewParameters = this.f23505r;
        if (aerWebViewParameters != null) {
            return aerWebViewParameters;
        }
        Intrinsics.throwUninitializedPropertyAccessException("aerWebViewParameters");
        return null;
    }

    /* renamed from: H0 */
    public final String m28826H0(String blobUrl, String filePath, String blobMimeType) {
        Intrinsics.checkNotNullParameter(blobUrl, "blobUrl");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(blobMimeType, "blobMimeType");
        return StringsKt.trimIndent("\n            var xhr = new XMLHttpRequest();\n            xhr.open('GET', '" + blobUrl + "', true);\n            xhr.setRequestHeader('Content-type','" + blobMimeType + ";charset=UTF-8');\n            xhr.responseType = 'blob';\n            xhr.onload = function(e) {\n                if (this.status == 200) {\n                    var blobFile = this.response;\n                    var reader = new FileReader();\n                    reader.readAsDataURL(blobFile);\n                    reader.onloadend = function() {\n                        var event = " + this.f23493f.m44593w(OpenBlobFileEventHandler.f23312c.m28500a(filePath, blobMimeType)) + ";\n                        event.payload.data = reader.result;\n                        AerWebViewBridge.postMessage(JSON.stringify(event));\n                    }\n                }\n            };\n            xhr.send();\n            ");
    }

    /* renamed from: I0 */
    public final String m28827I0(String str) {
        String strSubstring = str.substring(StringsKt.lastIndexOf$default((CharSequence) str, ".", 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* renamed from: K0 */
    public final C7549f m28828K0() {
        return (C7549f) this.f23509v.getValue();
    }

    /* renamed from: L0 */
    public final C7552i m28829L0() {
        return this.f23490B;
    }

    /* renamed from: M0 */
    public final HttpClient m28830M0() {
        return this.f23492e;
    }

    /* renamed from: N0 */
    public final C14525g m28831N0() {
        return this.f23502o;
    }

    /* renamed from: O0 */
    public final AndroidJavaScriptBridge m28832O0() {
        return this.f23506s;
    }

    @Override // androidx.view.AbstractC2165o0
    /* renamed from: P */
    public void mo9939P() {
        super.mo9939P();
        this.f23506s.m28931g();
    }

    /* renamed from: P0 */
    public final C20879a m28833P0() {
        return this.f23500m;
    }

    /* renamed from: Q0 */
    public final C16834j m28834Q0() {
        return this.f23496i;
    }

    /* renamed from: R0 */
    public final C7562s m28835R0() {
        return this.f23507t;
    }

    /* renamed from: S0 */
    public final C7606y m28836S0() {
        return (C7606y) this.f23498k.getValue();
    }

    /* renamed from: T0 */
    public final InterfaceC18308h1 m28837T0() {
        return this.f23498k;
    }

    /* renamed from: U0 */
    public final C7566w m28838U0() {
        return this.f23501n;
    }

    /* renamed from: V0 */
    public final void m28839V0(int i11, String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (i11 == 400 || (402 <= i11 && i11 < 416)) {
            m28851j1(AbstractC5593a.c.f19125b);
        } else if (500 > i11 || i11 >= 506) {
            m28851j1(AbstractC5593a.i.f19131b);
        } else {
            m28851j1(AbstractC5593a.h.f19130b);
        }
        this.f23495h.m52291b(new Exception("Fail load url = [" + url + "] with statusCode = [" + i11 + "]"));
    }

    /* renamed from: W0 */
    public final void m28840W0(String url, InterceptionError error) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(error, "error");
        if (C7579b.f23514a[error.ordinal()] != 1) {
            throw new NoWhenBranchMatchedException();
        }
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new AerInAppBrowserViewModel$handleInterceptionError$1(this, url, null), 3, null);
    }

    /* renamed from: X0 */
    public final void m28841X0(AbstractC14282g reason, String url) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f23499l.mo58426f(new InterfaceC7582a.n(reason, url, m28825G0().m28517f().m28547a()));
        Objects.toString(reason);
    }

    /* renamed from: Y0 */
    public final void m28842Y0(String description, int i11, String url) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(url, "url");
        InterfaceC18369w0 interfaceC18369w0 = this.f23497j;
        interfaceC18369w0.mo58744b(C7606y.m28897b((C7606y) interfaceC18369w0.getValue(), null, null, AbstractC5593a.c.f19125b, false, null, 27, null));
        this.f23495h.m52291b(new Exception("Fail load resource with errorCode = [" + i11 + "], description = [" + description + "] url = [" + url + "],"));
    }

    /* renamed from: Z0 */
    public final void m28843Z0(long j11) {
        InterfaceC18512v1 interfaceC18512v1 = this.f23512y;
        if (interfaceC18512v1 != null) {
            InterfaceC18512v1.a.m59396a(interfaceC18512v1, null, 1, null);
        }
        this.f23512y = AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new AerInAppBrowserViewModel$hideEmptyStub$1(j11, this, null), 3, null);
    }

    /* renamed from: b1 */
    public final boolean m28844b1(String str) {
        if (str == null) {
            str = m28825G0().m28518g();
        }
        return C17759a.m57860r() && C17759a.m57862s() && !this.f23508u.m28595a(str);
    }

    @Override // kd0.InterfaceC17746e
    /* renamed from: c */
    public C17749h mo20556c() {
        return this.f23491d.mo20556c();
    }

    /* renamed from: c1 */
    public final void m28845c1() {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new AerInAppBrowserViewModel$loadStartingUrl$1(this, null), 3, null);
    }

    /* renamed from: e1 */
    public final Object m28846e1() {
        return this.f23499l.mo58426f(InterfaceC7582a.a.f23517a);
    }

    /* renamed from: f1 */
    public final void m28847f1(String str) {
        Uri uri = Uri.parse("tel:+" + str);
        InterfaceC18210g interfaceC18210g = this.f23499l;
        Intrinsics.checkNotNull(uri);
        interfaceC18210g.mo58426f(new InterfaceC7582a.b(uri));
    }

    /* renamed from: g1 */
    public final Object m28848g1() {
        return this.f23499l.mo58426f(InterfaceC7582a.c.f23519a);
    }

    @Override // kd0.InterfaceC17746e
    public String getPageName() {
        return this.f23491d.getPageName();
    }

    /* renamed from: h1 */
    public final void m28849h1(String str) {
        this.f23499l.mo58426f(new InterfaceC7582a.e(str));
    }

    /* renamed from: i1 */
    public final Object m28850i1() {
        return this.f23499l.mo58426f(InterfaceC7582a.d.f23520a);
    }

    /* renamed from: j1 */
    public final void m28851j1(AbstractC5593a abstractC5593a) {
        m28824F1();
        m28821D1(false);
        InterfaceC18369w0 interfaceC18369w0 = this.f23497j;
        interfaceC18369w0.mo58744b(C7606y.m28897b((C7606y) interfaceC18369w0.getValue(), null, null, abstractC5593a, false, null, 27, null));
    }

    /* renamed from: k1 */
    public final Object m28852k1(Continuation continuation) {
        return m28828K0().m28598a(continuation);
    }

    /* renamed from: l1 */
    public final Object m28853l1(Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new AerInAppBrowserViewModel$onGetContactsEventHandler$2(this, null), continuation);
    }

    /* renamed from: m1 */
    public final void m28854m1(InterfaceC18514w interfaceC18514w) {
        this.f23499l.mo58426f(new InterfaceC7582a.w(interfaceC18514w));
    }

    /* renamed from: n1 */
    public final void m28855n1(AerWebViewParameters.C7533c c7533c) {
        this.f23497j.mo58744b(C7606y.m28897b(m28836S0(), null, null, null, false, c7533c, 15, null));
    }

    /* renamed from: o1 */
    public final Object m28856o1(Continuation continuation) {
        Object objMo11151B = this.f23499l.mo11151B(InterfaceC7582a.k.f23528a, continuation);
        return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
    }

    /* renamed from: p1 */
    public final Object m28857p1(String str) {
        return this.f23499l.mo58426f(new InterfaceC7582a.m(str));
    }

    /* renamed from: q1 */
    public final void m28858q1(int i11) {
        if (i11 != 100) {
            m28821D1(true);
            return;
        }
        this.f23511x = null;
        m28821D1(false);
        m28792a1(this, 0L, 1, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r8.mo11151B(r2, r0) == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x007f, code lost:
    
        if (r8.mo11151B(r9, r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: r1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28859r1(java.lang.String r7, java.lang.String r8, java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r6 = this;
            boolean r0 = r10 instanceof com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onSaveBlobEventHandler$1
            if (r0 == 0) goto L13
            r0 = r10
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onSaveBlobEventHandler$1 r0 = (com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onSaveBlobEventHandler$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onSaveBlobEventHandler$1 r0 = new com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel$onSaveBlobEventHandler$1
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L44
            if (r2 == r5) goto L3b
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.throwOnFailure(r10)
            goto L82
        L2f:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L37:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L70
        L3b:
            java.lang.Object r7 = r0.L$0
            r9 = r7
            java.lang.String r9 = (java.lang.String) r9
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L44:
            kotlin.ResultKt.throwOnFailure(r10)
            com.aliexpress.aer.webview.domain.usecase.SaveBlob r10 = new com.aliexpress.aer.webview.domain.usecase.SaveBlob
            go.a r2 = r6.f23495h
            r10.<init>(r2)
            r0.L$0 = r9
            r0.label = r5
            java.lang.Object r10 = r10.m28552b(r7, r8, r9, r0)
            if (r10 != r1) goto L59
            goto L81
        L59:
            java.io.File r10 = (java.io.File) r10
            r7 = 0
            if (r10 == 0) goto L73
            kotlinx.coroutines.channels.g r8 = r6.f23499l
            com.aliexpress.aer.webview.presentation.fragment.a$l r2 = new com.aliexpress.aer.webview.presentation.fragment.a$l
            r2.<init>(r10, r9)
            r0.L$0 = r7
            r0.label = r4
            java.lang.Object r7 = r8.mo11151B(r2, r0)
            if (r7 != r1) goto L70
            goto L81
        L70:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L73:
            kotlinx.coroutines.channels.g r8 = r6.f23499l
            com.aliexpress.aer.webview.presentation.fragment.a$x r9 = com.aliexpress.aer.webview.presentation.fragment.InterfaceC7582a.x.f23547a
            r0.L$0 = r7
            r0.label = r3
            java.lang.Object r7 = r8.mo11151B(r9, r0)
            if (r7 != r1) goto L82
        L81:
            return r1
        L82:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28859r1(java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: s1 */
    public final Object m28860s1() {
        return this.f23499l.mo58426f(InterfaceC7582a.r.f23539a);
    }

    /* renamed from: t1 */
    public final Object m28861t1() {
        return this.f23499l.mo58426f(InterfaceC7582a.s.f23540a);
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4902o
    /* renamed from: u */
    public void mo20381u(MediaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.f23499l.mo58426f(new InterfaceC7582a.j(result));
    }

    /* renamed from: u1 */
    public final void m28862u1(boolean z11) {
        this.f23511x = Boolean.valueOf(z11);
        m28821D1(z11);
        if (z11) {
            return;
        }
        m28843Z0(0L);
    }

    /* renamed from: v0 */
    public final void m28863v0() {
        this.f23497j.mo58744b(C7606y.m28897b(m28836S0(), null, null, null, false, m28825G0().m28516e(), 15, null));
        m28821D1(true);
    }

    /* renamed from: v1 */
    public final Object m28864v1(C14283h c14283h, Continuation continuation) throws Exception {
        String strM50422d = c14283h.m50422d();
        if (strM50422d != null && !StringsKt.isBlank(strM50422d)) {
            Object objM28822E1 = m28822E1(c14283h, continuation);
            return objM28822E1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM28822E1 : Unit.INSTANCE;
        }
        String strM50423e = c14283h.m50423e();
        if (strM50423e != null && !StringsKt.isBlank(strM50423e)) {
            Object objMo11151B = this.f23499l.mo11151B(new InterfaceC7582a.u(c14283h), continuation);
            return objMo11151B == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B : Unit.INSTANCE;
        }
        String strM50421c = c14283h.m50421c();
        if (strM50421c == null || StringsKt.isBlank(strM50421c)) {
            return Unit.INSTANCE;
        }
        Object objMo11151B2 = this.f23499l.mo11151B(new InterfaceC7582a.v(c14283h), continuation);
        return objMo11151B2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo11151B2 : Unit.INSTANCE;
    }

    /* renamed from: w0 */
    public final File m28865w0(String str, String str2) throws IOException {
        File file = new File(AbstractC8160a.m30717b().getExternalCacheDir(), "/aerWebView/sharing/");
        file.mkdirs();
        Object objRandomUUID = str2;
        if (str2 == null) {
            objRandomUUID = UUID.randomUUID();
        }
        File file2 = new File(file, objRandomUUID + "." + str);
        if (file2.exists()) {
            file2.delete();
        }
        file2.createNewFile();
        return file2;
    }

    /* renamed from: w1 */
    public final Object m28866w1(C14284i c14284i, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new AerInAppBrowserViewModel$onShareFileEventHandler$2(c14284i, this, null), continuation);
    }

    /* renamed from: x1 */
    public final Object m28867x1() {
        return this.f23499l.mo58426f(InterfaceC7582a.d.f23520a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006a  */
    /* renamed from: z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m28868z1(java.lang.String r11) {
        /*
            r10 = this;
            kotlinx.coroutines.flow.w0 r0 = r10.f23497j
            java.lang.Object r1 = r0.getValue()
            r2 = r1
            com.aliexpress.aer.webview.presentation.fragment.y r2 = (com.aliexpress.aer.webview.presentation.fragment.C7606y) r2
            r8 = 27
            r9 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            com.aliexpress.aer.webview.presentation.fragment.y r1 = com.aliexpress.aer.webview.presentation.fragment.C7606y.m28897b(r2, r3, r4, r5, r6, r7, r8, r9)
            r0.mo58744b(r1)
            com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters r0 = r10.m28825G0()
            java.lang.String r0 = r0.m28518g()
            boolean r1 = p364kf.C17759a.m57816L()
            java.lang.String r2 = "getBytes(...)"
            if (r1 == 0) goto L51
            com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters r1 = r10.m28825G0()
            java.lang.String r1 = r1.m28514c()
            boolean r11 = kotlin.jvm.internal.Intrinsics.areEqual(r11, r0)
            if (r11 == 0) goto L45
            if (r1 == 0) goto L45
            java.nio.charset.Charset r11 = kotlin.text.Charsets.UTF_8
            byte[] r11 = r1.getBytes(r11)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            r10.m28816y1(r0, r11)
            goto L6d
        L45:
            kotlinx.coroutines.channels.g r11 = r10.f23499l
            com.aliexpress.aer.webview.presentation.fragment.a$p r0 = com.aliexpress.aer.webview.presentation.fragment.InterfaceC7582a.p.f23537a
            java.lang.Object r11 = r11.mo58426f(r0)
            kotlinx.coroutines.channels.C18213j.m58547b(r11)
            goto L6d
        L51:
            com.aliexpress.aer.webview.domain.usecase.AerWebViewParameters r11 = r10.m28825G0()
            java.lang.String r11 = r11.m28514c()
            if (r11 == 0) goto L6a
            java.nio.charset.Charset r1 = kotlin.text.Charsets.UTF_8
            byte[] r11 = r11.getBytes(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r11, r2)
            if (r11 == 0) goto L6a
            r10.m28816y1(r0, r11)
            goto L6d
        L6a:
            r10.m28796d1(r0)
        L6d:
            r11 = 1
            r10.m28821D1(r11)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.fragment.AerInAppBrowserViewModel.m28868z1(java.lang.String):void");
    }
}
