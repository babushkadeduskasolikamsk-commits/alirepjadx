package com.p117my.tracker.obfuscated;

import android.location.Location;
import com.p117my.tracker.MyTracker;
import com.p117my.tracker.obfuscated.AbstractC12719t;
import com.p117my.tracker.obfuscated.C12645c;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: com.my.tracker.obfuscated.n0 */
/* loaded from: classes5.dex */
public final class C12696n0 implements AbstractC12719t.a {

    /* renamed from: a */
    final a f38105a;

    /* renamed from: b */
    final r f38106b;

    /* renamed from: c */
    final k f38107c;

    /* renamed from: d */
    final m f38108d;

    /* renamed from: e */
    final n f38109e;

    /* renamed from: f */
    final q f38110f;

    /* renamed from: g */
    final l f38111g;

    /* renamed from: h */
    final List<p> f38112h;

    /* renamed from: i */
    final ByteArrayOutputStream f38113i;

    /* renamed from: j */
    final ByteArrayOutputStream f38114j;

    /* renamed from: k */
    String f38115k;

    /* renamed from: l */
    byte[] f38116l;

    /* renamed from: m */
    Map<String, String> f38117m;

    /* renamed from: n */
    long f38118n;

    /* renamed from: o */
    long f38119o;

    /* renamed from: p */
    int f38120p;

    /* renamed from: com.my.tracker.obfuscated.n0$a */
    public static final class a extends p {

        /* renamed from: b */
        final C23701a f38121b;

        /* renamed from: c */
        String f38122c;

        /* renamed from: d */
        String f38123d;

        /* renamed from: e */
        String f38124e;

        /* renamed from: f */
        String f38125f;

        /* renamed from: com.my.tracker.obfuscated.n0$a$a, reason: collision with other inner class name */
        public static final class C23701a {

            /* renamed from: a */
            String f38126a;

            /* renamed from: b */
            long f38127b = -1;

            /* renamed from: a */
            public void m46335a(ByteArrayOutputStream byteArrayOutputStream) {
                C12704p0.m46360a(1, this.f38126a, byteArrayOutputStream);
                long j11 = this.f38127b;
                if (j11 != -1) {
                    C12704p0.m46357a(2, j11, (OutputStream) byteArrayOutputStream);
                }
            }
        }

