package okhttp3;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import hc0.AbstractC15098b;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19730t;
import okio.C19781e;
import okio.InterfaceC19783f;

/* renamed from: okhttp3.r */
/* loaded from: classes6.dex */
public final class C19728r extends AbstractC19771z {

    /* renamed from: a */
    public final List f58153a;

    /* renamed from: b */
    public final List f58154b;

    /* renamed from: d */
    public static final b f58152d = new b(null);

    /* renamed from: c */
    public static final C19767v f58151c = C19767v.f58299g.m63552a(MimeType.FORM);

    /* renamed from: okhttp3.r$a */
    public static final class a {

        /* renamed from: a */
        public final List f58155a;

        /* renamed from: b */
        public final List f58156b;

        /* renamed from: c */
        public final Charset f58157c;

        public a() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: a */
        public final a m63258a(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            List list = this.f58155a;
            C19730t.b bVar = C19730t.f58162l;
            list.add(C19730t.b.m63350b(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f58157c, 91, null));
            this.f58156b.add(C19730t.b.m63350b(bVar, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", false, false, true, false, this.f58157c, 91, null));
            return this;
        }

        /* renamed from: b */
        public final a m63259b(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            List list = this.f58155a;
            C19730t.b bVar = C19730t.f58162l;
            list.add(C19730t.b.m63350b(bVar, name, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f58157c, 83, null));
            this.f58156b.add(C19730t.b.m63350b(bVar, value, 0, 0, " \"':;<=>@[]^`{}|/\\?#&!$(),~", true, false, true, false, this.f58157c, 83, null));
            return this;
        }

        /* renamed from: c */
        public final C19728r m63260c() {
            return new C19728r(this.f58155a, this.f58156b);
        }

        public a(Charset charset) {
            this.f58157c = charset;
            this.f58155a = new ArrayList();
            this.f58156b = new ArrayList();
        }

        public /* synthetic */ a(Charset charset, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? null : charset);
        }
    }

    /* renamed from: okhttp3.r$b */
    public static final class b {
        public b() {
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public C19728r(List encodedNames, List encodedValues) {
        Intrinsics.checkNotNullParameter(encodedNames, "encodedNames");
        Intrinsics.checkNotNullParameter(encodedValues, "encodedValues");
        this.f58153a = AbstractC15098b.m52745Q(encodedNames);
        this.f58154b = AbstractC15098b.m52745Q(encodedValues);
    }

    /* renamed from: a */
    public final String m63253a(int i11) {
        return (String) this.f58153a.get(i11);
    }

    /* renamed from: b */
    public final String m63254b(int i11) {
        return (String) this.f58154b.get(i11);
    }

    /* renamed from: c */
    public final int m63255c() {
        return this.f58153a.size();
    }

    @Override // okhttp3.AbstractC19771z
    public long contentLength() {
        return m63257e(null, true);
    }

    @Override // okhttp3.AbstractC19771z
    public C19767v contentType() {
        return f58151c;
    }

    /* renamed from: d */
    public final String m63256d(int i11) {
        return C19730t.b.m63351h(C19730t.f58162l, m63254b(i11), 0, 0, true, 3, null);
    }

    /* renamed from: e */
    public final long m63257e(InterfaceC19783f interfaceC19783f, boolean z11) {
        C19781e c19781eMo63815f;
        if (z11) {
            c19781eMo63815f = new C19781e();
        } else {
            Intrinsics.checkNotNull(interfaceC19783f);
            c19781eMo63815f = interfaceC19783f.mo63815f();
        }
        int size = this.f58153a.size();
        for (int i11 = 0; i11 < size; i11++) {
            if (i11 > 0) {
                c19781eMo63815f.writeByte(38);
            }
            c19781eMo63815f.mo63816f0((String) this.f58153a.get(i11));
            c19781eMo63815f.writeByte(61);
            c19781eMo63815f.mo63816f0((String) this.f58154b.get(i11));
        }
        if (!z11) {
            return 0L;
        }
        long size2 = c19781eMo63815f.size();
        c19781eMo63815f.m63806a();
        return size2;
    }

    @Override // okhttp3.AbstractC19771z
    public void writeTo(InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        m63257e(sink, false);
    }
}
