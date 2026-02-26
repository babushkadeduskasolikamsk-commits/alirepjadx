package p537qz;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.api.AbstractC8910d;
import com.google.android.gms.common.api.C8907a;
import d00.C13883d;
import java.util.Collections;
import java.util.List;
import p763xz.C23060h;

/* renamed from: qz.e */
/* loaded from: classes5.dex */
public final class C20562e extends C8907a.a {
    @Override // com.google.android.gms.common.api.C8907a.e
    /* renamed from: a */
    public final /* bridge */ /* synthetic */ List mo34021a(Object obj) {
        GoogleSignInOptions googleSignInOptions = (GoogleSignInOptions) obj;
        return googleSignInOptions == null ? Collections.EMPTY_LIST : googleSignInOptions.m33946d0();
    }

    @Override // com.google.android.gms.common.api.C8907a.a
    /* renamed from: d */
    public final /* synthetic */ C8907a.f mo34020d(Context context, Looper looper, C13883d c13883d, Object obj, AbstractC8910d.b bVar, AbstractC8910d.c cVar) {
        return new C23060h(context, looper, c13883d, (GoogleSignInOptions) obj, bVar, cVar);
    }
}
