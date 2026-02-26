package okhttp3.tls.internal.der;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import okio.ByteString;
import okio.C19781e;
import okio.InterfaceC19783f;

/* renamed from: okhttp3.tls.internal.der.j */
/* loaded from: classes6.dex */
public final class C19760j {

    /* renamed from: a */
    public final List f58273a;

    /* renamed from: b */
    public final List f58274b;

    /* renamed from: c */
    public final List f58275c;

    /* renamed from: d */
    public boolean f58276d;

    public C19760j(InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        this.f58273a = CollectionsKt.mutableListOf(sink);
        this.f58274b = new ArrayList();
        this.f58275c = new ArrayList();
    }

    /* renamed from: a */
    public final Object m63509a() {
        return CollectionsKt.lastOrNull(this.f58274b);
    }

    /* renamed from: b */
    public final void m63510b(boolean z11) {
        this.f58276d = z11;
    }

    /* renamed from: c */
    public final void m63511c(Object obj) {
        this.f58274b.set(r0.size() - 1, obj);
    }

    /* renamed from: d */
    public final InterfaceC19783f m63512d() {
        return (InterfaceC19783f) this.f58273a.get(r0.size() - 1);
    }

    /* renamed from: e */
    public final Object m63513e(Function0 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f58274b.add(null);
        try {
            Object objInvoke = block.invoke();
            this.f58274b.remove(r0.size() - 1);
            return objInvoke;
        } catch (Throwable th2) {
            this.f58274b.remove(this.f58274b.size() - 1);
            throw th2;
        }
    }

    /* renamed from: f */
    public final void m63514f(String name, int i11, long j11, Function1 block) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(block, "block");
        C19781e c19781e = new C19781e();
        this.f58273a.add(c19781e);
        this.f58276d = false;
        this.f58275c.add(name);
        try {
            block.invoke(c19781e);
            int i12 = this.f58276d ? 32 : 0;
            this.f58276d = true;
            List list = this.f58273a;
            list.remove(list.size() - 1);
            List list2 = this.f58275c;
            list2.remove(list2.size() - 1);
            InterfaceC19783f interfaceC19783fM63512d = m63512d();
            if (j11 < 31) {
                interfaceC19783fM63512d.writeByte(i11 | i12 | ((int) j11));
            } else {
                interfaceC19783fM63512d.writeByte(i11 | i12 | 31);
                m63522n(j11);
            }
            long size = c19781e.size();
            if (size < 128) {
                interfaceC19783fM63512d.writeByte((int) size);
            } else {
                int iNumberOfLeadingZeros = (71 - Long.numberOfLeadingZeros(size)) / 8;
                interfaceC19783fM63512d.writeByte(iNumberOfLeadingZeros | 128);
                IntProgression intProgressionStep = RangesKt.step(RangesKt.downTo((iNumberOfLeadingZeros - 1) * 8, 0), 8);
                int first = intProgressionStep.getFirst();
                int last = intProgressionStep.getLast();
                int step = intProgressionStep.getStep();
                if (step < 0 ? first >= last : first <= last) {
                    while (true) {
                        interfaceC19783fM63512d.writeByte((int) (size >> first));
                        if (first == last) {
                            break;
                        } else {
                            first += step;
                        }
                    }
                }
            }
            interfaceC19783fM63512d.mo63828o0(c19781e);
        } catch (Throwable th2) {
            List list3 = this.f58273a;
            list3.remove(list3.size() - 1);
            List list4 = this.f58275c;
            list4.remove(list4.size() - 1);
            throw th2;
        }
    }

    /* renamed from: g */
    public final void m63515g(BigInteger value) {
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC19783f interfaceC19783fM63512d = m63512d();
        byte[] byteArray = value.toByteArray();
        Intrinsics.checkNotNullExpressionValue(byteArray, "value.toByteArray()");
        interfaceC19783fM63512d.write(byteArray);
    }

    /* renamed from: h */
    public final void m63516h(C19755e bitString) {
        Intrinsics.checkNotNullParameter(bitString, "bitString");
        InterfaceC19783f interfaceC19783fM63512d = m63512d();
        interfaceC19783fM63512d.writeByte(bitString.m63464b());
        interfaceC19783fM63512d.mo63792M1(bitString.m63463a());
    }

    /* renamed from: i */
    public final void m63517i(boolean z11) {
        m63512d().writeByte(z11 ? -1 : 0);
    }

    /* renamed from: j */
    public final void m63518j(long j11) {
        InterfaceC19783f interfaceC19783fM63512d = m63512d();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.downTo(((((65 - (j11 < 0 ? Long.numberOfLeadingZeros(~j11) : Long.numberOfLeadingZeros(j11))) + 7) / 8) - 1) * 8, 0), 8);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step >= 0) {
            if (first > last) {
                return;
            }
        } else if (first < last) {
            return;
        }
        while (true) {
            interfaceC19783fM63512d.writeByte((int) (j11 >> first));
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    /* renamed from: k */
    public final void m63519k(String s11) {
        Intrinsics.checkNotNullParameter(s11, "s");
        C19781e c19781eMo63816f0 = new C19781e().mo63816f0(s11);
        long jMo63818g1 = c19781eMo63816f0.mo63818g1();
        byte b11 = (byte) 46;
        if (!(c19781eMo63816f0.readByte() == b11)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        m63522n((jMo63818g1 * 40) + c19781eMo63816f0.mo63818g1());
        while (!c19781eMo63816f0.mo63811c1()) {
            if (!(c19781eMo63816f0.readByte() == b11)) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            m63522n(c19781eMo63816f0.mo63818g1());
        }
    }

    /* renamed from: l */
    public final void m63520l(ByteString byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        m63512d().mo63792M1(byteString);
    }

    /* renamed from: m */
    public final void m63521m(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        m63512d().mo63816f0(value);
    }

    /* renamed from: n */
    public final void m63522n(long j11) {
        InterfaceC19783f interfaceC19783fM63512d = m63512d();
        IntProgression intProgressionStep = RangesKt.step(RangesKt.downTo((((70 - Long.numberOfLeadingZeros(j11)) / 7) - 1) * 7, 0), 7);
        int first = intProgressionStep.getFirst();
        int last = intProgressionStep.getLast();
        int step = intProgressionStep.getStep();
        if (step >= 0) {
            if (first > last) {
                return;
            }
        } else if (first < last) {
            return;
        }
        while (true) {
            interfaceC19783fM63512d.writeByte((first == 0 ? 0 : 128) | ((int) ((j11 >> first) & 127)));
            if (first == last) {
                return;
            } else {
                first += step;
            }
        }
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f58275c, " / ", null, null, 0, null, null, 62, null);
    }
}
