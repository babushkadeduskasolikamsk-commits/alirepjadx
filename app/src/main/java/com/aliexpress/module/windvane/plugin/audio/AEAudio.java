package com.aliexpress.module.windvane.plugin.audio;

import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.windvane.plugin.audio.AEAudio;
import com.p125uc.webview.export.internal.interfaces.IWaStat;
import com.p125uc.webview.export.media.MessageID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p028b0.AbstractC3127a;
import p227fu.C14548b;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 *2\u00020\u0001:\u0001+B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u000f\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ-\u0010!\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u000e2\b\u0010 \u001a\u0004\u0018\u00010\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0014¢\u0006\u0004\b!\u0010\"J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020#H\u0016¢\u0006\u0004\b&\u0010%J\u000f\u0010'\u001a\u00020#H\u0016¢\u0006\u0004\b'\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010(R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010)¨\u0006,"}, m57991d2 = {"Lcom/aliexpress/module/windvane/plugin/audio/AEAudio;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "Lfu/b;", "recorder", "Ljava/util/concurrent/ExecutorService;", "executor", "<init>", "(Lfu/b;Ljava/util/concurrent/ExecutorService;)V", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "callback", "", "handleAudioPermissionRequest", "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "isGranted", "", "makePermissionResponse", "(Z)Ljava/lang/String;", "handleNoiseLevel", "makeUnPermittedNoiseResponse", "()Ljava/lang/String;", "", AEAudio.KEY_DECIBELS, "makeSuccessNoiseResponse", "(D)Ljava/lang/String;", "", "code", "makeNoiseResponse", "(ID)Ljava/lang/String;", "message", "makeErrorMessage", "(Ljava/lang/String;)Ljava/lang/String;", "action", "params", "execute", "(Ljava/lang/String;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;)Z", "", "onResume", "()V", MessageID.onPause, "onDestroy", "Lfu/b;", "Ljava/util/concurrent/ExecutorService;", "Companion", "a", "module-windvane_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nAEAudio.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AEAudio.kt\ncom/aliexpress/module/windvane/plugin/audio/AEAudio\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,119:1\n1#2:120\n*E\n"})
/* loaded from: classes.dex */
public final class AEAudio extends WVApiPlugin {
    private static final int CODE_OK = 200;
    private static final int CODE_UNPERMITTED = 403;

    @NotNull
    private static final String KEY_DECIBELS = "decibels";

    @NotNull
    private static final String KEY_MESSAGE = "message";

    @NotNull
    private static final String KEY_RESULT = "result";

    @NotNull
    private static final String KEY_RESULT_CODE = "result";

    @NotNull
    private final ExecutorService executor;

    @NotNull
    private final C14548b recorder;

    public AEAudio() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final boolean handleAudioPermissionRequest(final WVCallBackContext callback) {
        AbstractC3127a.m14571b(this.mContext, new String[]{"android.permission.RECORD_AUDIO"}).m14582h(new Runnable() { // from class: eu.b
            @Override // java.lang.Runnable
            public final void run() {
                AEAudio.handleAudioPermissionRequest$lambda$0(callback, this);
            }
        }).m14581g(new Runnable() { // from class: eu.c
            @Override // java.lang.Runnable
            public final void run() {
                AEAudio.handleAudioPermissionRequest$lambda$1(callback, this);
            }
        }).m14578d();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAudioPermissionRequest$lambda$0(WVCallBackContext wVCallBackContext, AEAudio aEAudio) {
        if (wVCallBackContext != null) {
            wVCallBackContext.success(aEAudio.makePermissionResponse(true));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleAudioPermissionRequest$lambda$1(WVCallBackContext wVCallBackContext, AEAudio aEAudio) {
        if (wVCallBackContext != null) {
            wVCallBackContext.error(aEAudio.makePermissionResponse(false));
        }
    }

    private final boolean handleNoiseLevel(final WVCallBackContext callback) {
        if (ContextCompat.m6897a(this.mContext, "android.permission.RECORD_AUDIO") == 0) {
            this.executor.submit(new Runnable() { // from class: eu.a
                @Override // java.lang.Runnable
                public final void run() {
                    AEAudio.handleNoiseLevel$lambda$3(this.f42218a, callback);
                }
            });
            return true;
        }
        if (callback != null) {
            callback.error(makeUnPermittedNoiseResponse());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void handleNoiseLevel$lambda$3(AEAudio aEAudio, WVCallBackContext wVCallBackContext) {
        double dM51104b = aEAudio.recorder.m51104b();
        if (wVCallBackContext != null) {
            wVCallBackContext.success(aEAudio.makeSuccessNoiseResponse(dM51104b));
        }
    }

    private final String makeErrorMessage(String message) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("message", (Object) message);
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String makeNoiseResponse(int code, double decibels) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(KEY_DECIBELS, (Object) Double.valueOf(decibels));
        jSONObject.put(IWaStat.KEY_VERIFY_RESULT, (Object) Integer.valueOf(code));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String makePermissionResponse(boolean isGranted) {
        int i11 = isGranted ? 200 : 403;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(IWaStat.KEY_VERIFY_RESULT, (Object) Integer.valueOf(i11));
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final String makeSuccessNoiseResponse(double decibels) {
        return makeNoiseResponse(200, decibels);
    }

    private final String makeUnPermittedNoiseResponse() {
        return makeNoiseResponse(403, 0.0d);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual("requestAudioPermission", action)) {
            return handleAudioPermissionRequest(callback);
        }
        if (Intrinsics.areEqual("getNoiseLevel", action)) {
            return handleNoiseLevel(callback);
        }
        return false;
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin, com.uc.webview.export.extension.IEmbedViewContainer.OnStateChangedListener
    public void onDestroy() {
        this.recorder.m51106d();
        this.executor.shutdown();
        super.onDestroy();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onPause() {
        this.recorder.m51108g();
        super.onPause();
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onResume() {
        super.onResume();
        this.recorder.m51107e();
    }

    public /* synthetic */ AEAudio(C14548b c14548b, ExecutorService executorService, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new C14548b() : c14548b, (i11 & 2) != 0 ? Executors.newSingleThreadExecutor() : executorService);
    }

    public AEAudio(@NotNull C14548b recorder, @NotNull ExecutorService executor) {
        Intrinsics.checkNotNullParameter(recorder, "recorder");
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.recorder = recorder;
        this.executor = executor;
    }
}
