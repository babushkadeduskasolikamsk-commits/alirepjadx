package coil.util;

import android.content.Context;
import coil.disk.InterfaceC3761a;
import kotlin.p369io.FilesKt;

/* renamed from: coil.util.s */
/* loaded from: classes3.dex */
public final class C3835s {

    /* renamed from: a */
    public static final C3835s f13131a = new C3835s();

    /* renamed from: b */
    public static InterfaceC3761a f13132b;

    /* renamed from: a */
    public final synchronized InterfaceC3761a m16570a(Context context) {
        InterfaceC3761a interfaceC3761aM16235a;
        interfaceC3761aM16235a = f13132b;
        if (interfaceC3761aM16235a == null) {
            interfaceC3761aM16235a = new InterfaceC3761a.a().m16236b(FilesKt.resolve(AbstractC3826j.m16541l(context), "image_cache")).m16235a();
            f13132b = interfaceC3761aM16235a;
        }
        return interfaceC3761aM16235a;
    }
}
