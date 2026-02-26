package com.alibaba.snsauth.user.p064vk;

import android.app.Activity;
import android.content.Context;
import cc.AbstractC3653f;
import com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo;
import com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin;
import com.alibaba.snsauth.user.p064vk.bean.VkUserInfo;
import com.p125uc.webview.export.media.MessageID;
import com.p130vk.api.sdk.C13292VK;
import com.p130vk.api.sdk.InterfaceC13323h;
import com.p130vk.api.sdk.InterfaceC13355s;
import com.p130vk.api.sdk.auth.VKScope;
import com.p130vk.api.sdk.exceptions.VKAuthException;
import com.taobao.agoo.control.data.BaseDO;
import d60.C13971a;
import d60.InterfaceC13973c;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p490pb.InterfaceC20126a;

@Metadata(m57990d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 02\u00020\u0001:\u00011B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u0019\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ)\u0010%\u001a\u00020\u00062\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b)\u0010*R\u0018\u0010+\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/¨\u00062"}, m57991d2 = {"Lcom/alibaba/snsauth/user/vk/VkUserPlugin;", "Lcom/alibaba/snsauth/user/interf/AbstractSnsUserPlugin;", "<init>", "()V", "Ld60/a;", "vkAccessToken", "", "getUserInfo", "(Ld60/a;)V", "Lcom/alibaba/snsauth/user/vk/bean/VkUserInfo;", "userInfo", "onSnsAuthSuccessCallback", "(Lcom/alibaba/snsauth/user/vk/bean/VkUserInfo;)V", "Lcom/alibaba/snsauth/user/bean/internal/SnsAuthErrorInfo;", "errorInfo", "onSnsAuthFailedCallback", "(Lcom/alibaba/snsauth/user/bean/internal/SnsAuthErrorInfo;)V", "onSnsAuthCancelCallback", "Landroid/content/Context;", "context", "initialize", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "activity", "Lpb/a;", "callback", "snsAuthLogin", "(Landroid/app/Activity;Lpb/a;)V", "onResume", "(Landroid/app/Activity;)V", MessageID.onPause, "onDestroy", "", "requestCode", BaseDO.JSON_ERRORCODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "logout", "", "getPluginName", "()Ljava/lang/String;", "mSnsAuthCallback", "Lpb/a;", "Lcom/vk/api/sdk/s;", "vkTokenExpiredHandler", "Lcom/vk/api/sdk/s;", "Companion", "a", "User_Vk_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public final class VkUserPlugin extends AbstractSnsUserPlugin {

    @NotNull
    private static final String ANALYTICS_ERROR_MSG_GET_TOKEN_FAIL = "get token failed %s";

    @NotNull
    private static final String ANALYTICS_ERROR_MSG_GET_USER_FAIL = "get user info failed %s";

    @NotNull
    private static final String ANALYTICS_ERROR_MSG_USER_INFO_NULL = "get user info failed userInfo is null";

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final List<VKScope> SCOPE;

    @NotNull
    private static final String TAG;

    @Nullable
    private InterfaceC20126a mSnsAuthCallback;

    @NotNull
    private final InterfaceC13355s vkTokenExpiredHandler = new C4510d();

    /* renamed from: com.alibaba.snsauth.user.vk.VkUserPlugin$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m18914a() {
            return VkUserPlugin.TAG;
        }

        public Companion() {
        }
    }

    /* renamed from: com.alibaba.snsauth.user.vk.VkUserPlugin$b */
    public static final class C4508b implements InterfaceC13323h {
        public C4508b() {
        }

        @Override // com.p130vk.api.sdk.InterfaceC13323h
        /* renamed from: b */
        public void mo18916b(Exception error) {
            Intrinsics.checkNotNullParameter(error, "error");
            AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "getUserInfo onError error: " + error);
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.VK_AUTH_FAILED_GET_USER_INFO_FAILED;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(VkUserPlugin.ANALYTICS_ERROR_MSG_GET_USER_FAIL, Arrays.copyOf(new Object[]{error}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            snsAuthErrorInfo.err_msg = str;
            VkUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // com.p130vk.api.sdk.InterfaceC13323h
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void mo18915a(VkUserInfo vkUserInfo) {
            if (vkUserInfo != null) {
                VkUserPlugin.this.onSnsAuthSuccessCallback(vkUserInfo);
                return;
            }
            AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "getUserInfo onComplete userInfo is null");
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.VK_AUTH_FAILED_GET_USER_INFO_FAILED_USERINFO_IS_NULL;
            snsAuthErrorInfo.err_msg = VkUserPlugin.ANALYTICS_ERROR_MSG_USER_INFO_NULL;
            VkUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.vk.VkUserPlugin$c */
    public static final class C4509c implements InterfaceC13973c {
        public C4509c() {
        }

        @Override // d60.InterfaceC13973c
        /* renamed from: a */
        public void mo18918a(VKAuthException authException) {
            Intrinsics.checkNotNullParameter(authException, "authException");
            if (authException.isCanceled()) {
                AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "onActivityResult get access token onResult user canceled");
                VkUserPlugin.this.onSnsAuthCancelCallback();
                return;
            }
            AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "onActivityResult get access token onResult error: " + authException.getAuthError());
            SnsAuthErrorInfo snsAuthErrorInfo = new SnsAuthErrorInfo();
            snsAuthErrorInfo.err_code = SnsAuthErrorInfo.VK_AUTH_FAILED_GET_TOKEN_FAILED;
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str = String.format(VkUserPlugin.ANALYTICS_ERROR_MSG_GET_TOKEN_FAIL, Arrays.copyOf(new Object[]{authException.getAuthError()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            snsAuthErrorInfo.err_msg = str;
            VkUserPlugin.this.onSnsAuthFailedCallback(snsAuthErrorInfo);
        }

        @Override // d60.InterfaceC13973c
        /* renamed from: b */
        public void mo18919b(C13971a token) {
            Intrinsics.checkNotNullParameter(token, "token");
            AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "onActivityResult get access token onResult vkAccessToken: " + token);
            VkUserPlugin.this.getUserInfo(token);
        }
    }

    /* renamed from: com.alibaba.snsauth.user.vk.VkUserPlugin$d */
    public static final class C4510d implements InterfaceC13355s {
        public C4510d() {
        }

        @Override // com.p130vk.api.sdk.InterfaceC13355s
        /* renamed from: a */
        public void mo18920a() {
            AbstractC3653f.m15846b(VkUserPlugin.INSTANCE.m18914a(), "onVKAccessTokenChanged Vk AccessToken is invalid, logout vk account");
            VkUserPlugin.this.logout();
        }
    }

    static {
        String simpleName = VkUserPlugin.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        TAG = simpleName;
        SCOPE = CollectionsKt.listOf(VKScope.EMAIL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getUserInfo(C13971a vkAccessToken) {
        String str = TAG;
        AbstractC3653f.m15846b(str, "getUserInfo begin");
        AbstractC3653f.m15846b(str, "getUserInfo vkAccessToken: " + vkAccessToken);
        C13292VK.m47446f(new C4511a(vkAccessToken), new C4508b());
        AbstractC3653f.m15846b(str, "getUserInfo end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSnsAuthCancelCallback() {
        String pluginName = getPluginName();
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18913c(pluginName);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSnsAuthFailedCallback(SnsAuthErrorInfo errorInfo) {
        errorInfo.from = getPluginName();
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18911a(errorInfo);
        }
        this.mSnsAuthCallback = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onSnsAuthSuccessCallback(VkUserInfo userInfo) {
        InterfaceC20126a interfaceC20126a = this.mSnsAuthCallback;
        if (interfaceC20126a != null) {
            interfaceC20126a.mo18912b(userInfo);
        }
        this.mSnsAuthCallback = null;
    }

    @Override // com.alibaba.snsauth.user.interf.ISnsUserPlugin
    @NotNull
    public String getPluginName() {
        return "vk";
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void initialize(@Nullable Context context) {
        if (context != null) {
            String str = TAG;
            AbstractC3653f.m15846b(str, "initialize begin");
            AbstractC3653f.m15846b(str, "initialize context: " + context);
            C13292VK.m47454r(context);
            AbstractC3653f.m15846b(str, "initialize appId: " + C13292VK.m47453n(context));
            C13292VK.m47445e(this.vkTokenExpiredHandler);
            AbstractC3653f.m15846b(str, "initialize end");
        }
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void logout() {
        if (C13292VK.m47455s()) {
            C13292VK.m47457u();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onActivityResult(int r13, int r14, @org.jetbrains.annotations.Nullable android.content.Intent r15) {
        /*
            r12 = this;
            java.lang.String r0 = com.alibaba.snsauth.user.p064vk.VkUserPlugin.TAG
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "onActivityResult requestCode: "
            r1.append(r2)
            r1.append(r13)
            java.lang.String r3 = " resultCode: "
            r1.append(r3)
            r1.append(r14)
            java.lang.String r4 = " data: "
            r1.append(r4)
            r1.append(r15)
            java.lang.String r1 = r1.toString()
            cc.AbstractC3653f.m15846b(r0, r1)
            r1 = 0
            com.alibaba.snsauth.user.vk.VkUserPlugin$c r8 = new com.alibaba.snsauth.user.vk.VkUserPlugin$c     // Catch: java.lang.Exception -> L3b
            r8.<init>()     // Catch: java.lang.Exception -> L3b
            r10 = 16
            r11 = 0
            r9 = 0
            r5 = r13
            r6 = r14
            r7 = r15
            boolean r13 = com.p130vk.api.sdk.C13292VK.m47459w(r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L38
            goto L57
        L38:
            r0 = move-exception
        L39:
            r13 = r0
            goto L40
        L3b:
            r0 = move-exception
            r5 = r13
            r6 = r14
            r7 = r15
            goto L39
        L40:
            java.lang.String r14 = com.alibaba.snsauth.user.p064vk.VkUserPlugin.TAG
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r0 = "onActivityResult e: "
            r15.append(r0)
            r15.append(r13)
            java.lang.String r13 = r15.toString()
            cc.AbstractC3653f.m15846b(r14, r13)
            r13 = 0
        L57:
            if (r13 != 0) goto Lb4
            java.lang.String r13 = com.alibaba.snsauth.user.p064vk.VkUserPlugin.TAG
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            java.lang.String r15 = "onActivityResult flag == false requestCode: "
            r14.append(r15)
            r14.append(r5)
            r14.append(r3)
            r14.append(r6)
            r14.append(r4)
            r14.append(r7)
            java.lang.String r14 = r14.toString()
            cc.AbstractC3653f.m15846b(r13, r14)
            com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo r13 = new com.alibaba.snsauth.user.bean.internal.SnsAuthErrorInfo
            r13.<init>()
            r14 = 30001(0x7531, float:4.204E-41)
            r13.err_code = r14
            kotlin.jvm.internal.StringCompanionObject r14 = kotlin.jvm.internal.StringCompanionObject.INSTANCE
            java.lang.StringBuilder r14 = new java.lang.StringBuilder
            r14.<init>()
            r14.append(r2)
            r14.append(r5)
            r14.append(r3)
            r14.append(r6)
            java.lang.String r14 = r14.toString()
            r15 = 1
            java.lang.Object[] r0 = new java.lang.Object[r15]
            r0[r1] = r14
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r0, r15)
            java.lang.String r15 = "get token failed %s"
            java.lang.String r14 = java.lang.String.format(r15, r14)
            java.lang.String r15 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r14, r15)
            r13.err_msg = r14
            r12.onSnsAuthFailedCallback(r13)
        Lb4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.snsauth.user.p064vk.VkUserPlugin.onActivityResult(int, int, android.content.Intent):void");
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onDestroy(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbstractC3653f.m15846b(TAG, "onDestroy activity: " + activity);
        C13292VK.m47460x(this.vkTokenExpiredHandler);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onPause(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbstractC3653f.m15846b(TAG, "onPause activity: " + activity);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void onResume(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        AbstractC3653f.m15846b(TAG, "onResume activity: " + activity);
    }

    @Override // com.alibaba.snsauth.user.interf.AbstractSnsUserPlugin, com.alibaba.snsauth.user.interf.ISnsUserPlugin
    public void snsAuthLogin(@NotNull Activity activity, @NotNull InterfaceC20126a callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = TAG;
        AbstractC3653f.m15846b(str, "snsAuthLogin begin");
        AbstractC3653f.m15846b(str, "snsAuthLogin activity: " + activity + " callback: " + callback);
        this.mSnsAuthCallback = callback;
        C13292VK.m47456t(activity, SCOPE);
        AbstractC3653f.m15846b(str, "snsAuthLogin end");
    }
}
