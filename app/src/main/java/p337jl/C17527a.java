package p337jl;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: jl.a */
/* loaded from: classes.dex */
public final class C17527a {

    /* renamed from: a */
    public final String f50642a;

    /* renamed from: b */
    public final SharedPreferences f50643b;

    public C17527a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f50642a = "profile_app_storage";
        this.f50643b = context.getSharedPreferences("profile_app_storage", 0);
    }

    /* renamed from: a */
    public final SharedPreferences m57261a() {
        SharedPreferences sharedPreferences = this.f50643b;
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "sharedPreferences");
        return sharedPreferences;
    }
}
