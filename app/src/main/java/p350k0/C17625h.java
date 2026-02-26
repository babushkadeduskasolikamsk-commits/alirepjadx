package p350k0;

import android.content.Context;
import android.content.Intent;
import androidx.view.result.ActivityResult;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k0.h */
/* loaded from: classes.dex */
public final class C17625h extends AbstractC17618a {

    /* renamed from: a */
    public static final a f50818a = new a(null);

    /* renamed from: k0.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, Intent input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return input;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public ActivityResult mo1229c(int i11, Intent intent) {
        return new ActivityResult(i11, intent);
    }
}
