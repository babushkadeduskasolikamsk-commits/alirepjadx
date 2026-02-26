package com.alibaba.snsauth.user.yandex;

import android.app.Activity;
import android.content.Context;
import androidx.view.ComponentActivity;
import androidx.view.result.InterfaceC0464a;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.yandex.YandexUserPlugin;
import com.alibaba.snsauth.user.yandex.bean.YandexUserInfo;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.yandex.authsdk.YandexAuthLoginOptions;
import com.yandex.authsdk.YandexAuthOptions;
import ec.AbstractC14219b;
import j60.InterfaceC17440a;
import j60.InterfaceC17441b;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.InterfaceC19693e;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p215fc.C14466c;
import p429nb.InterfaceC19415a;
import p490pb.InterfaceC20126a;

@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001dB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, m57991d2 = {"Lcom/alibaba/snsauth/user/yandex/YandexUserPlugin;", "Lcom/alibaba/snsauth/user/interf/AbstractSnsUserPlugin;", "<init>", "()V", "Lj60/a;", IWaStat.KEY_VERIFY_RESULT, "", "handleResult", "(Lj60/a;)V", "", "token", "onSnsAuthSuccessCallback", "(Ljava/lang/String;)V", "Lcom/alibaba/snsauth/user/bean/internal/SnsAuthErrorInfo;", "errorInfo", "onSnsAuthFailedCallback", "(Lcom/alibaba/snsauth/user/bean/internal/SnsAuthErrorInfo;)V", "onSnsAuthCancelCallback", "Landroid/app/Activity;", "activity", "Lpb/a;", "callback", "snsAuthLogin", "(Landroid/app/Activity;Lpb/a;)V", "getPluginName", "()Ljava/lang/String;", "snsAuthCallback", "Lpb/a;", "Companion", "a", "User_Yandex_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class YandexUserPlugin extends AbstractSnsUserPlugin {

    @NotNull
    private static final String TAG;

    @Nullable
    private InterfaceC20126a snsAuthCallback;

    /* renamed from: com.alibaba.snsauth.user.yandex.YandexUserPlugin$b */
    public static final class C4513b implements InterfaceC19415a {

        /* renamed from: b */
        public final /* synthetic */ String f16311b;

        public C4513b(String str) {
            this.f16311b = str;
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: a */
        public void mo15110a(InterfaceC19693e call, IOException exception) {
            Intrinsics.checkNotNullParameter(call, "call");
            Intrinsics.checkNotNullParameter(exception, "exception");
            YandexUserPlugin yandexUserPlugin = YandexUserPlugin.this;
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            YandexUserPlugin yandexUserPlugin2 = YandexUserPlugin.this;
            snsAuthErrorInfo.err_code = 0;
            snsAuthErrorInfo.err_msg = exception.getMessage();
            snsAuthErrorInfo.from = yandexUserPlugin2.getPluginName();
            yandexUserPlugin.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // p429nb.InterfaceC19415a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo15111b(InterfaceC19693e interfaceC19693e, YandexUserInfo yandexUserInfo) {
            InterfaceC20126a interfaceC20126a = YandexUserPlugin.this.snsAuthCallback;
            if (interfaceC20126a != null) {
                if (yandexUserInfo != null) {
                    yandexUserInfo.accessToken = this.f16311b;
                    yandexUserInfo.userId = yandexUserInfo.getId();
                    yandexUserInfo.from = "yandex";
                    yandexUserInfo.email = yandexUserInfo.getDefaultEmail();
                } else {
                    yandexUserInfo = null;
                }
                interfaceC20126a.mo18912b(yandexUserInfo);
            }
            YandexUserPlugin.this.snsAuthCallback = null;
        }
    }

    static {
        String simpleName = YandexUserPlugin.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
    }

    private final void handleResult(InterfaceC17440a result) {
        if (result instanceof InterfaceC17440a.c) {
            onSnsAuthSuccessCallback(((InterfaceC17440a.c) result).m56978a().getValue());
            return;
        }
        if (!(result instanceof InterfaceC17440a.b)) {
            if (!(result instanceof InterfaceC17440a.a)) {
                throw new NoWhenBranchMatchedException();
            }
            onSnsAuthCancelCallback();
        } else {
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = 0;
            InterfaceC17440a.b bVar = (InterfaceC17440a.b) result;
            snsAuthErrorInfo.err_msg = !(bVar.m56977a().getErrors().length == 0) ? bVar.m56977a().getErrors()[0] : "";
            snsAuthErrorInfo.from = getPluginName();
            onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    private final void onSnsAuthCancelCallback() {
        String pluginName = getPluginName();
        InterfaceC20126a interfaceC20126a = this.snsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18913c(pluginName);
        }
        this.snsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSnsAuthFailedCallback(SnsAuthErrorInfo errorInfo) {
        errorInfo.from = getPluginName();
        InterfaceC20126a interfaceC20126a = this.snsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18911a(errorInfo);
        }
        this.snsAuthCallback = null;
    }

    private final void onSnsAuthSuccessCallback(String token) {
        C14466c.f42811a.m50925a(token, new C4513b(token));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void snsAuthLogin$lambda$0(YandexUserPlugin yandexUserPlugin, InterfaceC17440a result) {
        Intrinsics.checkNotNullParameter(result, "result");
        yandexUserPlugin.handleResult(result);
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    @NotNull
    public String getPluginName() {
        return "yandex";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(@NotNull Activity activity, @NotNull InterfaceC20126a callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.snsAuthCallback = callback;
        InterfaceC17441b.a aVar = InterfaceC17441b.f50456a;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AbstractC14219b.m50276b((ComponentActivity) activity, aVar.m56979a(new YandexAuthOptions(applicationContext, false, 2, null)).getContract(), new InterfaceC0464a() { // from class: ec.a
            @Override // androidx.view.result.InterfaceC0464a
            /* renamed from: a */
            public final void mo1255a(Object obj) {
                YandexUserPlugin.snsAuthLogin$lambda$0(this.f42037a, (InterfaceC17440a) obj);
            }
        }).m1256a(new YandexAuthLoginOptions(null, 1, null));
    }
}
