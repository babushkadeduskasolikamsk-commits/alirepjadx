package p323j6;

import coil.request.C3799k;
import java.io.File;

/* renamed from: j6.a */
/* loaded from: classes3.dex */
public final class C17437a implements InterfaceC17438b {

    /* renamed from: a */
    public final boolean f50452a;

    public C17437a(boolean z11) {
        this.f50452a = z11;
    }

    @Override // p323j6.InterfaceC17438b
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public String mo56974a(File file, C3799k c3799k) {
        if (!this.f50452a) {
            return file.getPath();
        }
        return file.getPath() + ':' + file.lastModified();
    }
}
