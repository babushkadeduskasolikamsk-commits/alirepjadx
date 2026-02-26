package com.aliexpress.module.windvane.plugin.aernetwork;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVPluginManager;
import com.aliexpress.aer.aernetwork.core.AERNetworkClient;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.aernetwork.core.compatibility.AbstractC4595a;
import com.aliexpress.aer.aernetwork.core.compatibility.ClientCompat;
import com.aliexpress.aer.core.network.model.request.RequestBuilder;
import com.aliexpress.aer.core.network.model.request.parts.Options;
import com.aliexpress.aer.core.network.model.request.parts.Task;
import com.aliexpress.aer.core.network.pojo.Response;
import com.aliexpress.aer.core.network.pojo.Result;
import com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerRequestDTO;
import com.aliexpress.module.windvane.plugin.aernetwork.pojo.AerResponseDTO;
import com.google.gson.Gson;
import com.p125uc.webview.export.extension.UCCore;
import gh.AbstractC14850c;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p167du.AbstractC14084b;
import p364kf.C17759a;
import p555rh.C20819c;
import ph.AbstractC20193g;
import ph.AbstractC20196j;
import ph.C20195i;

@Metadata(m57990d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u001d\u0018\u0000 +2\u00020\u00012\u00020\u0002:\u0001,B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u0011\u001a\u00020\u00102\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\n\u0010\u000f\u001a\u00060\rj\u0002`\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u0014*\u0006\u0012\u0002\b\u00030\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010!\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u0017H\u0016¢\u0006\u0004\b!\u0010\"J+\u0010%\u001a\u00020$2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010#\u001a\u0004\u0018\u00010\u00172\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010'R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006-"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/aernetwork/AERNetworkWVPlugin;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "Lcom/aliexpress/module/windvane/plugin/aernetwork/a;", "Lcom/aliexpress/module/windvane/plugin/aernetwork/b;", "aerNetworkExecutor", "<init>", "(Lcom/aliexpress/module/windvane/plugin/aernetwork/b;)V", "Ljava/lang/ref/WeakReference;", "weakRef", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "Lcom/google/gson/Gson;", "gson", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "", "invokeFallbackCallback", "(Ljava/lang/ref/WeakReference;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lcom/google/gson/Gson;Ljava/lang/Exception;)V", "Lcom/aliexpress/aer/core/network/pojo/Response;", "", "mapError", "(Lcom/aliexpress/aer/core/network/pojo/Response;)Ljava/lang/Object;", "", "aerNetworkClientName", "Lcom/aliexpress/aer/aernetwork/core/AERNetworkClient;", "getAerNetworkClient", "(Ljava/lang/String;)Lcom/aliexpress/aer/aernetwork/core/AERNetworkClient;", "Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerRequestDTO;", "com/aliexpress/module/windvane/plugin/aernetwork/AERNetworkWVPlugin$b", "toNewRequest", "(Lcom/aliexpress/module/windvane/plugin/aernetwork/pojo/AerRequestDTO;)Lcom/aliexpress/module/windvane/plugin/aernetwork/AERNetworkWVPlugin$b;", "retString", "success", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Ljava/lang/String;)V", "aerRequestDTOString", "", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "Lcom/aliexpress/module/windvane/plugin/aernetwork/b;", "Lkotlinx/coroutines/n0;", "scope", "Lkotlinx/coroutines/n0;", "Companion", "a", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAERNetworkWVPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AERNetworkWVPlugin.kt\ncom/aliexpress/module/windvane/plugin/aernetwork/AERNetworkWVPlugin\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
/* loaded from: classes.dex */
public final class AERNetworkWVPlugin extends WVApiPlugin implements InterfaceC8149a {

    @NotNull
    public static final String BUSINESS_CLIENT = "BusinessResultNetworkClient";

    @NotNull
    public static final String CUSTOM_MIXER_CLIENT = "CustomMixerNetworkClient";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final String DEFAULT_CLIENT = "DefaultNetworkClient";

    @NotNull
    private static final String PLUGIN_NAME = "AERNetworkWVPlugin";

    @NotNull
    private final InterfaceC8150b aerNetworkExecutor;

    @NotNull
    private final InterfaceC18448n0 scope;

    /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m30664a() {
            WVPluginManager.registerPlugin(AERNetworkWVPlugin.PLUGIN_NAME, (Class<? extends WVApiPlugin>) AERNetworkWVPlugin.class);
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$b */
    /* loaded from: classes4.dex */
    public static final class C8147b extends AbstractC14850c {

        /* renamed from: d */
        public final Class f25113d = Unit.class;

        /* renamed from: e */
        public final Task f25114e;

        /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$b$a */
        public static final class a implements Function1 {

            /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$b$a$a, reason: collision with other inner class name */
            public static final class C23680a implements Function1 {

                /* renamed from: a */
                public final /* synthetic */ RequestBuilder f25115a;

                public C23680a(RequestBuilder requestBuilder) {
                    this.f25115a = requestBuilder;
                }

                /* renamed from: a */
                public final void m30666a(C20819c options) {
                    Intrinsics.checkNotNullParameter(options, "$this$options");
                    this.f25115a.getOptionsStorage().m66669b(Options.UNIQUE);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m30666a((C20819c) obj);
                    return Unit.INSTANCE;
                }
            }

            /* renamed from: a */
            public final void m30665a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.options(new C23680a(configure));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m30665a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$b$b */
        public static final class b implements Function1 {

            /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$b$b$a */
            public static final class a implements Function0 {

                /* renamed from: a */
                public final /* synthetic */ C8147b f25117a;

                public a(C8147b c8147b) {
                    this.f25117a = c8147b;
                }

                @Override // kotlin.jvm.functions.Function0
                /* renamed from: a, reason: merged with bridge method [inline-methods] */
                public final String invoke() {
                    return this.f25117a.getPath();
                }
            }

            public b() {
            }

            /* renamed from: a */
            public final void m30667a(RequestBuilder configure) {
                Intrinsics.checkNotNullParameter(configure, "$this$configure");
                configure.path(new a(C8147b.this));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m30667a((RequestBuilder) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public C8147b(AerRequestDTO aerRequestDTO) {
            Task taskM64679d;
            Task taskM64683h;
            Object body = aerRequestDTO.getBody();
            if (body == null || (taskM64683h = AbstractC20196j.m64683h(this, aerRequestDTO.getMethod(), body)) == null) {
                String method = aerRequestDTO.getMethod();
                new C20195i();
                String upperCase = method.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                switch (upperCase.hashCode()) {
                    case -531492226:
                        if (upperCase.equals("OPTIONS")) {
                            taskM64679d = AbstractC20196j.m64679d(this);
                            taskM64683h = taskM64679d;
                            break;
                        }
                        throw new IllegalArgumentException("There is no method like " + method);
                    case 70454:
                        if (upperCase.equals("GET")) {
                            taskM64679d = AbstractC20196j.m64677b(this);
                            taskM64683h = taskM64679d;
                            break;
                        }
                        throw new IllegalArgumentException("There is no method like " + method);
                    case 79599:
                        if (upperCase.equals("PUT")) {
                            throw new IllegalArgumentException("DataType can't be null with PUT");
                        }
                        throw new IllegalArgumentException("There is no method like " + method);
                    case 2461856:
                        if (upperCase.equals("POST")) {
                            throw new IllegalArgumentException("DataType can't be null with POST");
                        }
                        throw new IllegalArgumentException("There is no method like " + method);
                    case 75900968:
                        if (upperCase.equals("PATCH")) {
                            throw new IllegalArgumentException("DataType can't be null with PATCH");
                        }
                        throw new IllegalArgumentException("There is no method like " + method);
                    case 2012838315:
                        if (upperCase.equals("DELETE")) {
                            new C20195i();
                            taskM64679d = new Task.Delete(null, null, 2, null);
                            taskM64683h = taskM64679d;
                            break;
                        }
                        throw new IllegalArgumentException("There is no method like " + method);
                    default:
                        throw new IllegalArgumentException("There is no method like " + method);
                }
            }
            this.f25114e = taskM64683h;
            m52098a(new b());
            m52098a(new a());
            AbstractC20193g.m64672i(this, getQueryParams());
            AbstractC20193g.m64668e(this, getHeaders());
        }

        @Override // com.aliexpress.aer.core.network.model.request.Request
        public Class getResponseClass() {
            return this.f25113d;
        }

        @Override // gh.AbstractC14850c, com.aliexpress.aer.core.network.model.request.Request
        public Task getTask() {
            return this.f25114e;
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$execute$1", m58029f = "AERNetworkWVPlugin.kt", m58030i = {}, m58031l = {64}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nAERNetworkWVPlugin.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AERNetworkWVPlugin.kt\ncom/aliexpress/module/windvane/plugin/aernetwork/AERNetworkWVPlugin$execute$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,162:1\n1#2:163\n*E\n"})
    /* renamed from: com.aliexpress.module.windvane.plugin.aernetwork.AERNetworkWVPlugin$execute$1 */
    /* loaded from: classes4.dex */
    public static final class C81481 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ Gson $gson;
        final /* synthetic */ ClientCompat $newClient;
        final /* synthetic */ C8147b $newRequest;
        final /* synthetic */ WeakReference<InterfaceC8149a> $weakRef;
        int label;
        final /* synthetic */ AERNetworkWVPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C81481(ClientCompat clientCompat, C8147b c8147b, AERNetworkWVPlugin aERNetworkWVPlugin, Gson gson, WeakReference<InterfaceC8149a> weakReference, WVCallBackContext wVCallBackContext, Continuation<? super C81481> continuation) {
            super(2, continuation);
            this.$newClient = clientCompat;
            this.$newRequest = c8147b;
            this.this$0 = aERNetworkWVPlugin;
            this.$gson = gson;
            this.$weakRef = weakReference;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C81481(this.$newClient, this.$newRequest, this.this$0, this.$gson, this.$weakRef, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ClientCompat clientCompat = this.$newClient;
                C8147b c8147b = this.$newRequest;
                this.label = 1;
                obj = clientCompat.m19228g(c8147b, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Response response = (Response) obj;
            try {
                String strM44593w = this.$gson.m44593w(new AerResponseDTO(new AerResponseDTO.Data(this.$newRequest.getPath(), response.getRaw().getHeaders(), this.this$0.mapError(response), Boxing.boxInt(response.getRaw().getNetworkCode()), null, 16, null)));
                InterfaceC8149a interfaceC8149a = this.$weakRef.get();
                if (interfaceC8149a != null) {
                    WVCallBackContext wVCallBackContext = this.$callback;
                    Intrinsics.checkNotNull(strM44593w);
                    interfaceC8149a.success(wVCallBackContext, strM44593w);
                }
            } catch (Exception e11) {
                this.this$0.invokeFallbackCallback(this.$weakRef, this.$callback, this.$gson, e11);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C81481) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public AERNetworkWVPlugin() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final AERNetworkClient getAerNetworkClient(String aerNetworkClientName) {
        if (aerNetworkClientName == null) {
            return null;
        }
        int iHashCode = aerNetworkClientName.hashCode();
        if (iHashCode == -1042751752) {
            if (aerNetworkClientName.equals(DEFAULT_CLIENT)) {
                return C4603d.f16735t.m19291n();
            }
            return null;
        }
        if (iHashCode == -690328703) {
            if (aerNetworkClientName.equals(CUSTOM_MIXER_CLIENT)) {
                return C4603d.f16735t.m19281d();
            }
            return null;
        }
        if (iHashCode == -425593220 && aerNetworkClientName.equals(BUSINESS_CLIENT)) {
            return C4603d.f16735t.m19278a();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void invokeFallbackCallback(WeakReference<InterfaceC8149a> weakRef, WVCallBackContext callback, Gson gson, Exception e11) {
        Object objM74317constructorimpl;
        InterfaceC8149a interfaceC8149a = weakRef.get();
        if (interfaceC8149a != null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(gson.m44593w(new AerResponseDTO(new AerResponseDTO.Data(null, null, null, null, MapsKt.mapOf(TuplesKt.m57998to(UCCore.EVENT_EXCEPTION, e11)), 15, null))));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(objM74317constructorimpl);
            if (thM74320exceptionOrNullimpl != null) {
                objM74317constructorimpl = String.valueOf(thM74320exceptionOrNullimpl);
            }
            Intrinsics.checkNotNullExpressionValue(objM74317constructorimpl, "getOrElse(...)");
            interfaceC8149a.success(callback, (String) objM74317constructorimpl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object mapError(Response<?> response) {
        com.aliexpress.aer.core.network.pojo.Result<?> result = response.getResult();
        if (result instanceof Result.Success) {
            return response.getRaw().getBody();
        }
        if (Intrinsics.areEqual(result, Result.Error.DeserializationError.INSTANCE)) {
            return new Exception("DeserializationError");
        }
        if (Intrinsics.areEqual(result, Result.Error.NotSuccessful.INSTANCE)) {
            return new Exception("NotSuccessful");
        }
        if (Intrinsics.areEqual(result, Result.Other.Cancelled.INSTANCE)) {
            return new Exception("Cancelled");
        }
        if (result instanceof Result.Error.HasErrorObject) {
            return new Exception(((Result.Error.HasErrorObject) result).toString());
        }
        if (result instanceof Result.Error.ReadError) {
            return ((Result.Error.ReadError) result).getReason();
        }
        if (result instanceof Result.Error.SomethingWentWrong) {
            return ((Result.Error.SomethingWentWrong) result).getReason();
        }
        throw new NoWhenBranchMatchedException();
    }

    @JvmStatic
    public static final void register() {
        INSTANCE.m30664a();
    }

    private final C8147b toNewRequest(AerRequestDTO aerRequestDTO) {
        return new C8147b(aerRequestDTO);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String aerNetworkClientName, @Nullable String aerRequestDTOString, @NotNull WVCallBackContext callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            AERNetworkClient aerNetworkClient = getAerNetworkClient(aerNetworkClientName);
            if (aerNetworkClient == null || aerRequestDTOString == null) {
                return false;
            }
            AerRequestDTO aerRequestDTO = (AerRequestDTO) new Gson().m44585n(aerRequestDTOString, AerRequestDTO.class);
            WeakReference weakReference = new WeakReference(this);
            try {
                if (C17759a.f52695a.m57881u0()) {
                    ClientCompat clientCompatM19235a = AbstractC4595a.m19235a(aerNetworkClient);
                    Intrinsics.checkNotNull(aerRequestDTO);
                    try {
                        AbstractC18431j.m59116d(this.scope, null, null, new C81481(clientCompatM19235a, toNewRequest(aerRequestDTO), this, new Gson(), weakReference, callback, null), 3, null);
                    } catch (Throwable th2) {
                        th = th2;
                        callback = callback;
                        Throwable th3 = th;
                        AbstractC14084b.m49769e(th3, PLUGIN_NAME);
                        callback.success(AbstractC14084b.m49768d(th3));
                        return true;
                    }
                } else {
                    InterfaceC8150b interfaceC8150b = this.aerNetworkExecutor;
                    Intrinsics.checkNotNull(aerRequestDTO);
                    interfaceC8150b.mo30669a(aerNetworkClient, aerRequestDTO, callback, weakReference);
                }
                return true;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
        }
    }

    @Override // com.aliexpress.module.windvane.plugin.aernetwork.InterfaceC8149a
    public void success(@NotNull WVCallBackContext callback, @NotNull String retString) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(retString, "retString");
        callback.success(retString);
    }

    public /* synthetic */ AERNetworkWVPlugin(InterfaceC8150b interfaceC8150b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C8153e(null, 1, null) : interfaceC8150b);
    }

    public AERNetworkWVPlugin(@NotNull InterfaceC8150b aerNetworkExecutor) {
        Intrinsics.checkNotNullParameter(aerNetworkExecutor, "aerNetworkExecutor");
        this.aerNetworkExecutor = aerNetworkExecutor;
        this.scope = AbstractC18452o0.m59180a(C18527z0.m59437b());
    }
}
