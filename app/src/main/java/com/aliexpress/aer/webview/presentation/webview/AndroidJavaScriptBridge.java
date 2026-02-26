package com.aliexpress.aer.webview.presentation.webview;

import android.net.Uri;
import android.webkit.JavascriptInterface;
import com.aliexpress.aer.webview.data.pojo.Event;
import com.aliexpress.aer.webview.data.pojo.WebRequest;
import com.aliexpress.aer.webview.domain.usecase.C7553j;
import com.google.gson.C12364d;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18385i0;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p248go.C14936a;
import p315j$.util.concurrent.ConcurrentHashMap;
import p676vh.InterfaceC22501b;
import p676vh.InterfaceC22502c;
import p676vh.InterfaceC22504e;
import p676vh.InterfaceC22506g;
import p709wh.AbstractC22757b;
import p745xh.C22991a;
import ua0.C22101f;
import ua0.C22180v2;

/* loaded from: classes4.dex */
public final class AndroidJavaScriptBridge {

    /* renamed from: k */
    public static final C7611a f23612k = new C7611a(null);

    /* renamed from: l */
    public static final String[] f23613l = {"aer-webapi", "aer-jsonapi", "aer-api"};

    /* renamed from: a */
    public final InterfaceC18448n0 f23614a;

    /* renamed from: b */
    public final AbstractC18385i0 f23615b;

    /* renamed from: c */
    public final Map f23616c;

    /* renamed from: d */
    public final C14936a f23617d;

    /* renamed from: e */
    public final C7553j f23618e;

    /* renamed from: f */
    public final ConcurrentHashMap f23619f;

    /* renamed from: g */
    public final Gson f23620g;

    /* renamed from: h */
    public final Gson f23621h;

    /* renamed from: i */
    public Function2 f23622i;

