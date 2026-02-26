package androidx.view;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.InterfaceC18512v1;

/* loaded from: classes.dex */
public abstract class LifecycleCoroutineScope implements InterfaceC18448n0 {
    /* renamed from: a */
    public abstract Lifecycle mo10265a();

    /* renamed from: c */
    public final InterfaceC18512v1 m10266c(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return AbstractC18431j.m59116d(this, null, null, new LifecycleCoroutineScope$launchWhenCreated$1(this, block, null), 3, null);
    }

    /* renamed from: d */
    public final InterfaceC18512v1 m10267d(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return AbstractC18431j.m59116d(this, null, null, new LifecycleCoroutineScope$launchWhenResumed$1(this, block, null), 3, null);
    }

    /* renamed from: f */
    public final InterfaceC18512v1 m10268f(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return AbstractC18431j.m59116d(this, null, null, new LifecycleCoroutineScope$launchWhenStarted$1(this, block, null), 3, null);
    }
}
