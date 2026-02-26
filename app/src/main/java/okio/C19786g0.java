package okio;

import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: okio.g0 */
/* loaded from: classes3.dex */
public final class C19786g0 {

    /* renamed from: h */
    public static final a f58455h = new a(null);

    /* renamed from: a */
    public final byte[] f58456a;

    /* renamed from: b */
    public int f58457b;

    /* renamed from: c */
    public int f58458c;

    /* renamed from: d */
    public boolean f58459d;

    /* renamed from: e */
    public boolean f58460e;

    /* renamed from: f */
    public C19786g0 f58461f;

    /* renamed from: g */
    public C19786g0 f58462g;

    /* renamed from: okio.g0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C19786g0() {
        this.f58456a = new byte[8192];
        this.f58460e = true;
        this.f58459d = false;
    }

    /* renamed from: a */
    public final void m63848a() {
        int i11;
        C19786g0 c19786g0 = this.f58462g;
        if (c19786g0 == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.checkNotNull(c19786g0);
        if (c19786g0.f58460e) {
            int i12 = this.f58458c - this.f58457b;
            C19786g0 c19786g02 = this.f58462g;
            Intrinsics.checkNotNull(c19786g02);
            int i13 = 8192 - c19786g02.f58458c;
            C19786g0 c19786g03 = this.f58462g;
            Intrinsics.checkNotNull(c19786g03);
            if (c19786g03.f58459d) {
                i11 = 0;
            } else {
                C19786g0 c19786g04 = this.f58462g;
                Intrinsics.checkNotNull(c19786g04);
                i11 = c19786g04.f58457b;
            }
            if (i12 > i13 + i11) {
                return;
            }
            C19786g0 c19786g05 = this.f58462g;
            Intrinsics.checkNotNull(c19786g05);
            m63853f(c19786g05, i12);
            m63849b();
            C19788h0.m63856b(this);
        }
    }

    /* renamed from: b */
    public final C19786g0 m63849b() {
        C19786g0 c19786g0 = this.f58461f;
        if (c19786g0 == this) {
            c19786g0 = null;
        }
        C19786g0 c19786g02 = this.f58462g;
        Intrinsics.checkNotNull(c19786g02);
        c19786g02.f58461f = this.f58461f;
        C19786g0 c19786g03 = this.f58461f;
        Intrinsics.checkNotNull(c19786g03);
        c19786g03.f58462g = this.f58462g;
        this.f58461f = null;
        this.f58462g = null;
        return c19786g0;
    }

    /* renamed from: c */
    public final C19786g0 m63850c(C19786g0 segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        segment.f58462g = this;
        segment.f58461f = this.f58461f;
        C19786g0 c19786g0 = this.f58461f;
        Intrinsics.checkNotNull(c19786g0);
        c19786g0.f58462g = segment;
        this.f58461f = segment;
        return segment;
    }

    /* renamed from: d */
    public final C19786g0 m63851d() {
        this.f58459d = true;
        return new C19786g0(this.f58456a, this.f58457b, this.f58458c, true, false);
    }

    /* renamed from: e */
    public final C19786g0 m63852e(int i11) {
        C19786g0 c19786g0M63857c;
        if (i11 <= 0 || i11 > this.f58458c - this.f58457b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i11 >= 1024) {
            c19786g0M63857c = m63851d();
        } else {
            c19786g0M63857c = C19788h0.m63857c();
            byte[] bArr = this.f58456a;
            byte[] bArr2 = c19786g0M63857c.f58456a;
            int i12 = this.f58457b;
            ArraysKt.copyInto$default(bArr, bArr2, 0, i12, i12 + i11, 2, (Object) null);
        }
        c19786g0M63857c.f58458c = c19786g0M63857c.f58457b + i11;
        this.f58457b += i11;
        C19786g0 c19786g0 = this.f58462g;
        Intrinsics.checkNotNull(c19786g0);
        c19786g0.m63850c(c19786g0M63857c);
        return c19786g0M63857c;
    }

    /* renamed from: f */
    public final void m63853f(C19786g0 sink, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (!sink.f58460e) {
            throw new IllegalStateException("only owner can write");
        }
        int i12 = sink.f58458c;
        if (i12 + i11 > 8192) {
            if (sink.f58459d) {
                throw new IllegalArgumentException();
            }
            int i13 = sink.f58457b;
            if ((i12 + i11) - i13 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f58456a;
            ArraysKt.copyInto$default(bArr, bArr, 0, i13, i12, 2, (Object) null);
            sink.f58458c -= sink.f58457b;
            sink.f58457b = 0;
        }
        byte[] bArr2 = this.f58456a;
        byte[] bArr3 = sink.f58456a;
        int i14 = sink.f58458c;
        int i15 = this.f58457b;
        ArraysKt.copyInto(bArr2, bArr3, i14, i15, i15 + i11);
        sink.f58458c += i11;
        this.f58457b += i11;
    }

    public C19786g0(byte[] data, int i11, int i12, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f58456a = data;
        this.f58457b = i11;
        this.f58458c = i12;
        this.f58459d = z11;
        this.f58460e = z12;
    }
}
