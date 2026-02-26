package ru.mail.libverify.p589v;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import bg0.C3383d;
import f90.InterfaceC14459a;
import hh0.AbstractC15131a;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ru.mail.libverify.p588t.InterfaceC21267y;

/* renamed from: ru.mail.libverify.v.i */
/* loaded from: classes6.dex */
public final class C21278i {

    /* renamed from: a */
    public final String f63119a;

    /* renamed from: b */
    public final InterfaceC14459a f63120b;

    /* renamed from: c */
    public boolean f63121c;

    public C21278i(String str, InterfaceC14459a interfaceC14459a) {
        this.f63119a = str;
        this.f63120b = interfaceC14459a;
    }

    /* renamed from: a */
    public final Bitmap m68360a(InputStream inputStream) throws IOException {
        AbstractC15131a.m52863l("ImageDownloadTask", "Decode from stream: %s for url: %s", inputStream, this.f63119a);
        if (inputStream.available() == 0) {
            if (inputStream.markSupported()) {
                inputStream.reset();
            } else if (inputStream instanceof FileInputStream) {
                inputStream.close();
                inputStream = ((InterfaceC21271b) this.f63120b.get()).mo68353a(this.f63119a);
            }
        }
        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream(inputStream);
        if (bitmapDecodeStream != null) {
            return bitmapDecodeStream;
        }
        throw new IOException("Can't decode an image from url: " + this.f63119a);
    }

    /* renamed from: b */
    public final Bitmap m68361b(InterfaceC21267y interfaceC21267y) {
        if (this.f63121c) {
            return null;
        }
        this.f63121c = true;
        if (StringsKt.isBlank(this.f63119a)) {
            this.f63121c = false;
            throw new IllegalArgumentException("Content url empty");
        }
        try {
            InputStream inputStreamM49646i = new C3383d(interfaceC21267y, this.f63120b, this.f63119a, "SmsCodeNotification").mo749i().m49646i();
            if (inputStreamM49646i == null) {
                throw new Throwable("Failed to read response.");
            }
            this.f63121c = false;
            return m68360a(inputStreamM49646i);
        } catch (Throwable th2) {
            th2.printStackTrace();
            AbstractC15131a.m52860i("ImageDownloadTask", th2, "Failed execute request for %s", this.f63119a);
            this.f63121c = false;
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return Intrinsics.areEqual(C21278i.class, obj != null ? obj.getClass() : null) && Intrinsics.areEqual(this.f63119a, ((C21278i) obj).f63119a);
    }

    public final int hashCode() {
        return this.f63119a.hashCode();
    }
}
