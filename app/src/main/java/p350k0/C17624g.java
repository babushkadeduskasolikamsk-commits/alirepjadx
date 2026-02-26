package p350k0;

import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: k0.g */
/* loaded from: classes3.dex */
public final class C17624g extends AbstractC17618a {
    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return C17623f.f50817a.m57501a(new String[]{input});
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC17618a.a mo57479b(Context context, String input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (ContextCompat.m6897a(context, input) == 0) {
            return new AbstractC17618a.a(Boolean.TRUE);
        }
        return null;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Boolean mo1229c(int i11, Intent intent) {
        if (intent == null || i11 != -1) {
            return Boolean.FALSE;
        }
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        boolean z11 = false;
        if (intArrayExtra != null) {
            int length = intArrayExtra.length;
            int i12 = 0;
            while (true) {
                if (i12 >= length) {
                    break;
                }
                if (intArrayExtra[i12] == 0) {
                    z11 = true;
                    break;
                }
                i12++;
            }
        }
        return Boolean.valueOf(z11);
    }
}
