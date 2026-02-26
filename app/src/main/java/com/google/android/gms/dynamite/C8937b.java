package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* renamed from: com.google.android.gms.dynamite.b */
/* loaded from: classes.dex */
public final class C8937b implements DynamiteModule.InterfaceC8935a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8935a
    /* renamed from: a */
    public final DynamiteModule.InterfaceC8935a.b mo34218a(Context context, String str, DynamiteModule.InterfaceC8935a.a aVar) {
        DynamiteModule.InterfaceC8935a.b bVar = new DynamiteModule.InterfaceC8935a.b();
        int iMo34219a = aVar.mo34219a(context, str, true);
        bVar.f28399b = iMo34219a;
        if (iMo34219a != 0) {
            bVar.f28400c = 1;
            return bVar;
        }
        int iMo34220b = aVar.mo34220b(context, str);
        bVar.f28398a = iMo34220b;
        if (iMo34220b != 0) {
            bVar.f28400c = -1;
        }
        return bVar;
    }
}
