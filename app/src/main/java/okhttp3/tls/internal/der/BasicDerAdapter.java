package okhttp3.tls.internal.der;

import com.alibaba.wireless.security.SecExceptionCode;
import java.net.ProtocolException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.tls.internal.der.InterfaceC19757g;
import okio.ByteString;
import okio.InterfaceC19783f;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes6.dex */
public final class BasicDerAdapter implements InterfaceC19757g {

    /* renamed from: a */
    public final String f58213a;

    /* renamed from: b */
    public final int f58214b;

    /* renamed from: c */
    public final long f58215c;

    /* renamed from: d */
    public final InterfaceC19749a f58216d;

    /* renamed from: e */
    public final boolean f58217e;

    /* renamed from: f */
    public final Object f58218f;

    /* renamed from: g */
    public final boolean f58219g;

    /* renamed from: okhttp3.tls.internal.der.BasicDerAdapter$a */
    public interface InterfaceC19749a {
        /* renamed from: a */
        Object mo63402a(C19759i c19759i);

        /* renamed from: b */
        void mo63403b(C19760j c19760j, Object obj);
    }

    public BasicDerAdapter(String name, int i11, long j11, InterfaceC19749a codec, boolean z11, Object obj, boolean z12) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(codec, "codec");
        this.f58213a = name;
        this.f58214b = i11;
        this.f58215c = j11;
        this.f58216d = codec;
        this.f58217e = z11;
        this.f58218f = obj;
        this.f58219g = z12;
        if (!(i11 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (!(j11 >= 0)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
    }

    /* renamed from: j */
    public static /* synthetic */ BasicDerAdapter m63431j(BasicDerAdapter basicDerAdapter, String str, int i11, long j11, InterfaceC19749a interfaceC19749a, boolean z11, Object obj, boolean z12, int i12, Object obj2) {
        if ((i12 & 1) != 0) {
            str = basicDerAdapter.f58213a;
        }
        if ((i12 & 2) != 0) {
            i11 = basicDerAdapter.f58214b;
        }
        if ((i12 & 4) != 0) {
            j11 = basicDerAdapter.f58215c;
        }
        if ((i12 & 8) != 0) {
            interfaceC19749a = basicDerAdapter.f58216d;
        }
        if ((i12 & 16) != 0) {
            z11 = basicDerAdapter.f58217e;
        }
        if ((i12 & 32) != 0) {
            obj = basicDerAdapter.f58218f;
        }
        if ((i12 & 64) != 0) {
            z12 = basicDerAdapter.f58219g;
        }
        long j12 = j11;
        return basicDerAdapter.m63436i(str, i11, j12, interfaceC19749a, z11, obj, z12);
    }

    /* renamed from: o */
    public static /* synthetic */ BasicDerAdapter m63432o(BasicDerAdapter basicDerAdapter, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            obj = null;
        }
        return basicDerAdapter.m63440n(obj);
    }

    /* renamed from: r */
    public static /* synthetic */ BasicDerAdapter m63433r(BasicDerAdapter basicDerAdapter, int i11, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = 128;
        }
        return basicDerAdapter.m63442q(i11, j11);
    }

