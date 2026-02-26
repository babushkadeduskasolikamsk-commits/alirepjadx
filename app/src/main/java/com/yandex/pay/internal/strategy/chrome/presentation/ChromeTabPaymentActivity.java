package com.yandex.pay.internal.strategy.chrome.presentation;

import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.core.view.AbstractC1691m0;
import androidx.core.view.C1707u0;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.view.AbstractC0447k;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2180w;
import androidx.view.C2155j0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.ComponentActivity;
import androidx.view.Lifecycle;
import androidx.view.RepeatOnLifecycleKt;
import androidx.view.ViewModelLazy;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.media.MessageID;
import com.yandex.pay.YPayResult;
import com.yandex.pay.core.network.models.environment.Environment;
import com.yandex.pay.core.p133di.viewmodel.C13482b;
import com.yandex.pay.core.widgets.buttons.MainButton;
import com.yandex.pay.core.widgets.buttons.MainButtonStateView;
import com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13763a;
import com.yandex.pay.internal.strategy.chrome.presentation.InterfaceC13764b;
import i80.C15329a;
import io.appmetrica.analytics.AppMetricaDefaultValues;
import java.io.IOException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;
import kotlinx.coroutines.flow.InterfaceC18297e;
import l80.C18891d;
import m80.InterfaceC19056a;
import o70.AbstractC19585b;
import org.jetbrains.annotations.NotNull;
import org.xmlpull.v1.XmlPullParserException;
import p483p3.AbstractC20042a;
import s60.AbstractC21448b;
import u60.AbstractC22049d;
import w60.InterfaceC22683a;
import y80.C23157a;
import y80.C23158b;

