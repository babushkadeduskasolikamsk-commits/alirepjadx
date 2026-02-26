package com.google.android.gms.dynamite;

import android.content.Context;
import com.google.android.gms.dynamite.DynamiteModule;

/* renamed from: com.google.android.gms.dynamite.d */
/* loaded from: classes.dex */
public final class C8939d implements DynamiteModule.InterfaceC8935a {
    @Override // com.google.android.gms.dynamite.DynamiteModule.InterfaceC8935a
    /* renamed from: a */
    public final DynamiteModule.InterfaceC8935a.b mo34218a(Context context, String str, DynamiteModule.InterfaceC8935a.a aVar) {
        DynamiteModule.InterfaceC8935a.b bVar = new DynamiteModule.InterfaceC8935a.b();
        int iMo34219a = aVar.mo34219a(context, str, false);
        bVar.f28399b = iMo34219a;
        bVar.f28400c = iMo34219a != 0 ? 1 : 0;
        return bVar;
    }
}
