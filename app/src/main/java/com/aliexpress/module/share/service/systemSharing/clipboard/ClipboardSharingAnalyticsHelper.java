package com.aliexpress.module.share.service.systemSharing.clipboard;

import android.content.ClipboardManager;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0007J\u0010\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\f"}, m57991d2 = {"Lcom/aliexpress/module/share/service/systemSharing/clipboard/ClipboardSharingAnalyticsHelper;", "", "<init>", "()V", "currentListener", "Lcom/aliexpress/module/share/service/systemSharing/clipboard/ClipboardChangedListener;", "addClipboardChangesListener", "", "context", "Landroid/content/Context;", "listener", "removeListener", "module-share_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nClipboardSharingAnalyticsHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ClipboardSharingAnalyticsHelper.kt\ncom/aliexpress/module/share/service/systemSharing/clipboard/ClipboardSharingAnalyticsHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
/* loaded from: classes4.dex */
public final class ClipboardSharingAnalyticsHelper {

    @NotNull
    public static final ClipboardSharingAnalyticsHelper INSTANCE = new ClipboardSharingAnalyticsHelper();

    @Nullable
    private static ClipboardChangedListener currentListener;

    private ClipboardSharingAnalyticsHelper() {
    }

    @JvmStatic
    public static final void addClipboardChangesListener(@NotNull Context context, @NotNull ClipboardChangedListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            clipboardManager.removePrimaryClipChangedListener(currentListener);
            currentListener = listener;
            clipboardManager.addPrimaryClipChangedListener(listener);
        }
    }

    @JvmStatic
    public static final void removeListener(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("clipboard");
        ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
        if (clipboardManager != null) {
            ClipboardChangedListener clipboardChangedListener = currentListener;
            if (clipboardChangedListener != null) {
                clipboardManager.removePrimaryClipChangedListener(clipboardChangedListener);
            }
            currentListener = null;
        }
    }
}