@Metadata(m57990d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 I2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\b\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0019\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u001d*\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0005H\u0002¢\u0006\u0004\b \u0010\u0004J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u00052\b\u0010%\u001a\u0004\u0018\u00010$H\u0014¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0005H\u0014¢\u0006\u0004\b(\u0010\u0004J\u0017\u0010*\u001a\u00020\u00052\u0006\u0010)\u001a\u00020$H\u0014¢\u0006\u0004\b*\u0010'J\u000f\u0010+\u001a\u00020\u0005H\u0014¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0014¢\u0006\u0004\b,\u0010\u0004R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u001b\u00105\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u0014\u00109\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010@R\u001d\u0010H\u001a\u0004\u0018\u00010D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u00102\u001a\u0004\bF\u0010G¨\u0006L²\u0006\f\u0010K\u001a\u00020D8\nX\u008a\u0084\u0002"}, m57991d2 = {"Lcom/yandex/pay/internal/strategy/chrome/presentation/ChromeTabPaymentActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Lw60/a;", "<init>", "()V", "", "w2", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "x2", "G2", "Lkotlinx/coroutines/v1;", "J2", "()Lkotlinx/coroutines/v1;", "B2", "K2", "", "url", "browserPackageName", "F2", "(Ljava/lang/String;Ljava/lang/String;)V", "E2", "Landroid/os/Parcelable;", IWaStat.KEY_VERIFY_RESULT, "H2", "(Landroid/os/Parcelable;)V", "v2", "Landroid/content/Intent;", "u2", "(Landroid/os/Parcelable;)Landroid/content/Intent;", "Lcom/yandex/pay/core/network/models/environment/Environment;", "L2", "(Ljava/lang/String;)Lcom/yandex/pay/core/network/models/environment/Environment;", "I2", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onStart", "outState", "onSaveInstanceState", "onDestroy", MessageID.onStop, "Li80/a;", "C", "Li80/a;", "binding", "D", "Lkotlin/Lazy;", "z2", "()Lcom/yandex/pay/core/network/models/environment/Environment;", "environment", "Ly80/a;", "E", "Ly80/a;", "configDataIntentParser", "Ly80/b;", "F", "Ly80/b;", "sessionKeyIntentParser", "", "G", "Z", "waitResultMark", "H", "isFinished", "Lcom/yandex/pay/internal/strategy/chrome/presentation/ChromeTabActivityViewModel;", "I", "A2", "()Lcom/yandex/pay/internal/strategy/chrome/presentation/ChromeTabActivityViewModel;", "viewModel", "J", "a", "delegate", "pay_prodRelease"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChromeTabPaymentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromeTabPaymentActivity.kt\ncom/yandex/pay/internal/strategy/chrome/presentation/ChromeTabPaymentActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n+ 4 ViewModelBoilerplate.kt\ncom/yandex/pay/core/di/viewmodel/ViewModelBoilerplateKt\n+ 5 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,255:1\n1#2:256\n29#3:257\n29#3:258\n29#3:259\n29#3:260\n19#4:261\n25#4:275\n75#5,13:262\n*S KotlinDebug\n*F\n+ 1 ChromeTabPaymentActivity.kt\ncom/yandex/pay/internal/strategy/chrome/presentation/ChromeTabPaymentActivity\n*L\n195#1:257\n198#1:258\n202#1:259\n203#1:260\n48#1:261\n48#1:275\n48#1:262,13\n*E\n"})
/* loaded from: classes4.dex */
public final class ChromeTabPaymentActivity extends AppCompatActivity implements InterfaceC22683a {

    /* renamed from: C, reason: from kotlin metadata */
    public C15329a binding;

    /* renamed from: G, reason: from kotlin metadata */
    public boolean waitResultMark;

    /* renamed from: H, reason: from kotlin metadata */
    public boolean isFinished;

    /* renamed from: D, reason: from kotlin metadata */
    public final Lazy environment = LazyKt.lazy(new Function0() { // from class: com.yandex.pay.internal.strategy.chrome.presentation.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChromeTabPaymentActivity.m48949y2(this.f41052a);
        }
    });

    /* renamed from: E, reason: from kotlin metadata */
    public final C23157a configDataIntentParser = new C23157a(this);

    /* renamed from: F, reason: from kotlin metadata */
    public final C23158b sessionKeyIntentParser = new C23158b(this);

    /* renamed from: I, reason: from kotlin metadata */
    public final Lazy viewModel = LazyKt.lazy(new Function0() { // from class: com.yandex.pay.internal.strategy.chrome.presentation.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChromeTabPaymentActivity.m48934M2(this.f41053a);
        }
    });

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$b */
    public static final class C13759b implements InterfaceC18297e {
        public C13759b() {
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC13763a interfaceC13763a, Continuation continuation) {
            if (ChromeTabPaymentActivity.this.isFinished) {
                return Unit.INSTANCE;
            }
            if (!ChromeTabPaymentActivity.this.waitResultMark && (interfaceC13763a instanceof InterfaceC13763a.a)) {
                ChromeTabPaymentActivity.this.m48953G2();
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$c */
    public static final class C13760c implements InterfaceC18297e {
        public C13760c() {
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(InterfaceC13764b interfaceC13764b, Continuation continuation) throws XmlPullParserException, Resources.NotFoundException, IOException {
            if (ChromeTabPaymentActivity.this.isFinished) {
                return Unit.INSTANCE;
            }
            if (ChromeTabPaymentActivity.this.waitResultMark) {
                if (interfaceC13764b instanceof InterfaceC13764b.a) {
                    ChromeTabPaymentActivity.this.m48954H2(((InterfaceC13764b.a) interfaceC13764b).m48973f());
                } else {
                    ChromeTabPaymentActivity.this.m48957K2();
                }
            } else if (interfaceC13764b instanceof InterfaceC13764b.b) {
                ChromeTabPaymentActivity.this.m48957K2();
            } else if (interfaceC13764b instanceof InterfaceC13764b.d) {
                ChromeTabPaymentActivity.this.m48956J2();
            } else if (interfaceC13764b instanceof InterfaceC13764b.a) {
                ChromeTabPaymentActivity.this.m48954H2(((InterfaceC13764b.a) interfaceC13764b).m48973f());
            } else {
                if (!(interfaceC13764b instanceof InterfaceC13764b.c)) {
                    throw new NoWhenBranchMatchedException();
                }
                ChromeTabPaymentActivity.this.waitResultMark = true;
            }
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$d */
    public static final class C13761d implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ ComponentActivity f41040a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19056a f41041b;

        /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$d$a */
        public static final class a implements Function1 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC19056a f41042a;

            public a(InterfaceC19056a interfaceC19056a) {
                this.f41042a = interfaceC19056a;
            }

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AbstractC2165o0 invoke(C2155j0 savedStateHandle) {
                Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
                return (ChromeTabActivityViewModel) this.f41042a.mo60732b().mo56988a().mo56987a().mo47974a(savedStateHandle);
            }
        }

        public C13761d(ComponentActivity componentActivity, InterfaceC19056a interfaceC19056a) {
            this.f41040a = componentActivity;
            this.f41041b = interfaceC19056a;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C2169q0.b invoke() {
            ComponentActivity componentActivity = this.f41040a;
            return new C13482b(componentActivity, componentActivity.getIntent().getExtras(), null, new a(this.f41041b), 4, null);
        }
    }

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
    @DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3", m58029f = "ChromeTabPaymentActivity.kt", m58030i = {}, m58031l = {89}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3 */
    public static final class C137623 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
        @DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3$1", m58029f = "ChromeTabPaymentActivity.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
        /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3$1, reason: invalid class name */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ ChromeTabPaymentActivity this$0;

            @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
            @DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3$1$1", m58029f = "ChromeTabPaymentActivity.kt", m58030i = {}, m58031l = {AppMetricaDefaultValues.DEFAULT_DISPATCH_PERIOD_SECONDS}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
            /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3$1$1, reason: invalid class name and collision with other inner class name */
            public static final class C237041 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ChromeTabPaymentActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C237041(ChromeTabPaymentActivity chromeTabPaymentActivity, Continuation<? super C237041> continuation) {
                    super(2, continuation);
                    this.this$0 = chromeTabPaymentActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C237041(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = this.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ChromeTabPaymentActivity chromeTabPaymentActivity = this.this$0;
                        this.label = 1;
                        if (chromeTabPaymentActivity.m48962x2(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
                    return ((C237041) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 0, 0})
            @DebugMetadata(m58028c = "com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3$1$2", m58029f = "ChromeTabPaymentActivity.kt", m58030i = {}, m58031l = {91}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
            /* renamed from: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$onCreate$3$1$2, reason: invalid class name */
            public static final class AnonymousClass2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ ChromeTabPaymentActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(ChromeTabPaymentActivity chromeTabPaymentActivity, Continuation<? super AnonymousClass2> continuation) {
                    super(2, continuation);
                    this.this$0 = chromeTabPaymentActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i11 = this.label;
                    if (i11 == 0) {
                        ResultKt.throwOnFailure(obj);
                        ChromeTabPaymentActivity chromeTabPaymentActivity = this.this$0;
                        this.label = 1;
                        if (chromeTabPaymentActivity.m48961w2(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
                    return ((AnonymousClass2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ChromeTabPaymentActivity chromeTabPaymentActivity, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.this$0 = chromeTabPaymentActivity;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
                AbstractC18431j.m59116d(interfaceC18448n0, null, null, new C237041(this.this$0, null), 3, null);
                AbstractC18431j.m59116d(interfaceC18448n0, null, null, new AnonymousClass2(this.this$0, null), 3, null);
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public C137623(Continuation<? super C137623> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ChromeTabPaymentActivity.this.new C137623(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                ChromeTabPaymentActivity chromeTabPaymentActivity = ChromeTabPaymentActivity.this;
                Lifecycle.State state = Lifecycle.State.STARTED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(chromeTabPaymentActivity, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.m10298b(chromeTabPaymentActivity, state, anonymousClass1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C137623) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: C2 */
    public static final void m48931C2(ChromeTabPaymentActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.m48960v2();
    }

    /* renamed from: D2 */
    public static final void m48932D2(ChromeTabPaymentActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.waitResultMark = false;
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = this$0.m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48922d0();
        }
    }

    /* renamed from: F2 */
    private final void m48933F2(String url, String browserPackageName) {
        CustomTabsIntent customTabsIntentM2510a = new CustomTabsIntent.C0686a().m2510a();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentM2510a, "build(...)");
        customTabsIntentM2510a.f2531a.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + getPackageName()));
        customTabsIntentM2510a.f2531a.setPackage(browserPackageName);
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48926h0();
        }
        customTabsIntentM2510a.m2509a(this, Uri.parse(url));
    }

    /* renamed from: M2 */
    public static final ChromeTabActivityViewModel m48934M2(final ChromeTabPaymentActivity this$0) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        byte b11 = 0;
        try {
            Result.Companion companion = Result.INSTANCE;
            C13761d c13761d = new C13761d(this$0, C18891d.f55141a.m60740b(this$0).mo60725b().m52614d(this$0.sessionKeyIntentParser.m73399a(), this$0.configDataIntentParser.m73398b(), this$0.configDataIntentParser.m73397a()));
            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(ChromeTabActivityViewModel.class);
            Function0<C2177u0> function0 = new Function0<C2177u0>() { // from class: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$viewModel_delegate$lambda$4$lambda$3$$inlined$injectedViewModel$2
                {
                    super(0);
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final C2177u0 invoke() {
                    return this$0.mo1134W();
                }
            };
            final byte b12 = b11 == true ? 1 : 0;
            objM74317constructorimpl = Result.m74317constructorimpl(m48935N2(new ViewModelLazy(orCreateKotlinClass, function0, c13761d, new Function0<AbstractC20042a>() { // from class: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$viewModel_delegate$lambda$4$lambda$3$$inlined$injectedViewModel$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final AbstractC20042a invoke() {
                    AbstractC20042a abstractC20042a;
                    Function0 function02 = b12;
                    return (function02 == null || (abstractC20042a = (AbstractC20042a) function02.invoke()) == null) ? this$0.mo1137c1() : abstractC20042a;
                }
            })));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return (ChromeTabActivityViewModel) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
    }

    /* renamed from: N2 */
    public static final ChromeTabActivityViewModel m48935N2(Lazy lazy) {
        return (ChromeTabActivityViewModel) lazy.getValue();
    }

    /* renamed from: y2 */
    public static final Environment m48949y2(ChromeTabPaymentActivity this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return this$0.m48958L2(this$0.getIntent().getStringExtra("env_key"));
    }

    /* renamed from: A2 */
    public final ChromeTabActivityViewModel m48950A2() {
        return (ChromeTabActivityViewModel) this.viewModel.getValue();
    }

    /* renamed from: B2 */
    public final void m48951B2() {
        C15329a c15329a = this.binding;
        if (c15329a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c15329a = null;
        }
        c15329a.f45344d.setVisibility(8);
        c15329a.f45343c.setVisibility(8);
        c15329a.f45346f.setVisibility(8);
        c15329a.f45345e.setVisibility(8);
        c15329a.f45347g.setVisibility(8);
        c15329a.f45342b.setVisibility(8);
    }

    /* renamed from: E2 */
    public final void m48952E2(String url, String browserPackageName) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(url));
        intent.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + getPackageName()));
        intent.setPackage(browserPackageName);
        intent.addCategory("android.intent.category.DEFAULT");
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48923e0();
        }
        startActivity(intent);
    }

    /* renamed from: G2 */
    public final void m48953G2() {
        String stringExtra = getIntent().getStringExtra("payment_url");
        String stringExtra2 = getIntent().getStringExtra("browser_package_name");
        if (stringExtra != null && C13771i.f41056a.m48984f(stringExtra, m48963z2())) {
            m48933F2(stringExtra, stringExtra2);
        } else {
            if (stringExtra == null || !C13771i.f41056a.m48983e(stringExtra, m48963z2())) {
                return;
            }
            m48952E2(stringExtra, stringExtra2);
        }
    }

    /* renamed from: H2 */
    public final void m48954H2(Parcelable result) {
        setResult(1, m48959u2(result));
        this.waitResultMark = false;
        finish();
        this.isFinished = true;
    }

    /* renamed from: I2 */
    public final void m48955I2() {
        getWindow().setStatusBarColor(getColor(AbstractC21448b.f63503k));
        C1707u0 c1707u0M7660a = AbstractC1691m0.m7660a(getWindow(), getWindow().getDecorView());
        Intrinsics.checkNotNullExpressionValue(c1707u0M7660a, "getInsetsController(...)");
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        c1707u0M7660a.m7710e(!AbstractC22049d.m70300h(r1));
    }

    /* renamed from: J2 */
    public final InterfaceC18512v1 m48956J2() {
        C15329a c15329a = this.binding;
        if (c15329a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c15329a = null;
        }
        return AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new ChromeTabPaymentActivity$showRedirectIdPollingUi$1$1(c15329a, this, null), 3, null);
    }

    /* renamed from: K2 */
    public final void m48957K2() throws XmlPullParserException, Resources.NotFoundException, IOException {
        C15329a c15329a = this.binding;
        if (c15329a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c15329a = null;
        }
        c15329a.f45344d.setVisibility(0);
        c15329a.f45343c.setVisibility(0);
        c15329a.f45347g.setVisibility(0);
        c15329a.f45346f.setVisibility(0);
        c15329a.f45346f.setText(getString(AbstractC19585b.f57509q));
        c15329a.f45345e.setVisibility(0);
        c15329a.f45345e.setText(getString(AbstractC19585b.f57508p));
        c15329a.f45342b.setVisibility(0);
        MainButton mainButton = c15329a.f45342b;
        MainButtonStateView state = mainButton.getState();
        String string = getString(AbstractC19585b.f57507o);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        mainButton.setState(MainButtonStateView.m48680c(state, null, null, string, null, true, 11, null));
    }

    /* renamed from: L2 */
    public final Environment m48958L2(String str) {
        return Intrinsics.areEqual(str, "PROD") ? Environment.PROD : Intrinsics.areEqual(str, "SANDBOX") ? Environment.SANDBOX : Environment.DEV;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        AbstractC0447k.m1214b(this, null, null, 3, null);
        super.onCreate(savedInstanceState);
        if (savedInstanceState != null) {
            this.waitResultMark = savedInstanceState.getBoolean("wait_result_mark");
        }
        if (m48950A2() == null) {
            m48960v2();
        }
        this.binding = C15329a.m53320c(getLayoutInflater());
        m48955I2();
        AbstractC1691m0.m7661b(getWindow(), false);
        C15329a c15329a = this.binding;
        if (c15329a == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c15329a = null;
        }
        ViewCompat.m7230R0(c15329a.getRoot(), this);
        C15329a c15329a2 = this.binding;
        if (c15329a2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            c15329a2 = null;
        }
        m48951B2();
        setContentView(c15329a2.getRoot());
        c15329a2.f45343c.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.pay.internal.strategy.chrome.presentation.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChromeTabPaymentActivity.m48931C2(this.f41054a, view);
            }
        });
        c15329a2.f45342b.setOnClickListener(new View.OnClickListener() { // from class: com.yandex.pay.internal.strategy.chrome.presentation.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChromeTabPaymentActivity.m48932D2(this.f41055a, view);
            }
        });
        String stringExtra = getIntent().getStringExtra("short_url");
        if (stringExtra == null) {
            finish();
            return;
        }
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48924f0(stringExtra);
        }
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), null, null, new C137623(null), 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48918M();
        }
        super.onDestroy();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48927i0();
        }
        Uri data = intent.getData();
        if (data != null) {
            m48954H2(C13772j.f41059a.m48985a(data));
        } else {
            m48960v2();
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        outState.putBoolean("wait_result_mark", this.waitResultMark);
        super.onSaveInstanceState(outState);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48925g0();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        ChromeTabActivityViewModel chromeTabActivityViewModelM48950A2 = m48950A2();
        if (chromeTabActivityViewModelM48950A2 != null) {
            chromeTabActivityViewModelM48950A2.m48918M();
        }
        super.onStop();
    }

    /* renamed from: u2 */
    public final Intent m48959u2(Parcelable result) {
        Intent intent = new Intent();
        intent.putExtra("result_key", result);
        return intent;
    }

    /* renamed from: v2 */
    public final void m48960v2() {
        m48954H2(YPayResult.Cancelled.f40139a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48961w2(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectEvents$1
            if (r0 == 0) goto L13
            r0 = r5
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectEvents$1 r0 = (com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectEvents$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectEvents$1 r0 = new com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectEvents$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4e
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r5 = r4.m48950A2()
            if (r5 == 0) goto L54
            kotlinx.coroutines.flow.a1 r5 = r5.m48920b0()
            if (r5 == 0) goto L54
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$b r2 = new com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$b
            r2.<init>()
            r0.label = r3
            java.lang.Object r5 = r5.mo7947a(r2, r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        L54:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity.m48961w2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.core.view.InterfaceC1706u
    /* renamed from: x0 */
    public WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
        return InterfaceC22683a.a.m72260a(this, view, windowInsetsCompat);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: x2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m48962x2(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectStates$1
            if (r0 == 0) goto L13
            r0 = r5
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectStates$1 r0 = (com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectStates$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectStates$1 r0 = new com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$collectStates$1
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2d:
            kotlin.ResultKt.throwOnFailure(r5)
            goto L4e
        L31:
            kotlin.ResultKt.throwOnFailure(r5)
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabActivityViewModel r5 = r4.m48950A2()
            if (r5 == 0) goto L54
            kotlinx.coroutines.flow.h1 r5 = r5.m48921c0()
            if (r5 == 0) goto L54
            com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$c r2 = new com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity$c
            r2.<init>()
            r0.label = r3
            java.lang.Object r5 = r5.mo7947a(r2, r0)
            if (r5 != r1) goto L4e
            return r1
        L4e:
            kotlin.KotlinNothingValueException r5 = new kotlin.KotlinNothingValueException
            r5.<init>()
            throw r5
        L54:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.yandex.pay.internal.strategy.chrome.presentation.ChromeTabPaymentActivity.m48962x2(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: z2 */
    public final Environment m48963z2() {
        return (Environment) this.environment.getValue();
    }
}
