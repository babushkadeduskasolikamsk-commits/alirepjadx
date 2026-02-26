package coil.fetch;

import android.webkit.MimeTypeMap;
import coil.ImageLoader;
import coil.decode.AbstractC3752p;
import coil.decode.DataSource;
import coil.fetch.InterfaceC3773h;
import coil.request.C3799k;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.p369io.FilesKt;
import okio.C19778c0;

/* renamed from: coil.fetch.i */
/* loaded from: classes3.dex */
public final class C3774i implements InterfaceC3773h {

    /* renamed from: a */
    public final File f12868a;

    /* renamed from: coil.fetch.i$a */
    public static final class a implements InterfaceC3773h.a {
        @Override // coil.fetch.InterfaceC3773h.a
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public InterfaceC3773h mo16264a(File file, C3799k c3799k, ImageLoader imageLoader) {
            return new C3774i(file);
        }
    }

    public C3774i(File file) {
        this.f12868a = file;
    }

    @Override // coil.fetch.InterfaceC3773h
    /* renamed from: a */
    public Object mo16249a(Continuation continuation) {
        return new C3776k(AbstractC3752p.m16172d(C19778c0.a.m63769d(C19778c0.f58428b, this.f12868a, false, 1, null), null, null, null, 14, null), MimeTypeMap.getSingleton().getMimeTypeFromExtension(FilesKt.getExtension(this.f12868a)), DataSource.DISK);
    }
}
