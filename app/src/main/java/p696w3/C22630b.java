package p696w3;

import android.content.Context;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w3.b */
/* loaded from: classes3.dex */
public final class C22630b {

    /* renamed from: a */
    public static final C22630b f67266a = new C22630b();

    /* renamed from: a */
    public final Object m72055a(Context context, String tag, Function1 manager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            return manager.invoke(context);
        } catch (NoClassDefFoundError unused) {
            C22629a.f67263a.m72052b();
            return null;
        }
    }
}
