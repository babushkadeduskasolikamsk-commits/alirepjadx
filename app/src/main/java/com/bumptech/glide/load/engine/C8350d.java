package com.bumptech.glide.load.engine;

import java.io.File;
import p197ev.C14301e;
import p197ev.InterfaceC14297a;
import p249gv.InterfaceC14963a;

/* renamed from: com.bumptech.glide.load.engine.d */
/* loaded from: classes.dex */
public class C8350d implements InterfaceC14963a.b {

    /* renamed from: a */
    public final InterfaceC14297a f25744a;

    /* renamed from: b */
    public final Object f25745b;

    /* renamed from: c */
    public final C14301e f25746c;

    public C8350d(InterfaceC14297a interfaceC14297a, Object obj, C14301e c14301e) {
        this.f25744a = interfaceC14297a;
        this.f25745b = obj;
        this.f25746c = c14301e;
    }

    @Override // p249gv.InterfaceC14963a.b
    /* renamed from: a */
    public boolean mo31514a(File file) {
        return this.f25744a.encode(this.f25745b, file, this.f25746c);
    }
}
