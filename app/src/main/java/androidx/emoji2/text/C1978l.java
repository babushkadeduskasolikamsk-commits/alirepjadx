package androidx.emoji2.text;

import android.graphics.Typeface;
import android.util.SparseArray;
import androidx.core.os.AbstractC1597o;
import androidx.core.util.AbstractC1614i;
import androidx.emoji2.text.flatbuffer.C1971b;
import java.nio.ByteBuffer;

/* renamed from: androidx.emoji2.text.l */
/* loaded from: classes.dex */
public final class C1978l {

    /* renamed from: a */
    public final C1971b f7062a;

    /* renamed from: b */
    public final char[] f7063b;

    /* renamed from: c */
    public final a f7064c = new a(1024);

    /* renamed from: d */
    public final Typeface f7065d;

    /* renamed from: androidx.emoji2.text.l$a */
    public static class a {

        /* renamed from: a */
        public final SparseArray f7066a;

        /* renamed from: b */
        public TypefaceEmojiRasterizer f7067b;

        public a() {
            this(1);
        }

        /* renamed from: a */
        public a m9315a(int i11) {
            SparseArray sparseArray = this.f7066a;
            if (sparseArray == null) {
                return null;
            }
            return (a) sparseArray.get(i11);
        }

        /* renamed from: b */
        public final TypefaceEmojiRasterizer m9316b() {
            return this.f7067b;
        }

        /* renamed from: c */
        public void m9317c(TypefaceEmojiRasterizer typefaceEmojiRasterizer, int i11, int i12) {
            a aVarM9315a = m9315a(typefaceEmojiRasterizer.m9212b(i11));
            if (aVarM9315a == null) {
                aVarM9315a = new a();
                this.f7066a.put(typefaceEmojiRasterizer.m9212b(i11), aVarM9315a);
            }
            if (i12 > i11) {
                aVarM9315a.m9317c(typefaceEmojiRasterizer, i11 + 1, i12);
            } else {
                aVarM9315a.f7067b = typefaceEmojiRasterizer;
            }
        }

        public a(int i11) {
            this.f7066a = new SparseArray(i11);
        }
    }

    public C1978l(Typeface typeface, C1971b c1971b) {
        this.f7065d = typeface;
        this.f7062a = c1971b;
        this.f7063b = new char[c1971b.m9259k() * 2];
        m9308a(c1971b);
    }

    /* renamed from: b */
    public static C1978l m9307b(Typeface typeface, ByteBuffer byteBuffer) {
        try {
            AbstractC1597o.m7098a("EmojiCompat.MetadataRepo.create");
            return new C1978l(typeface, AbstractC1977k.m9300b(byteBuffer));
        } finally {
            AbstractC1597o.m7099b();
        }
    }

    /* renamed from: a */
    public final void m9308a(C1971b c1971b) {
        int iM9259k = c1971b.m9259k();
        for (int i11 = 0; i11 < iM9259k; i11++) {
            TypefaceEmojiRasterizer typefaceEmojiRasterizer = new TypefaceEmojiRasterizer(this, i11);
            Character.toChars(typefaceEmojiRasterizer.m9216f(), this.f7063b, i11 * 2);
            m9314h(typefaceEmojiRasterizer);
        }
    }

    /* renamed from: c */
    public char[] m9309c() {
        return this.f7063b;
    }

    /* renamed from: d */
    public C1971b m9310d() {
        return this.f7062a;
    }

    /* renamed from: e */
    public int m9311e() {
        return this.f7062a.m9260l();
    }

    /* renamed from: f */
    public a m9312f() {
        return this.f7064c;
    }

    /* renamed from: g */
    public Typeface m9313g() {
        return this.f7065d;
    }

    /* renamed from: h */
    public void m9314h(TypefaceEmojiRasterizer typefaceEmojiRasterizer) {
        AbstractC1614i.m7169h(typefaceEmojiRasterizer, "emoji metadata cannot be null");
        AbstractC1614i.m7163b(typefaceEmojiRasterizer.m9213c() > 0, "invalid metadata codepoint length");
        this.f7064c.m9317c(typefaceEmojiRasterizer, 0, typefaceEmojiRasterizer.m9213c() - 1);
    }
}
