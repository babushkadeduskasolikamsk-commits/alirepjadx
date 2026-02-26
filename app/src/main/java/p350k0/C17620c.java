package p350k0;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import p350k0.AbstractC17618a;

/* renamed from: k0.c */
/* loaded from: classes3.dex */
public class C17620c extends AbstractC17618a {
    @Override // p350k0.AbstractC17618a
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo1228a(Context context, String[] input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", input).setType("*/*");
        Intrinsics.checkNotNullExpressionValue(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
        return type;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public final AbstractC17618a.a mo57479b(Context context, String[] input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return null;
    }

    @Override // p350k0.AbstractC17618a
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Uri mo1229c(int i11, Intent intent) {
        if (i11 != -1) {
            intent = null;
        }
        if (intent != null) {
            return intent.getData();
        }
        return null;
    }
}
