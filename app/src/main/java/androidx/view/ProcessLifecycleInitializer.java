package androidx.view;

import android.content.Context;
import androidx.view.C2149g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p177e4.C14141a;
import p177e4.InterfaceC14142b;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\b\u0001\u0012\u0006\u0012\u0002\b\u00030\u00010\n0\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m57991d2 = {"Landroidx/lifecycle/ProcessLifecycleInitializer;", "Le4/b;", "Landroidx/lifecycle/v;", "<init>", "()V", "Landroid/content/Context;", "context", "c", "(Landroid/content/Context;)Landroidx/lifecycle/v;", "", "Ljava/lang/Class;", "b", "()Ljava/util/List;", "lifecycle-process_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements InterfaceC14142b {
    @Override // p177e4.InterfaceC14142b
    /* renamed from: b */
    public List mo9204b() {
        return CollectionsKt.emptyList();
    }

    @Override // p177e4.InterfaceC14142b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2178v mo9203a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C14141a c14141aM50063e = C14141a.m50063e(context);
        Intrinsics.checkNotNullExpressionValue(c14141aM50063e, "getInstance(context)");
        if (!c14141aM50063e.m50069g(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        C2170r.m10415a(context);
        C2149g0.b bVar = C2149g0.f7810i;
        bVar.m10349b(context);
        return bVar.m10348a();
    }
}
