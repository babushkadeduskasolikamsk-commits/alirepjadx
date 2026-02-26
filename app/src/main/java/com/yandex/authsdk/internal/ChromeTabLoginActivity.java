package com.yandex.authsdk.internal;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.browser.customtabs.CustomTabsIntent;
import androidx.view.AbstractC2180w;
import com.yandex.authsdk.YandexAuthOptions;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m57991d2 = {"Lcom/yandex/authsdk/internal/ChromeTabLoginActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "onNewIntent", "(Landroid/content/Intent;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "", "url", "browserPackageName", "h2", "(Ljava/lang/String;Ljava/lang/String;)V", "Landroid/net/Uri;", "data", "i2", "(Landroid/net/Uri;)V", "Lcom/yandex/authsdk/internal/b;", "C", "Lcom/yandex/authsdk/internal/b;", "loginHandler", "D", "a", "lib_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nChromeTabLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromeTabLoginActivity.kt\ncom/yandex/authsdk/internal/ChromeTabLoginActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n1#2:76\n*E\n"})
/* loaded from: classes5.dex */
public final class ChromeTabLoginActivity extends AppCompatActivity {

    /* renamed from: C, reason: from kotlin metadata */
    public C13389b loginHandler;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {1, 8, 0})
    @DebugMetadata(m58028c = "com.yandex.authsdk.internal.ChromeTabLoginActivity$onCreate$2", m58029f = "ChromeTabLoginActivity.kt", m58030i = {}, m58031l = {85}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    @SourceDebugExtension({"SMAP\nChromeTabLoginActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromeTabLoginActivity.kt\ncom/yandex/authsdk/internal/ChromeTabLoginActivity$onCreate$2\n+ 2 WithLifecycleState.kt\nandroidx/lifecycle/WithLifecycleStateKt\n*L\n1#1,75:1\n84#2,2:76\n154#2,8:78\n87#2:86\n*S KotlinDebug\n*F\n+ 1 ChromeTabLoginActivity.kt\ncom/yandex/authsdk/internal/ChromeTabLoginActivity$onCreate$2\n*L\n47#1:76,2\n47#1:78,8\n47#1:86\n*E\n"})
    /* renamed from: com.yandex.authsdk.internal.ChromeTabLoginActivity$onCreate$2 */
    public static final class C133852 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        public C133852(Continuation<? super C133852> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ChromeTabLoginActivity.this.new C133852(continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @org.jetbrains.annotations.Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.ResultKt.throwOnFailure(r10)
                goto L6c
            Lf:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L17:
                kotlin.ResultKt.throwOnFailure(r10)
                com.yandex.authsdk.internal.ChromeTabLoginActivity r10 = com.yandex.authsdk.internal.ChromeTabLoginActivity.this
                androidx.lifecycle.Lifecycle r3 = r10.mo1133U1()
                java.lang.String r10 = "lifecycle"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r10)
                com.yandex.authsdk.internal.ChromeTabLoginActivity r10 = com.yandex.authsdk.internal.ChromeTabLoginActivity.this
                androidx.lifecycle.Lifecycle$State r4 = androidx.lifecycle.Lifecycle.State.RESUMED
                kotlinx.coroutines.c2 r1 = kotlinx.coroutines.C18527z0.m59438c()
                kotlinx.coroutines.c2 r6 = r1.mo57683w0()
                kotlin.coroutines.CoroutineContext r1 = r9.get$context()
                boolean r5 = r6.mo10333r0(r1)
                if (r5 != 0) goto L5d
                androidx.lifecycle.Lifecycle$State r1 = r3.mo10258b()
                androidx.lifecycle.Lifecycle$State r7 = androidx.lifecycle.Lifecycle.State.DESTROYED
                if (r1 == r7) goto L57
                androidx.lifecycle.Lifecycle$State r1 = r3.mo10258b()
                int r1 = r1.compareTo(r4)
                if (r1 < 0) goto L5d
                r0 = 0
                r10.setResult(r0)
                r10.finish()
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                goto L6c
            L57:
                androidx.lifecycle.LifecycleDestroyedException r10 = new androidx.lifecycle.LifecycleDestroyedException
                r10.<init>()
                throw r10
            L5d:
                com.yandex.authsdk.internal.ChromeTabLoginActivity$onCreate$2$invokeSuspend$$inlined$withResumed$1 r7 = new com.yandex.authsdk.internal.ChromeTabLoginActivity$onCreate$2$invokeSuspend$$inlined$withResumed$1
                r7.<init>()
                r9.label = r2
                r8 = r9
                java.lang.Object r10 = androidx.view.WithLifecycleStateKt.m10313a(r3, r4, r5, r6, r7, r8)
                if (r10 != r0) goto L6c
                return r0
            L6c:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.yandex.authsdk.internal.ChromeTabLoginActivity.C133852.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        public final Object invoke(@NotNull InterfaceC18448n0 interfaceC18448n0, @Nullable Continuation<? super Unit> continuation) {
            return ((C133852) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* renamed from: h2 */
    public final void m47814h2(String url, String browserPackageName) {
        CustomTabsIntent customTabsIntentM2510a = new CustomTabsIntent.C0686a().m2510a();
        Intrinsics.checkNotNullExpressionValue(customTabsIntentM2510a, "builder.build()");
        customTabsIntentM2510a.f2531a.putExtra("android.intent.extra.REFERRER", Uri.parse("android-app://" + getPackageName()));
        customTabsIntentM2510a.f2531a.setPackage(browserPackageName);
        customTabsIntentM2510a.m2509a(this, Uri.parse(url));
    }

    /* renamed from: i2 */
    public final void m47815i2(Uri data) {
        C13389b c13389b = this.loginHandler;
        if (c13389b == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginHandler");
            c13389b = null;
        }
        setResult(-1, c13389b.m47833c(data));
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        if (((YandexAuthOptions) AbstractC13388a.m47825e(intent, "com.yandex.authsdk.EXTRA_OPTIONS", YandexAuthOptions.class)) == null) {
            finish();
            return;
        }
        C13389b c13389b = new C13389b(new C13393f(this), new Function0<String>() { // from class: com.yandex.authsdk.internal.ChromeTabLoginActivity.onCreate.1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
                return string;
            }
        }, new C13394g());
        this.loginHandler = c13389b;
        if (savedInstanceState == null) {
            Intent intent2 = getIntent();
            Intrinsics.checkNotNullExpressionValue(intent2, "intent");
            m47814h2(c13389b.m47831a(intent2), getIntent().getStringExtra("com.yandex.authsdk.internal.EXTRA_PACKAGE_NAME"));
        }
        AbstractC18431j.m59116d(AbstractC2180w.m10425a(this), C18527z0.m59438c(), null, new C133852(null), 2, null);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        Uri data = intent.getData();
        if (data != null) {
            m47815i2(data);
        }
    }
}
