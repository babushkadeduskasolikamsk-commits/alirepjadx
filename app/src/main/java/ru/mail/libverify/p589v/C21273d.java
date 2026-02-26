package ru.mail.libverify.p589v;

import hh0.AbstractC15131a;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import zg0.C23408a;

/* renamed from: ru.mail.libverify.v.d */
/* loaded from: classes6.dex */
public final class C21273d {

    /* renamed from: a */
    public final OutputStream f63108a;

    /* renamed from: b */
    public final /* synthetic */ OutputStream f63109b;

    /* renamed from: c */
    public final /* synthetic */ C23408a.c f63110c;

    /* renamed from: d */
    public final /* synthetic */ C23408a f63111d;

    /* renamed from: e */
    public final /* synthetic */ String f63112e;

    /* renamed from: f */
    public final /* synthetic */ String f63113f;

    public C21273d(OutputStream outputStream, C23408a.c cVar, C23408a c23408a, String str, String str2) {
        this.f63109b = outputStream;
        this.f63110c = cVar;
        this.f63111d = c23408a;
        this.f63112e = str;
        this.f63113f = str2;
        this.f63108a = outputStream;
    }

    /* renamed from: a */
    public final void m68356a() throws IOException {
        this.f63110c.m74106d();
        try {
            this.f63109b.close();
            AbstractC15131a.m52863l("DiskCache", "Drop cache item result: %s for key: %s", Boolean.valueOf(this.f63111d.m74101c0(this.f63112e)), this.f63112e);
        } catch (IOException e11) {
            AbstractC15131a.m52860i("DiskCache", e11, "Failed to close cache item stream for key: %s", this.f63112e);
        }
    }

    /* renamed from: b */
    public final InputStream m68357b() throws IOException {
        try {
            this.f63109b.close();
            this.f63110c.m74107e();
            this.f63111d.m74094E();
            AbstractC15131a.m52863l("DiskCache", "Item cached for key: %s", this.f63112e);
            C23408a.e eVarM74096I = this.f63111d.m74096I(this.f63113f);
            if (eVarM74096I != null) {
                return eVarM74096I.m74117a();
            }
            return null;
        } catch (IOException e11) {
            AbstractC15131a.m52860i("DiskCache", e11, "Failed to commit cache item for key: %s", this.f63112e);
            m68356a();
            return null;
        }
    }

    /* renamed from: c */
    public final OutputStream m68358c() {
        return this.f63108a;
    }
}
