package p323j6;

import android.net.Uri;
import coil.request.C3799k;
import coil.util.AbstractC3826j;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: j6.c */
/* loaded from: classes3.dex */
public final class C17439c implements InterfaceC17438b {
    @Override // p323j6.InterfaceC17438b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo56974a(Uri uri, C3799k c3799k) {
        if (!Intrinsics.areEqual(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(uri);
        sb2.append('-');
        sb2.append(AbstractC3826j.m16539j(c3799k.m16449g().getResources().getConfiguration()));
        return sb2.toString();
    }
}
