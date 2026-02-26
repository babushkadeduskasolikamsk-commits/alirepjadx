package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.InterfaceC8365s;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8337b;
import com.bumptech.glide.load.engine.bitmap_recycle.InterfaceC8339d;
import com.bumptech.glide.load.resource.bitmap.C8414q;
import java.io.IOException;
import java.io.InputStream;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import tv.C21938d;
import tv.C21943i;

/* renamed from: com.bumptech.glide.load.resource.bitmap.c0 */
/* loaded from: classes.dex */
public class C8398c0 implements InterfaceC14302f {

    /* renamed from: a */
    public final C8414q f25933a;

    /* renamed from: b */
    public final InterfaceC8337b f25934b;

    /* renamed from: com.bumptech.glide.load.resource.bitmap.c0$a */
    /* loaded from: classes4.dex */
    public static class a implements C8414q.b {

        /* renamed from: a */
        public final RecyclableBufferedInputStream f25935a;

        /* renamed from: b */
        public final C21938d f25936b;

        public a(RecyclableBufferedInputStream recyclableBufferedInputStream, C21938d c21938d) {
            this.f25935a = recyclableBufferedInputStream;
            this.f25936b = c21938d;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C8414q.b
        /* renamed from: a */
        public void mo31671a(InterfaceC8339d interfaceC8339d, Bitmap bitmap) throws IOException {
            IOException iOExceptionM70038a = this.f25936b.m70038a();
            if (iOExceptionM70038a != null) {
                if (bitmap == null) {
                    throw iOExceptionM70038a;
                }
                interfaceC8339d.mo31455b(bitmap);
                throw iOExceptionM70038a;
            }
        }

        @Override // com.bumptech.glide.load.resource.bitmap.C8414q.b
        /* renamed from: b */
        public void mo31672b() {
            this.f25935a.m31635b();
        }
    }

    public C8398c0(C8414q c8414q, InterfaceC8337b interfaceC8337b) {
        this.f25933a = c8414q;
        this.f25934b = interfaceC8337b;
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC8365s mo31647b(InputStream inputStream, int i11, int i12, C14301e c14301e) {
        RecyclableBufferedInputStream recyclableBufferedInputStream;
        boolean z11;
        if (inputStream instanceof RecyclableBufferedInputStream) {
            recyclableBufferedInputStream = (RecyclableBufferedInputStream) inputStream;
            z11 = false;
        } else {
            recyclableBufferedInputStream = new RecyclableBufferedInputStream(inputStream, this.f25934b);
            z11 = true;
        }
        C21938d c21938dM70037b = C21938d.m70037b(recyclableBufferedInputStream);
        try {
            InterfaceC8365s interfaceC8365sM31727f = this.f25933a.m31727f(new C21943i(c21938dM70037b), i11, i12, c14301e, new a(recyclableBufferedInputStream, c21938dM70037b));
            c21938dM70037b.m70039c();
            if (z11) {
                recyclableBufferedInputStream.m31636c();
            }
            return interfaceC8365sM31727f;
        } finally {
        }
    }

    @Override // p197ev.InterfaceC14302f
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo31646a(InputStream inputStream, C14301e c14301e) {
        return this.f25933a.m31731p(inputStream);
    }
}
