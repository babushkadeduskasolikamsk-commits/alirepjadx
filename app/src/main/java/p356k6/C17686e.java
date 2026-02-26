package p356k6;

import android.content.Context;
import android.net.Uri;
import coil.request.C3799k;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: k6.e */
/* loaded from: classes3.dex */
public final class C17686e implements InterfaceC17685d {
    @Override // p356k6.InterfaceC17685d
    /* renamed from: a */
    public /* bridge */ /* synthetic */ Object mo57607a(Object obj, C3799k c3799k) {
        return m57613c(((Number) obj).intValue(), c3799k);
    }

    /* renamed from: b */
    public final boolean m57612b(int i11, Context context) {
        return context.getResources().getResourceEntryName(i11) != null;
    }

    /* renamed from: c */
    public Uri m57613c(int i11, C3799k c3799k) {
        if (!m57612b(i11, c3799k.m16449g())) {
            return null;
        }
        Uri uri = Uri.parse("android.resource://" + c3799k.m16449g().getPackageName() + '/' + i11);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        return uri;
    }
}
