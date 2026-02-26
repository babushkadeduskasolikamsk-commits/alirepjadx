package com.yandex.authsdk.internal;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.result.AbstractC0467d;
import androidx.view.result.InterfaceC0464a;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.yandex.authsdk.YandexAuthException;
import com.yandex.authsdk.YandexAuthOptions;
import com.yandex.authsdk.YandexAuthToken;
import com.yandex.authsdk.internal.strategy.LoginType;
import j60.C17442c;
import k60.AbstractC17690b;
import k60.C17691c;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 !2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\bJ\"\u0010\u000e\u001a\u00020\u00062\u000e\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u001b\u0010\u0013\u001a\u00020\u00062\n\u0010\u0012\u001a\u00060\u0010j\u0002`\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006#"}, m57991d2 = {"Lcom/yandex/authsdk/internal/AuthSdkActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "state", "onSaveInstanceState", "Lkotlin/Result;", "Lcom/yandex/authsdk/YandexAuthToken;", IWaStat.KEY_VERIFY_RESULT, "j2", "(Ljava/lang/Object;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "i2", "(Ljava/lang/Exception;)V", "Lcom/yandex/authsdk/internal/strategy/LoginType;", "C", "Lcom/yandex/authsdk/internal/strategy/LoginType;", "loginType", "Lcom/yandex/authsdk/YandexAuthOptions;", "D", "Lcom/yandex/authsdk/YandexAuthOptions;", "options", "Lk60/c;", "E", "Lk60/c;", "loginStrategyResolver", "F", "a", "lib_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final class AuthSdkActivity extends AppCompatActivity {

    /* renamed from: G */
    public static final String f40058G = AuthSdkActivity.class.getSimpleName();

    /* renamed from: C, reason: from kotlin metadata */
    public LoginType loginType;

    /* renamed from: D, reason: from kotlin metadata */
    public YandexAuthOptions options;

    /* renamed from: E, reason: from kotlin metadata */
    public C17691c loginStrategyResolver;

    /* renamed from: com.yandex.authsdk.internal.AuthSdkActivity$b */
    public /* synthetic */ class C13380b implements InterfaceC0464a, FunctionAdapter {
        public C13380b() {
        }

        @Override // androidx.view.result.InterfaceC0464a
        /* renamed from: a */
        public final void mo1255a(Object obj) {
            AuthSdkActivity.this.m47813j2(((Result) obj).getValue());
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC0464a) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.areEqual(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function getFunctionDelegate() {
            return new FunctionReferenceImpl(1, AuthSdkActivity.this, AuthSdkActivity.class, "onGetResult", "onGetResult(Ljava/lang/Object;)V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    /* renamed from: i2 */
    public final void m47812i2(Exception e11) {
        C13391d c13391d = C13391d.f40075a;
        YandexAuthOptions yandexAuthOptions = this.options;
        if (yandexAuthOptions == null) {
            Intrinsics.throwUninitializedPropertyAccessException("options");
            yandexAuthOptions = null;
        }
        String TAG = f40058G;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        c13391d.m47838b(yandexAuthOptions, TAG, "Unknown error:", e11);
        Intent intent = new Intent();
        intent.putExtra("com.yandex.authsdk.EXTRA_ERROR", new YandexAuthException(YandexAuthException.UNKNOWN_ERROR));
        setResult(-1, intent);
        finish();
    }

    /* renamed from: j2 */
    public final void m47813j2(Object result) {
        YandexAuthOptions yandexAuthOptions = null;
        if (Result.m74324isSuccessimpl(result)) {
            YandexAuthToken yandexAuthToken = (YandexAuthToken) result;
            C13391d c13391d = C13391d.f40075a;
            YandexAuthOptions yandexAuthOptions2 = this.options;
            if (yandexAuthOptions2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
                yandexAuthOptions2 = null;
            }
            String TAG = f40058G;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            c13391d.m47837a(yandexAuthOptions2, TAG, "Token received");
            if (yandexAuthToken != null) {
                Intent intent = new Intent();
                intent.putExtra("com.yandex.authsdk.EXTRA_TOKEN", yandexAuthToken);
                setResult(-1, intent);
            }
        }
        Throwable thM74320exceptionOrNullimpl = Result.m74320exceptionOrNullimpl(result);
        if (thM74320exceptionOrNullimpl != null) {
            C13391d c13391d2 = C13391d.f40075a;
            YandexAuthOptions yandexAuthOptions3 = this.options;
            if (yandexAuthOptions3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("options");
            } else {
                yandexAuthOptions = yandexAuthOptions3;
            }
            String TAG2 = f40058G;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            c13391d2.m47837a(yandexAuthOptions, TAG2, "Error received");
            Intent intent2 = new Intent();
            intent2.putExtra("com.yandex.authsdk.EXTRA_ERROR", thM74320exceptionOrNullimpl);
            setResult(-1, intent2);
        }
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C17442c.a aVar = C17442c.f50458b;
        Intent intent = getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "intent");
        C13395h c13395hM56982a = aVar.m56982a(intent);
        this.options = c13395hM56982a.m47855b();
        Context applicationContext = getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        PackageManager packageManager = getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
        C17691c c17691c = new C17691c(applicationContext, new C13392e(packageName, packageManager, c13395hM56982a.m47855b()));
        this.loginStrategyResolver = c17691c;
        AbstractC17690b abstractC17690bM57628a = c17691c.m57628a(c13395hM56982a.m47854a().getLoginType());
        AbstractC0467d abstractC0467dMo1131M0 = mo1131M0(abstractC17690bM57628a.mo57618a(), new C13380b());
        Intrinsics.checkNotNullExpressionValue(abstractC0467dMo1131M0, "registerForActivityResul….contract, ::onGetResult)");
        if (savedInstanceState != null) {
            this.loginType = LoginType.values()[savedInstanceState.getInt("com.yandex.authsdk.STATE_LOGIN_TYPE")];
            return;
        }
        try {
            this.loginType = abstractC17690bM57628a.mo57619b();
            abstractC0467dMo1131M0.m1256a(c13395hM56982a);
        } catch (Exception e11) {
            m47812i2(e11);
        }
    }

    @Override // androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle state) {
        Intrinsics.checkNotNullParameter(state, "state");
        super.onSaveInstanceState(state);
        LoginType loginType = this.loginType;
        if (loginType == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loginType");
            loginType = null;
        }
        state.putInt("com.yandex.authsdk.STATE_LOGIN_TYPE", loginType.ordinal());
    }
}