    @Override // okhttp3.tls.internal.der.InterfaceC19757g
    /* renamed from: a */
    public void mo63395a(final C19760j writer, final Object obj) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        if (this.f58219g) {
            writer.m63511c(obj);
        }
        if (this.f58217e && Intrinsics.areEqual(obj, this.f58218f)) {
            return;
        }
        writer.m63514f(this.f58213a, this.f58214b, this.f58215c, new Function1<InterfaceC19783f, Unit>() { // from class: okhttp3.tls.internal.der.BasicDerAdapter$toDer$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC19783f interfaceC19783f) {
                invoke2(interfaceC19783f);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC19783f it) {
                Intrinsics.checkNotNullParameter(it, "it");
                this.this$0.f58216d.mo63403b(writer, obj);
            }
        });
    }

    @Override // okhttp3.tls.internal.der.InterfaceC19757g
    /* renamed from: b */
    public boolean mo63396b(C19758h header) {
        Intrinsics.checkNotNullParameter(header, "header");
        return header.m63481d() == this.f58214b && header.m63480c() == this.f58215c;
    }

    @Override // okhttp3.tls.internal.der.InterfaceC19757g
    /* renamed from: c */
    public Object mo63397c(C19759i reader) throws ProtocolException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        C19758h c19758hM63495m = reader.m63495m();
        if (c19758hM63495m == null || c19758hM63495m.m63481d() != this.f58214b || c19758hM63495m.m63480c() != this.f58215c) {
            if (this.f58217e) {
                return this.f58218f;
            }
            throw new ProtocolException("expected " + this + " but was " + c19758hM63495m + " at " + reader);
        }
        String str = this.f58213a;
        if (!reader.m63494l()) {
            throw new ProtocolException("expected a value");
        }
        C19758h c19758h = reader.f58271g;
        Intrinsics.checkNotNull(c19758h);
        reader.f58271g = null;
        long j11 = reader.f58267c;
        boolean z11 = reader.f58270f;
        long jM63491i = c19758h.m63479b() != -1 ? reader.m63491i() + c19758h.m63479b() : -1L;
        if (j11 != -1 && jM63491i > j11) {
            throw new ProtocolException("enclosed object too large");
        }
        reader.f58267c = jM63491i;
        reader.f58270f = c19758h.m63478a();
        if (str != null) {
            reader.f58269e.add(str);
        }
        try {
            Object objMo63402a = this.f58216d.mo63402a(reader);
            if (jM63491i != -1 && reader.m63491i() > jM63491i) {
                throw new ProtocolException("unexpected byte count at " + reader);
            }
            if (this.f58219g) {
                reader.m63506x(objMo63402a);
            }
            return objMo63402a;
        } finally {
            reader.f58271g = null;
            reader.f58267c = j11;
            reader.f58270f = z11;
            if (str != null) {
                reader.f58269e.remove(reader.f58269e.size() - 1);
            }
        }
    }

    @Override // okhttp3.tls.internal.der.InterfaceC19757g
    /* renamed from: d */
    public BasicDerAdapter mo63398d(int i11, long j11, Boolean bool) {
        return InterfaceC19757g.a.m63474f(this, i11, j11, bool);
    }

    @Override // okhttp3.tls.internal.der.InterfaceC19757g
    /* renamed from: e */
    public BasicDerAdapter mo63399e(String name, int i11, long j11) {
        Intrinsics.checkNotNullParameter(name, "name");
        return InterfaceC19757g.a.m63469a(this, name, i11, j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicDerAdapter)) {
            return false;
        }
        BasicDerAdapter basicDerAdapter = (BasicDerAdapter) obj;
        return Intrinsics.areEqual(this.f58213a, basicDerAdapter.f58213a) && this.f58214b == basicDerAdapter.f58214b && this.f58215c == basicDerAdapter.f58215c && Intrinsics.areEqual(this.f58216d, basicDerAdapter.f58216d) && this.f58217e == basicDerAdapter.f58217e && Intrinsics.areEqual(this.f58218f, basicDerAdapter.f58218f) && this.f58219g == basicDerAdapter.f58219g;
    }

    /* renamed from: g */
    public BasicDerAdapter m63434g() {
        return InterfaceC19757g.a.m63471c(this);
    }

    /* renamed from: h */
    public final BasicDerAdapter m63435h() {
        return m63431j(this, null, 0, 0L, null, false, null, true, 63, null);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.f58213a.hashCode() * 31) + this.f58214b) * 31) + ((int) this.f58215c)) * 31) + this.f58216d.hashCode()) * 31) + (this.f58217e ? 1 : 0)) * 31;
        Object obj = this.f58218f;
        return ((iHashCode + (obj != null ? obj.hashCode() : 0)) * 31) + (this.f58219g ? 1 : 0);
    }

    /* renamed from: i */
    public final BasicDerAdapter m63436i(String name, int i11, long j11, InterfaceC19749a codec, boolean z11, Object obj, boolean z12) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(codec, "codec");
        return new BasicDerAdapter(name, i11, j11, codec, z11, obj, z12);
    }

    /* renamed from: k */
    public Object m63437k(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        return InterfaceC19757g.a.m63472d(this, byteString);
    }

    /* renamed from: l */
    public final long m63438l() {
        return this.f58215c;
    }

    /* renamed from: m */
    public final int m63439m() {
        return this.f58214b;
    }

    /* renamed from: n */
    public final BasicDerAdapter m63440n(Object obj) {
        return m63431j(this, null, 0, 0L, null, true, obj, false, 79, null);
    }

    /* renamed from: p */
    public ByteString m63441p(Object obj) {
        return InterfaceC19757g.a.m63473e(this, obj);
    }

    /* renamed from: q */
    public final BasicDerAdapter m63442q(int i11, long j11) {
        return m63431j(this, null, i11, j11, null, false, null, false, SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH, null);
    }

    public String toString() {
        return this.f58213a + " [" + this.f58214b + '/' + this.f58215c + ']';
    }

    public /* synthetic */ BasicDerAdapter(String str, int i11, long j11, InterfaceC19749a interfaceC19749a, boolean z11, Object obj, boolean z12, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, j11, interfaceC19749a, (i12 & 16) != 0 ? false : z11, (i12 & 32) != 0 ? null : obj, (i12 & 64) != 0 ? false : z12);
    }
}
