package p697w4;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w4.a */
/* loaded from: classes.dex */
public final class C22647a {

    /* renamed from: a */
    public static final C22647a f67338a = new C22647a();

    /* renamed from: a */
    public final String m72162a() {
        String processName = Application.getProcessName();
        Intrinsics.checkNotNullExpressionValue(processName, "getProcessName()");
        return processName;
    }
}