        public a() {
            super(21);
            this.f38121b = new C23701a();
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            this.f38121b.m46335a(byteArrayOutputStream2);
            if (byteArrayOutputStream2.size() > 0) {
                C12704p0.m46358a(31, byteArrayOutputStream2, byteArrayOutputStream);
            }
            C12704p0.m46360a(1, this.f38122c, byteArrayOutputStream);
            C12704p0.m46360a(2, this.f38123d, byteArrayOutputStream);
            C12704p0.m46360a(3, this.f38124e, byteArrayOutputStream);
            C12704p0.m46360a(4, this.f38125f, byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$b */
    public static final class b extends i {

        /* renamed from: b */
        final int f38128b;

        /* renamed from: c */
        final int f38129c;

        /* renamed from: d */
        final int f38130d;

        /* renamed from: e */
        final int f38131e;

        /* renamed from: f */
        final int f38132f;

        /* renamed from: g */
        final int f38133g;

        /* renamed from: h */
        final int f38134h;

        /* renamed from: i */
        final int f38135i;

        /* renamed from: j */
        final int f38136j;

        /* renamed from: k */
        final int f38137k;

        /* renamed from: l */
        final int f38138l;

        /* renamed from: m */
        final int f38139m;

        public b(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22, int i23) {
            super(32);
            this.f38128b = i11;
            this.f38129c = i12;
            this.f38130d = i13;
            this.f38131e = i14;
            this.f38132f = i15;
            this.f38133g = i16;
            this.f38134h = i17;
            this.f38135i = i18;
            this.f38136j = i19;
            this.f38137k = i21;
            this.f38138l = i22;
            this.f38139m = i23;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            i.m46336a(1, this.f38128b, (OutputStream) byteArrayOutputStream);
            i.m46336a(2, this.f38129c, (OutputStream) byteArrayOutputStream);
            i.m46336a(3, this.f38130d, (OutputStream) byteArrayOutputStream);
            i.m46336a(4, this.f38131e, (OutputStream) byteArrayOutputStream);
            i.m46336a(5, this.f38132f, (OutputStream) byteArrayOutputStream);
            i.m46336a(6, this.f38133g, (OutputStream) byteArrayOutputStream);
            i.m46336a(7, this.f38134h, (OutputStream) byteArrayOutputStream);
            i.m46336a(8, this.f38135i, (OutputStream) byteArrayOutputStream);
            i.m46336a(9, this.f38136j, (OutputStream) byteArrayOutputStream);
            i.m46336a(10, this.f38137k, (OutputStream) byteArrayOutputStream);
            i.m46336a(11, this.f38138l, (OutputStream) byteArrayOutputStream);
            i.m46336a(12, this.f38139m, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$c */
    public static final class c extends e {

        /* renamed from: g */
        final int f38140g;

        /* renamed from: h */
        final int f38141h;

        /* renamed from: i */
        final int f38142i;

        /* renamed from: j */
        final int f38143j;

        /* renamed from: k */
        final int f38144k;

        public c(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            super(33, str, str2, i15, i16, i17);
            this.f38140g = i11;
            this.f38141h = i12;
            this.f38142i = i13;
            this.f38143j = i14;
            this.f38144k = i18;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.e, com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo46334a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m46336a(3, this.f38140g, (OutputStream) byteArrayOutputStream);
            i.m46336a(4, this.f38141h, (OutputStream) byteArrayOutputStream);
            i.m46336a(5, this.f38142i, (OutputStream) byteArrayOutputStream);
            i.m46336a(6, this.f38143j, (OutputStream) byteArrayOutputStream);
            i.m46336a(10, this.f38144k, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$d */
    public static final class d extends e {

        /* renamed from: g */
        final int f38145g;

        /* renamed from: h */
        final int f38146h;

        /* renamed from: i */
        final int f38147i;

        /* renamed from: j */
        final int f38148j;

        /* renamed from: k */
        final int f38149k;

        public d(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            super(34, str, str2, i15, i16, i17);
            this.f38145g = i11;
            this.f38146h = i12;
            this.f38147i = i13;
            this.f38148j = i14;
            this.f38149k = i18;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.e, com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo46334a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m46336a(3, this.f38145g, (OutputStream) byteArrayOutputStream);
            i.m46336a(4, this.f38146h, (OutputStream) byteArrayOutputStream);
            i.m46336a(5, this.f38147i, (OutputStream) byteArrayOutputStream);
            i.m46336a(6, this.f38148j, (OutputStream) byteArrayOutputStream);
            i.m46336a(10, this.f38149k, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$e */
    public static abstract class e extends i {

        /* renamed from: b */
        final String f38150b;

        /* renamed from: c */
        final String f38151c;

        /* renamed from: d */
        final int f38152d;

        /* renamed from: e */
        final int f38153e;

        /* renamed from: f */
        final int f38154f;

        public e(int i11, String str, String str2, int i12, int i13, int i14) {
            super(i11);
            this.f38150b = str;
            this.f38151c = str2;
            this.f38152d = i12;
            this.f38153e = i13;
            this.f38154f = i14;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C12704p0.m46360a(1, this.f38150b, byteArrayOutputStream);
            C12704p0.m46360a(2, this.f38151c, byteArrayOutputStream);
            i.m46336a(7, this.f38152d, (OutputStream) byteArrayOutputStream);
            i.m46336a(8, this.f38153e, (OutputStream) byteArrayOutputStream);
            i.m46336a(9, this.f38154f, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$f */
    public static final class f extends e {

        /* renamed from: g */
        final long f38155g;

        /* renamed from: h */
        final int f38156h;

        /* renamed from: i */
        final int f38157i;

        /* renamed from: j */
        final int f38158j;

        public f(String str, String str2, long j11, int i11, int i12, int i13, int i14, int i15, int i16) {
            super(37, str, str2, i14, i15, i16);
            this.f38155g = j11;
            this.f38156h = i11;
            this.f38157i = i12;
            this.f38158j = i13;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.e, com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo46334a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m46337a(3, this.f38155g, byteArrayOutputStream);
            i.m46336a(4, this.f38156h, (OutputStream) byteArrayOutputStream);
            i.m46336a(5, this.f38157i, (OutputStream) byteArrayOutputStream);
            i.m46336a(6, this.f38158j, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$g */
    public static final class g extends e {

        /* renamed from: g */
        final int f38159g;

        /* renamed from: h */
        final int f38160h;

        /* renamed from: i */
        final int f38161i;

        /* renamed from: j */
        final int f38162j;

        public g(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            super(36, str, str2, i15, i16, i17);
            this.f38159g = i11;
            this.f38160h = i12;
            this.f38161i = i13;
            this.f38162j = i14;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.e, com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo46334a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m46336a(3, this.f38159g, (OutputStream) byteArrayOutputStream);
            i.m46336a(4, this.f38160h, (OutputStream) byteArrayOutputStream);
            i.m46336a(5, this.f38161i, (OutputStream) byteArrayOutputStream);
            i.m46336a(6, this.f38162j, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$h */
    public static final class h extends e {

        /* renamed from: g */
        final int f38163g;

        /* renamed from: h */
        final int f38164h;

        /* renamed from: i */
        final int f38165i;

        /* renamed from: j */
        final int f38166j;

        public h(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            super(35, str, str2, i15, i16, i17);
            this.f38163g = i11;
            this.f38164h = i12;
            this.f38165i = i13;
            this.f38166j = i14;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.e, com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            super.mo46334a(byteArrayOutputStream, byteArrayOutputStream2);
            i.m46336a(3, this.f38163g, (OutputStream) byteArrayOutputStream);
            i.m46336a(4, this.f38164h, (OutputStream) byteArrayOutputStream);
            i.m46336a(5, this.f38165i, (OutputStream) byteArrayOutputStream);
            i.m46336a(6, this.f38166j, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$i */
    public static abstract class i extends p {
        public i(int i11) {
            super(i11);
        }

        /* renamed from: a */
        public static void m46336a(int i11, int i12, OutputStream outputStream) {
            if (C12687l.m46089a(i12)) {
                C12704p0.m46367b(i11, i12, outputStream);
            }
        }

        /* renamed from: a */
        public static void m46337a(int i11, long j11, OutputStream outputStream) {
            if (C12687l.m46090a(j11)) {
                C12704p0.m46357a(i11, j11, outputStream);
            }
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$j */
    public static final class j extends p {

        /* renamed from: b */
        final String f38167b;

        /* renamed from: c */
        final String f38168c;

        /* renamed from: d */
        final int f38169d;

        /* renamed from: e */
        final int f38170e;

        /* renamed from: f */
        final int f38171f;

        public j(String str, String str2, int i11, int i12, int i13) {
            super(28);
            this.f38167b = str;
            this.f38168c = str2;
            this.f38169d = i11;
            this.f38170e = i12;
            this.f38171f = i13;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C12704p0.m46360a(1, this.f38168c, byteArrayOutputStream);
            C12704p0.m46360a(2, this.f38167b, byteArrayOutputStream);
            C12704p0.m46367b(3, this.f38169d, byteArrayOutputStream);
            C12704p0.m46367b(5, this.f38170e, byteArrayOutputStream);
            C12704p0.m46367b(6, this.f38171f, byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$k */
    public static final class k extends p {

        /* renamed from: b */
        final a f38172b;

        /* renamed from: c */
        int f38173c;

        /* renamed from: d */
        String f38174d;

        /* renamed from: e */
        String f38175e;

        /* renamed from: f */
        String f38176f;

        /* renamed from: g */
        String f38177g;

        /* renamed from: h */
        String f38178h;

        /* renamed from: i */
        String f38179i;

        /* renamed from: j */
        String f38180j;

        /* renamed from: k */
        int f38181k;

        /* renamed from: l */
        int f38182l;

        /* renamed from: m */
        int f38183m;

        /* renamed from: n */
        int f38184n;

        /* renamed from: o */
        float f38185o;

        /* renamed from: p */
        float f38186p;

        /* renamed from: q */
        float f38187q;

        /* renamed from: r */
        String f38188r;

        /* renamed from: s */
        int f38189s;

        /* renamed from: t */
        int f38190t;

        /* renamed from: u */
        long f38191u;

        /* renamed from: v */
        long f38192v;

        /* renamed from: w */
        int f38193w;

        /* renamed from: x */
        int f38194x;

        /* renamed from: y */
        String f38195y;

        /* renamed from: com.my.tracker.obfuscated.n0$k$a */
        public static final class a {

            /* renamed from: a */
            String f38196a;

            /* renamed from: b */
            String f38197b;

            /* renamed from: d */
            String f38199d;

            /* renamed from: c */
            int f38198c = -1;

            /* renamed from: e */
            int f38200e = -1;

            /* renamed from: a */
            public void m46338a(ByteArrayOutputStream byteArrayOutputStream) {
                C12704p0.m46360a(1, this.f38196a, byteArrayOutputStream);
                C12704p0.m46360a(2, this.f38197b, byteArrayOutputStream);
                int i11 = this.f38198c;
                if (i11 != -1) {
                    C12704p0.m46367b(3, i11, byteArrayOutputStream);
                }
                C12704p0.m46360a(4, this.f38199d, byteArrayOutputStream);
                int i12 = this.f38200e;
                if (i12 != -1) {
                    C12704p0.m46367b(5, i12, byteArrayOutputStream);
                }
            }
        }

        public k() {
            super(23);
            this.f38172b = new a();
            this.f38173c = -1;
            this.f38181k = -1;
            this.f38182l = -1;
            this.f38183m = -1;
            this.f38184n = -1;
            this.f38185o = Float.NaN;
            this.f38186p = Float.NaN;
            this.f38187q = Float.NaN;
            this.f38189s = -1;
            this.f38190t = -1;
            this.f38191u = -1L;
            this.f38192v = -1L;
            this.f38193w = -1;
            this.f38194x = -1;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            this.f38172b.m46338a(byteArrayOutputStream2);
            if (byteArrayOutputStream2.size() > 0) {
                C12704p0.m46358a(31, byteArrayOutputStream2, byteArrayOutputStream);
            }
            int i11 = this.f38173c;
            if (i11 != -1) {
                C12704p0.m46367b(1, i11, byteArrayOutputStream);
            }
            C12704p0.m46360a(2, this.f38174d, byteArrayOutputStream);
            C12704p0.m46360a(3, this.f38175e, byteArrayOutputStream);
            C12704p0.m46360a(4, this.f38176f, byteArrayOutputStream);
            C12704p0.m46360a(5, this.f38177g, byteArrayOutputStream);
            C12704p0.m46360a(6, this.f38178h, byteArrayOutputStream);
            C12704p0.m46360a(7, this.f38179i, byteArrayOutputStream);
            C12704p0.m46360a(8, this.f38180j, byteArrayOutputStream);
            int i12 = this.f38181k;
            if (i12 != -1) {
                C12704p0.m46367b(9, i12, byteArrayOutputStream);
            }
            int i13 = this.f38182l;
            if (i13 > -1) {
                C12704p0.m46367b(10, i13, byteArrayOutputStream);
            }
            int i14 = this.f38183m;
            if (i14 > -1) {
                C12704p0.m46367b(11, i14, byteArrayOutputStream);
            }
            int i15 = this.f38184n;
            if (i15 > -1) {
                C12704p0.m46367b(12, i15, byteArrayOutputStream);
            }
            if (!Float.isNaN(this.f38185o)) {
                C12704p0.m46355a(13, this.f38185o, (OutputStream) byteArrayOutputStream);
            }
            if (!Float.isNaN(this.f38186p)) {
                C12704p0.m46355a(14, this.f38186p, (OutputStream) byteArrayOutputStream);
            }
            if (!Float.isNaN(this.f38187q)) {
                C12704p0.m46355a(15, this.f38187q, (OutputStream) byteArrayOutputStream);
            }
            C12704p0.m46360a(16, this.f38188r, byteArrayOutputStream);
            int i16 = this.f38189s;
            if (i16 > -1) {
                C12704p0.m46367b(17, i16, byteArrayOutputStream);
            }
            int i17 = this.f38190t;
            if (i17 > -1) {
                C12704p0.m46367b(18, i17, byteArrayOutputStream);
            }
            long j11 = this.f38191u;
            if (j11 > -1) {
                C12704p0.m46357a(19, j11, (OutputStream) byteArrayOutputStream);
            }
            long j12 = this.f38192v;
            if (j12 > -1) {
                C12704p0.m46357a(20, j12, (OutputStream) byteArrayOutputStream);
            }
            int i18 = this.f38193w;
            if (i18 != -1) {
                C12704p0.m46367b(23, i18, byteArrayOutputStream);
            }
            int i19 = this.f38194x;
            if (i19 > -1) {
                C12704p0.m46367b(24, i19, byteArrayOutputStream);
            }
            C12704p0.m46360a(25, this.f38195y, byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$l */
    public static final class l extends p {

        /* renamed from: b */
        int f38201b;

        /* renamed from: c */
        double f38202c;

        /* renamed from: d */
        double f38203d;

        /* renamed from: e */
        double f38204e;

        /* renamed from: f */
        double f38205f;

        /* renamed from: g */
        long f38206g;

        public l() {
            super(26);
            this.f38201b = -1;
            this.f38202c = Double.NaN;
            this.f38203d = Double.NaN;
            this.f38204e = Double.NaN;
            this.f38205f = Double.NaN;
            this.f38206g = -1L;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            if (!Double.isNaN(this.f38202c)) {
                C12704p0.m46354a(1, this.f38202c, byteArrayOutputStream);
            }
            if (!Double.isNaN(this.f38203d)) {
                C12704p0.m46354a(2, this.f38203d, byteArrayOutputStream);
            }
            if (!Double.isNaN(this.f38204e)) {
                C12704p0.m46354a(3, this.f38204e, byteArrayOutputStream);
            }
            if (!Double.isNaN(this.f38205f)) {
                C12704p0.m46354a(4, this.f38205f, byteArrayOutputStream);
            }
            long j11 = this.f38206g;
            if (j11 > -1) {
                C12704p0.m46357a(5, j11, (OutputStream) byteArrayOutputStream);
            }
            int i11 = this.f38201b;
            if (i11 != -1) {
                C12704p0.m46367b(6, i11, byteArrayOutputStream);
            }
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$m */
    public static final class m extends p {

        /* renamed from: b */
        String f38207b;

        /* renamed from: c */
        String f38208c;

        /* renamed from: d */
        String f38209d;

        public m() {
            super(24);
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C12704p0.m46360a(1, this.f38207b, byteArrayOutputStream);
            C12704p0.m46360a(2, this.f38208c, byteArrayOutputStream);
            C12704p0.m46360a(3, this.f38209d, byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$n */
    public static final class n extends p {

        /* renamed from: b */
        int f38210b;

        /* renamed from: c */
        int f38211c;

        /* renamed from: d */
        String f38212d;

        /* renamed from: e */
        String f38213e;

        /* renamed from: f */
        String f38214f;

        /* renamed from: g */
        String f38215g;

        /* renamed from: h */
        String f38216h;

        /* renamed from: i */
        byte[] f38217i;

        public n() {
            super(25);
            this.f38210b = -1;
            this.f38211c = -1;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            int i11 = this.f38210b;
            if (i11 != -1) {
                C12704p0.m46367b(1, i11, byteArrayOutputStream);
            }
            int i12 = this.f38211c;
            if (i12 != -1) {
                C12704p0.m46367b(7, i12, byteArrayOutputStream);
            }
            C12704p0.m46360a(2, this.f38212d, byteArrayOutputStream);
            C12704p0.m46360a(3, this.f38213e, byteArrayOutputStream);
            C12704p0.m46360a(4, this.f38214f, byteArrayOutputStream);
            C12704p0.m46360a(5, this.f38215g, byteArrayOutputStream);
            C12704p0.m46360a(6, this.f38216h, byteArrayOutputStream);
            C12704p0.m46361a(8, this.f38217i, byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$o */
    public static final class o extends p {

        /* renamed from: b */
        final C12645c.a f38218b;

        public o(C12645c.a aVar) {
            super(31);
            this.f38218b = aVar;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C12704p0.m46360a(1, this.f38218b.f37913a, byteArrayOutputStream);
            C12704p0.m46357a(2, this.f38218b.f37914b, (OutputStream) byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$p */
    public static abstract class p {

        /* renamed from: a */
        final int f38219a;

        public p(int i11) {
            this.f38219a = i11;
        }

        /* renamed from: a */
        public abstract void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2);

        /* renamed from: a */
        public final void m46339a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, OutputStream outputStream) {
            mo46334a(byteArrayOutputStream, byteArrayOutputStream2);
            if (byteArrayOutputStream.size() <= 0) {
                return;
            }
            C12704p0.m46358a(this.f38219a, byteArrayOutputStream, outputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$q */
    public static final class q extends p {

        /* renamed from: b */
        int f38220b;

        /* renamed from: c */
        int f38221c;

        /* renamed from: d */
        int f38222d;

        /* renamed from: e */
        int f38223e;

        /* renamed from: f */
        int f38224f;

        /* renamed from: g */
        int f38225g;

        /* renamed from: h */
        int f38226h;

        /* renamed from: i */
        int f38227i;

        /* renamed from: j */
        int f38228j;

        /* renamed from: k */
        int f38229k;

        /* renamed from: l */
        int f38230l;

        /* renamed from: m */
        int f38231m;

        /* renamed from: n */
        int f38232n;

        /* renamed from: o */
        int f38233o;

        public q() {
            super(27);
            this.f38220b = -1;
            this.f38221c = -1;
            this.f38222d = -1;
            this.f38223e = -1;
            this.f38224f = -1;
            this.f38225g = -1;
            this.f38226h = -1;
            this.f38227i = -1;
            this.f38228j = -1;
            this.f38229k = -1;
            this.f38230l = -1;
            this.f38231m = -1;
            this.f38232n = -1;
            this.f38233o = -1;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            int i11 = this.f38220b;
            if (i11 > -1) {
                C12704p0.m46367b(1, i11, byteArrayOutputStream);
            }
            int i12 = this.f38221c;
            if (i12 != -1) {
                C12704p0.m46367b(2, i12, byteArrayOutputStream);
            }
            int i13 = this.f38222d;
            if (i13 != -1) {
                C12704p0.m46367b(3, i13, byteArrayOutputStream);
            }
            int i14 = this.f38223e;
            if (i14 != -1) {
                C12704p0.m46367b(4, i14, byteArrayOutputStream);
            }
            int i15 = this.f38224f;
            if (i15 > -1) {
                C12704p0.m46367b(5, i15, byteArrayOutputStream);
            }
            int i16 = this.f38225g;
            if (i16 > -1) {
                C12704p0.m46367b(6, i16, byteArrayOutputStream);
            }
            int i17 = this.f38226h;
            if (i17 != -1) {
                C12704p0.m46367b(7, i17, byteArrayOutputStream);
            }
            int i18 = this.f38227i;
            if (i18 != -1) {
                C12704p0.m46367b(8, i18, byteArrayOutputStream);
            }
            int i19 = this.f38228j;
            if (i19 != -1) {
                C12704p0.m46367b(9, i19, byteArrayOutputStream);
            }
            int i21 = this.f38229k;
            if (i21 != -1) {
                C12704p0.m46367b(11, i21, byteArrayOutputStream);
            }
            int i22 = this.f38230l;
            if (i22 != -1) {
                C12704p0.m46367b(12, i22, byteArrayOutputStream);
            }
            int i23 = this.f38231m;
            if (i23 != -1) {
                C12704p0.m46367b(13, i23, byteArrayOutputStream);
            }
            int i24 = this.f38232n;
            if (i24 != -1) {
                C12704p0.m46367b(14, i24, byteArrayOutputStream);
            }
            int i25 = this.f38233o;
            if (i25 != -1) {
                C12704p0.m46367b(15, i25, byteArrayOutputStream);
            }
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$r */
    public static final class r extends p {

        /* renamed from: b */
        int f38234b;

        /* renamed from: c */
        int f38235c;

        /* renamed from: d */
        String[] f38236d;

        /* renamed from: e */
        String[] f38237e;

        /* renamed from: f */
        String[] f38238f;

        /* renamed from: g */
        String[] f38239g;

        /* renamed from: h */
        String[] f38240h;

        /* renamed from: i */
        String[] f38241i;

        /* renamed from: j */
        String[] f38242j;

        public r() {
            super(22);
            this.f38234b = -1;
            this.f38235c = -1;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            int i11 = this.f38234b;
            if (i11 != -1) {
                C12704p0.m46367b(1, i11, byteArrayOutputStream);
            }
            int i12 = this.f38235c;
            if (i12 > -1) {
                C12704p0.m46367b(2, i12, byteArrayOutputStream);
            }
            C12704p0.m46362a(3, this.f38236d, byteArrayOutputStream);
            C12704p0.m46362a(4, this.f38237e, byteArrayOutputStream);
            C12704p0.m46362a(5, this.f38238f, byteArrayOutputStream);
            C12704p0.m46362a(6, this.f38239g, byteArrayOutputStream);
            C12704p0.m46362a(7, this.f38240h, byteArrayOutputStream);
            C12704p0.m46362a(8, this.f38241i, byteArrayOutputStream);
            C12704p0.m46362a(9, this.f38242j, byteArrayOutputStream);
        }
    }

    /* renamed from: com.my.tracker.obfuscated.n0$s */
    public static final class s extends p {

        /* renamed from: b */
        final String f38243b;

        /* renamed from: c */
        final String f38244c;

        /* renamed from: d */
        final int f38245d;

        public s(String str, String str2, int i11) {
            super(29);
            this.f38243b = str;
            this.f38244c = str2;
            this.f38245d = i11;
        }

        @Override // com.p117my.tracker.obfuscated.C12696n0.p
        /* renamed from: a */
        public void mo46334a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
            C12704p0.m46360a(1, this.f38244c, byteArrayOutputStream);
            C12704p0.m46360a(2, this.f38243b, byteArrayOutputStream);
            C12704p0.m46367b(3, this.f38245d, byteArrayOutputStream);
        }
    }

    private C12696n0(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
        a aVar = new a();
        this.f38105a = aVar;
        r rVar = new r();
        this.f38106b = rVar;
        k kVar = new k();
        this.f38107c = kVar;
        m mVar = new m();
        this.f38108d = mVar;
        n nVar = new n();
        this.f38109e = nVar;
        q qVar = new q();
        this.f38110f = qVar;
        l lVar = new l();
        this.f38111g = lVar;
        this.f38112h = C12665g.m46048a(aVar, rVar, kVar, mVar, nVar, qVar, lVar);
        this.f38118n = -1L;
        this.f38119o = -1L;
        this.f38120p = -1;
        this.f38113i = byteArrayOutputStream;
        this.f38114j = byteArrayOutputStream2;
    }

    /* renamed from: a */
    public static C12696n0 m46251a(ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2) {
        return new C12696n0(byteArrayOutputStream, byteArrayOutputStream2);
    }

    /* renamed from: b */
    public void m46272b() {
        this.f38110f.f38226h = 0;
    }

    /* renamed from: c */
    public void m46282c() {
        this.f38110f.f38231m = 0;
    }

    /* renamed from: d */
    public void m46288d() {
        this.f38110f.f38229k = 0;
    }

    /* renamed from: e */
    public void m46293e() {
        this.f38110f.f38230l = 0;
    }

    /* renamed from: f */
    public void m46297f() {
        this.f38110f.f38227i = 0;
    }

    /* renamed from: g */
    public void m46301g() {
        this.f38110f.f38228j = 0;
    }

    /* renamed from: h */
    public void m46305h() {
        this.f38110f.f38232n = 0;
    }

    /* renamed from: i */
    public void m46308i() {
        this.f38110f.f38233o = 0;
    }

    /* renamed from: j */
    public void m46311j() {
        this.f38110f.f38222d = 0;
    }

    /* renamed from: k */
    public void m46314k() {
        this.f38110f.f38223e = 0;
    }

    /* renamed from: l */
    public void m46317l() {
        this.f38110f.f38221c = 0;
    }

    /* renamed from: m */
    public void m46320m(int i11) {
        if (i11 == 1) {
            this.f38107c.f38181k = i11;
        }
    }

    /* renamed from: n */
    public void m46322n(int i11) {
        this.f38107c.f38193w = i11;
    }

    /* renamed from: o */
    public void m46324o(int i11) {
        this.f38107c.f38194x = i11;
    }

    /* renamed from: p */
    public void m46326p(int i11) {
        this.f38107c.f38182l = i11;
    }

    /* renamed from: q */
    public void m46328q(String str) {
        this.f38107c.f38174d = str;
    }

    /* renamed from: r */
    public void m46329r(String str) {
        this.f38109e.f38214f = str;
    }

    /* renamed from: s */
    public void m46330s(String str) {
        this.f38109e.f38215g = str;
    }

    /* renamed from: t */
    public void m46331t(String str) {
        this.f38109e.f38213e = str;
    }

    /* renamed from: u */
    public void m46332u(String str) {
        this.f38109e.f38216h = str;
    }

    /* renamed from: v */
    public void m46333v(String str) {
        this.f38107c.f38176f = str;
    }

    @Override // com.p117my.tracker.obfuscated.AbstractC12719t.a
    /* renamed from: a */
    public String mo46252a() {
        return "application/octet-stream";
    }

    /* renamed from: b */
    public void m46273b(float f11) {
        this.f38107c.f38185o = f11;
    }

    /* renamed from: c */
    public void m46283c(float f11) {
        this.f38107c.f38186p = f11;
    }

    /* renamed from: d */
    public void m46289d(int i11) {
        this.f38106b.f38235c = i11;
    }

    /* renamed from: e */
    public void m46294e(int i11) {
        this.f38107c.f38190t = i11;
    }

    /* renamed from: f */
    public void m46298f(int i11) {
        this.f38107c.f38189s = i11;
    }

    /* renamed from: g */
    public void m46302g(int i11) {
        this.f38109e.f38211c = i11;
    }

    /* renamed from: h */
    public void m46306h(int i11) {
        this.f38120p = i11;
    }

    /* renamed from: i */
    public void m46309i(int i11) {
        this.f38107c.f38184n = i11;
    }

    /* renamed from: j */
    public void m46312j(int i11) {
        this.f38106b.f38234b = i11;
    }

    /* renamed from: k */
    public void m46315k(int i11) {
        this.f38107c.f38183m = i11;
    }

    /* renamed from: l */
    public void m46318l(int i11) {
        this.f38107c.f38173c = i11;
    }

    /* renamed from: m */
    public void m46321m(String str) {
        this.f38108d.f38207b = str;
    }

    /* renamed from: n */
    public void m46323n(String str) {
        this.f38108d.f38208c = str;
    }

    /* renamed from: o */
    public void m46325o(String str) {
        this.f38108d.f38209d = str;
    }

    /* renamed from: p */
    public void m46327p(String str) {
        this.f38107c.f38175e = str;
    }

    /* renamed from: a */
    public void m46253a(float f11) {
        this.f38107c.f38187q = f11;
    }

    /* renamed from: b */
    public void m46274b(int i11) {
        this.f38110f.f38225g = i11;
    }

    /* renamed from: c */
    public void m46284c(int i11) {
        this.f38110f.f38220b = i11;
    }

    /* renamed from: d */
    public void m46290d(long j11) {
        this.f38119o = j11;
    }

    /* renamed from: e */
    public void m46295e(String str) {
        this.f38105a.f38125f = str;
    }

    /* renamed from: f */
    public void m46299f(String str) {
        this.f38105a.f38122c = str;
    }

    /* renamed from: g */
    public void m46303g(String str) {
        this.f38107c.f38178h = str;
    }

    /* renamed from: h */
    public void m46307h(String str) {
        this.f38107c.f38179i = str;
    }

    /* renamed from: i */
    public void m46310i(String str) {
        this.f38107c.f38195y = str;
    }

    /* renamed from: j */
    public void m46313j(String str) {
        this.f38107c.f38177g = str;
    }

    /* renamed from: k */
    public void m46316k(String str) {
        this.f38107c.f38188r = str;
    }

    /* renamed from: l */
    public void m46319l(String str) {
        this.f38107c.f38180j = str;
    }

    /* renamed from: a */
    public void m46254a(int i11) {
        this.f38110f.f38224f = i11;
    }

    /* renamed from: b */
    public void m46275b(long j11) {
        this.f38107c.f38191u = j11;
    }

    /* renamed from: c */
    public void m46285c(long j11) {
        this.f38118n = j11;
    }

    /* renamed from: d */
    public void m46291d(String str) {
        this.f38105a.f38124e = str;
    }

    /* renamed from: e */
    public void m46296e(String[] strArr) {
        this.f38106b.f38241i = strArr;
    }

    /* renamed from: f */
    public void m46300f(String[] strArr) {
        this.f38106b.f38242j = strArr;
    }

    /* renamed from: g */
    public void m46304g(String[] strArr) {
        this.f38106b.f38237e = strArr;
    }

    /* renamed from: a */
    public void m46255a(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i21, int i22, int i23) {
        this.f38112h.add(new b(i11, i12, i13, i14, i15, i16, i17, i18, i19, i21, i22, i23));
    }

    /* renamed from: b */
    public void m46276b(String str) {
        this.f38105a.f38123d = str;
    }

    /* renamed from: c */
    public void m46286c(String str) {
        this.f38115k = str;
    }

    /* renamed from: d */
    public void m46292d(String[] strArr) {
        this.f38106b.f38236d = strArr;
    }

    /* renamed from: a */
    public void m46256a(int i11, String str) {
        n nVar = this.f38109e;
        nVar.f38210b = i11;
        nVar.f38212d = str;
    }

    /* renamed from: b */
    public void m46277b(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f38112h.add(new h(str, str2, i11, i12, i13, i14, i15, i16, i17));
    }

    /* renamed from: c */
    public void m46287c(String[] strArr) {
        this.f38106b.f38239g = strArr;
    }

    /* renamed from: a */
    public void m46257a(long j11) {
        this.f38107c.f38192v = j11;
    }

    /* renamed from: b */
    public void m46278b(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f38112h.add(new d(str, str2, i11, i12, i13, i14, i15, i16, i17, i18));
    }

    /* renamed from: a */
    public void m46258a(Location location, int i11) {
        this.f38111g.f38203d = location.getLongitude();
        this.f38111g.f38202c = location.getLatitude();
        this.f38111g.f38205f = location.getAccuracy();
        this.f38111g.f38204e = location.getSpeed();
        this.f38111g.f38206g = C12724u0.m46433b(location.getTime());
        this.f38111g.f38201b = i11;
    }

    /* renamed from: b */
    public void m46279b(String str, boolean z11) {
        k.a aVar = this.f38107c.f38172b;
        aVar.f38199d = str;
        aVar.f38200e = z11 ? 1 : 0;
    }

    @Override // com.p117my.tracker.obfuscated.AbstractC12719t.a
    /* renamed from: a */
    public void mo46259a(OutputStream outputStream) throws IOException {
        C12704p0.m46360a(1, MyTracker.VERSION, outputStream);
        C12704p0.m46360a(2, this.f38115k, outputStream);
        long j11 = this.f38118n;
        if (j11 > -1) {
            C12704p0.m46357a(3, j11, outputStream);
        }
        long j12 = this.f38119o;
        if (j12 > -1) {
            C12704p0.m46357a(4, j12, outputStream);
        }
        int i11 = this.f38120p;
        if (i11 > -1) {
            C12704p0.m46367b(5, i11, outputStream);
        }
        byte[] bArr = this.f38116l;
        if (bArr != null) {
            outputStream.write(bArr);
        }
        Map<String, String> map = this.f38117m;
        if (map != null && !map.isEmpty()) {
            String str = this.f38117m.get("android_id");
            if (str != null) {
                m46260a(str);
            }
            String str2 = this.f38117m.get("mac");
            if (str2 != null) {
                m46316k(str2);
            }
            C12739y.m46497a(43, this.f38117m, this.f38113i, outputStream);
        }
        for (p pVar : this.f38112h) {
            this.f38113i.reset();
            this.f38114j.reset();
            pVar.m46339a(this.f38113i, this.f38114j, outputStream);
        }
    }

    /* renamed from: b */
    public void m46280b(byte[] bArr) {
        this.f38109e.f38217i = bArr;
    }

    /* renamed from: a */
    public void m46260a(String str) {
        this.f38107c.f38172b.f38196a = str;
    }

    /* renamed from: b */
    public void m46281b(String[] strArr) {
        this.f38106b.f38238f = strArr;
    }

    /* renamed from: a */
    public void m46261a(String str, int i11) {
        a.C23701a c23701a = this.f38105a.f38121b;
        c23701a.f38126a = str;
        c23701a.f38127b = i11;
    }

    /* renamed from: a */
    public void m46262a(String str, String str2, int i11) {
        this.f38112h.add(new s(str, str2, i11));
    }

    /* renamed from: a */
    public void m46263a(String str, String str2, int i11, int i12, int i13) {
        this.f38112h.add(new j(str, str2, i11, i12, i13));
    }

    /* renamed from: a */
    public void m46264a(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this.f38112h.add(new g(str, str2, i11, i12, i13, i14, i15, i16, i17));
    }

    /* renamed from: a */
    public void m46265a(String str, String str2, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this.f38112h.add(new c(str, str2, i11, i12, i13, i14, i15, i16, i17, i18));
    }

    /* renamed from: a */
    public void m46266a(String str, String str2, long j11, int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f38112h.add(new f(str, str2, j11, i11, i12, i13, i14, i15, i16));
    }

    /* renamed from: a */
    public void m46267a(String str, boolean z11) {
        k.a aVar = this.f38107c.f38172b;
        aVar.f38197b = str;
        aVar.f38198c = z11 ? 1 : 0;
    }

    /* renamed from: a */
    public void m46268a(List<C12645c.a> list) {
        Iterator<C12645c.a> it = list.iterator();
        while (it.hasNext()) {
            this.f38112h.add(new o(it.next()));
        }
    }

    /* renamed from: a */
    public void m46269a(Map<String, String> map) {
        this.f38117m = map;
    }

    /* renamed from: a */
    public void m46270a(byte[] bArr) {
        this.f38116l = bArr;
    }

    /* renamed from: a */
    public void m46271a(String[] strArr) {
        this.f38106b.f38240h = strArr;
    }
}
