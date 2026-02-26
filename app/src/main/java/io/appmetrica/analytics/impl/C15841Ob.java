package io.appmetrica.analytics.impl;

import android.annotation.TargetApi;
import android.content.Context;
import io.appmetrica.analytics.coreapi.internal.annotations.DoNotInline;
import java.io.File;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@DoNotInline
@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\t¨\u0006\r"}, m57991d2 = {"Lio/appmetrica/analytics/impl/Ob;", "Lio/appmetrica/analytics/impl/J6;", "Landroid/content/Context;", "context", "", "simpleName", "Ljava/io/File;", "a", "Lio/appmetrica/analytics/impl/ig;", "Lio/appmetrica/analytics/impl/ig;", "relativePathFormer", "<init>", "(Lio/appmetrica/analytics/impl/ig;)V", "analytics_binaryProdRelease"}, m57992k = 1, m57993mv = {1, 6, 0})
@TargetApi(21)
/* renamed from: io.appmetrica.analytics.impl.Ob */
/* loaded from: classes6.dex */
public final class C15841Ob implements InterfaceC15716J6 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC16334ig relativePathFormer;

    public C15841Ob(@NotNull InterfaceC16334ig interfaceC16334ig) {
        this.relativePathFormer = interfaceC16334ig;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15716J6
    @NotNull
    /* renamed from: a */
    public File mo53920a(@NotNull Context context, @NotNull String simpleName) {
        return new File(context.getNoBackupFilesDir(), this.relativePathFormer.mo53827a(simpleName));
    }
}