    /* renamed from: j */
    public final InterfaceC22502c f23623j;

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/webview/presentation/webview/AndroidJavaScriptBridge$JavaScriptBridgeEventCalledException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "type", "", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class JavaScriptBridgeEventCalledException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public JavaScriptBridgeEventCalledException(@NotNull String type, @Nullable String str) {
            super("Called js bridge event '" + type + "' from " + str);
            Intrinsics.checkNotNullParameter(type, "type");
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$a */
    public static final class C7611a {
        public /* synthetic */ C7611a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7611a() {
        }
    }

    /* renamed from: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$b */
    public static final class C7612b implements InterfaceC22501b {

        /* renamed from: a */
        public final /* synthetic */ String f23624a;

        public C7612b(String str) {
            this.f23624a = str;
        }

        @Override // p676vh.InterfaceC22501b
        /* renamed from: a */
        public final Object mo21435a(InterfaceC22506g DynamicConfigEntryRequest) {
            Intrinsics.checkNotNullParameter(DynamicConfigEntryRequest, "$this$DynamicConfigEntryRequest");
            return AbstractC22757b.m72411b(DynamicConfigEntryRequest, this.f23624a, new C22101f(C22180v2.f65818a));
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$postMessage$1", m58029f = "AndroidJavaScriptBridge.kt", m58030i = {}, m58031l = {62, 73}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$postMessage$1 */
    public static final class C76131 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $event;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C76131(String str, Continuation<? super C76131> continuation) {
            super(2, continuation);
            this.$event = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AndroidJavaScriptBridge.this.new C76131(this.$event, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
        
            if (r1.m28933i(r8, r7) == r0) goto L22;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r7.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L20
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.throwOnFailure(r8)
                goto L54
            L12:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L1a:
                kotlin.ResultKt.throwOnFailure(r8)     // Catch: java.lang.Exception -> L1e
                goto L3c
            L1e:
                r8 = move-exception
                goto L57
            L20:
                kotlin.ResultKt.throwOnFailure(r8)
                com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge r8 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.this     // Catch: java.lang.Exception -> L1e
                kotlinx.coroutines.i0 r8 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.m28926c(r8)     // Catch: java.lang.Exception -> L1e
                com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$postMessage$1$parsedEvent$1 r1 = new com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$postMessage$1$parsedEvent$1     // Catch: java.lang.Exception -> L1e
                com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge r4 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.this     // Catch: java.lang.Exception -> L1e
                java.lang.String r5 = r7.$event     // Catch: java.lang.Exception -> L1e
                r6 = 0
                r1.<init>(r4, r5, r6)     // Catch: java.lang.Exception -> L1e
                r7.label = r3     // Catch: java.lang.Exception -> L1e
                java.lang.Object r8 = kotlinx.coroutines.AbstractC18380h.m58946g(r8, r1, r7)     // Catch: java.lang.Exception -> L1e
                if (r8 != r0) goto L3c
                goto L53
            L3c:
                kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Exception -> L1e
                com.aliexpress.aer.webview.data.pojo.Event r8 = (com.aliexpress.aer.webview.data.pojo.Event) r8     // Catch: java.lang.Exception -> L1e
                com.aliexpress.aer.webview.data.pojo.SourceType r1 = r8.getSource()
                com.aliexpress.aer.webview.data.pojo.SourceType r3 = com.aliexpress.aer.webview.data.pojo.SourceType.WEB_VIEW
                if (r1 != r3) goto L54
                com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge r1 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.this
                r7.label = r2
                java.lang.Object r8 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.m28928e(r1, r8, r7)
                if (r8 != r0) goto L54
            L53:
                return r0
            L54:
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            L57:
                com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge r0 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.this
                go.a r0 = com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.m28925b(r0)
                java.lang.Exception r1 = new java.lang.Exception
                java.lang.String r2 = r7.$event
                java.lang.String r3 = r8.getMessage()
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                java.lang.String r5 = "Can't parse event = ["
                r4.append(r5)
                r4.append(r2)
                java.lang.String r2 = "]"
                r4.append(r2)
                r4.append(r3)
                java.lang.String r2 = r4.toString()
                r1.<init>(r2, r8)
                r0.m52291b(r1)
                kotlin.Unit r8 = kotlin.Unit.INSTANCE
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.C76131.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C76131) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AndroidJavaScriptBridge(InterfaceC18448n0 viewModelScope, AbstractC18385i0 computationDispatcher, Map eventHandlersMap, C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        Intrinsics.checkNotNullParameter(computationDispatcher, "computationDispatcher");
        Intrinsics.checkNotNullParameter(eventHandlersMap, "eventHandlersMap");
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f23614a = viewModelScope;
        this.f23615b = computationDispatcher;
        this.f23616c = eventHandlersMap;
        this.f23617d = analyticsService;
        this.f23618e = new C7553j();
        this.f23619f = new ConcurrentHashMap();
        this.f23620g = new Gson();
        Gson gsonM44618c = new C12364d().m44619d().m44618c();
        Intrinsics.checkNotNullExpressionValue(gsonM44618c, "create(...)");
        this.f23621h = gsonM44618c;
        this.f23623j = C22991a.f68269m.mo71811a(new InterfaceC22504e.a("js_bridge_events_to_record", null, new C7612b("js_bridge_events_to_record")));
    }

    /* renamed from: j */
    public static final Exception m28929j(Event event, String str) {
        return new JavaScriptBridgeEventCalledException(event.getType(), str);
    }

    /* renamed from: f */
    public final void m28930f(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.f23619f.remove(uuid);
    }

    /* renamed from: g */
    public final void m28931g() {
        this.f23616c.clear();
        C22991a.f68269m.m71814d(this.f23623j);
    }

    /* renamed from: h */
    public final WebRequest m28932h(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        return (WebRequest) this.f23619f.get(uuid);
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b4, code lost:
    
        if (m28934k((com.aliexpress.aer.webview.data.pojo.Event) r12, r0) != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00e0, code lost:
    
        if (m28934k(r12, r0) != r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0110, code lost:
    
        if (m28934k(r11, r0) == r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28933i(final com.aliexpress.aer.webview.data.pojo.Event r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.m28933i(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @JavascriptInterface
    public final boolean isAliexpressUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        C7553j c7553j = this.f23618e;
        Intrinsics.checkNotNull(uri);
        if (!c7553j.m28609a(uri)) {
            for (String str : f23613l) {
                String path = uri.getPath();
                if (path == null || !StringsKt.contains$default((CharSequence) path, (CharSequence) str, false, 2, (Object) null)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m28934k(com.aliexpress.aer.webview.data.pojo.Event r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$1 r0 = (com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$1 r0 = new com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$1
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r6 = r0.L$0
            com.aliexpress.aer.webview.data.pojo.Event r6 = (com.aliexpress.aer.webview.data.pojo.Event) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4b
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlinx.coroutines.i0 r7 = r5.f23615b
            com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$result$1 r2 = new com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$sendEventToWebView$result$1
            r4 = 0
            r2.<init>(r5, r6, r4)
            r0.L$0 = r6
            r0.label = r3
            java.lang.Object r7 = kotlinx.coroutines.AbstractC18380h.m58946g(r7, r2, r0)
            if (r7 != r1) goto L4b
            return r1
        L4b:
            java.lang.String r7 = (java.lang.String) r7
            kotlin.jvm.functions.Function2 r0 = r5.f23622i
            if (r0 == 0) goto L5b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.lang.String r6 = r6.getOrigin()
            r0.invoke(r7, r6)
        L5b:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.m28934k(com.aliexpress.aer.webview.data.pojo.Event, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: l */
    public final void m28935l(Function2 function2) {
        this.f23622i = function2;
    }

    @JavascriptInterface
    @NotNull
    public final InterfaceC18512v1 postMessage(@NotNull String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return AbstractC18431j.m59116d(this.f23614a, null, null, new C76131(event, null), 3, null);
    }

    @JavascriptInterface
    public final void saveFetchRequest(@NotNull String uuid, @NotNull String request) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(request, "request");
        this.f23619f.put(uuid, this.f23620g.m44586o(request, new TypeToken<WebRequest<String>>() { // from class: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge.saveFetchRequest.1
        }.m44864e()));
    }

    @JavascriptInterface
    public final void saveXhrRequest(@NotNull String uuid, @NotNull String method, @Nullable String str, @Nullable String str2) {
        Map mapEmptyMap;
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(method, "method");
        if (str2 != null) {
            Object objM44586o = this.f23620g.m44586o(str2, new TypeToken<Map<String, ? extends String>>() { // from class: com.aliexpress.aer.webview.presentation.webview.AndroidJavaScriptBridge$saveXhrRequest$headers$1
            }.m44864e());
            Intrinsics.checkNotNull(objM44586o);
            mapEmptyMap = (Map) objM44586o;
        } else {
            mapEmptyMap = MapsKt.emptyMap();
        }
        this.f23619f.put(uuid, new WebRequest(mapEmptyMap, str, method));
    }
}
