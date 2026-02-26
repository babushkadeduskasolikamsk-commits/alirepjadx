package ra0;

import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.Unit;
import kotlin.jvm.internal.BooleanCompanionObject;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.CharCompanionObject;
import kotlin.jvm.internal.DoubleCompanionObject;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlin.jvm.internal.ShortCompanionObject;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlin.time.Duration;
import kotlin.uuid.Uuid;
import qa0.InterfaceC20417b;
import ua0.C22077a0;
import ua0.C22078a1;
import ua0.C22082b0;
import ua0.C22085b3;
import ua0.C22087c0;
import ua0.C22088c1;
import ua0.C22100e3;
import ua0.C22101f;
import ua0.C22103f1;
import ua0.C22105f3;
import ua0.C22108g1;
import ua0.C22111h;
import ua0.C22115h3;
import ua0.C22116i;
import ua0.C22118i1;
import ua0.C22120i3;
import ua0.C22126k;
import ua0.C22127k0;
import ua0.C22130k3;
import ua0.C22131l;
import ua0.C22132l0;
import ua0.C22135l3;
import ua0.C22145n3;
import ua0.C22149o2;
import ua0.C22150o3;
import ua0.C22155p3;
import ua0.C22156q;
import ua0.C22158q1;
import ua0.C22160q3;
import ua0.C22161r;
import ua0.C22163r1;
import ua0.C22172t2;
import ua0.C22174u0;
import ua0.C22176u2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.C22183w1;

/* renamed from: ra0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20722a {
    /* renamed from: A */
    public static final InterfaceC20417b m66279A(BooleanCompanionObject booleanCompanionObject) {
        Intrinsics.checkNotNullParameter(booleanCompanionObject, "<this>");
        return C22116i.f65724a;
    }

    /* renamed from: B */
    public static final InterfaceC20417b m66280B(ByteCompanionObject byteCompanionObject) {
        Intrinsics.checkNotNullParameter(byteCompanionObject, "<this>");
        return C22131l.f65748a;
    }

    /* renamed from: C */
    public static final InterfaceC20417b m66281C(CharCompanionObject charCompanionObject) {
        Intrinsics.checkNotNullParameter(charCompanionObject, "<this>");
        return C22161r.f65787a;
    }

    /* renamed from: D */
    public static final InterfaceC20417b m66282D(DoubleCompanionObject doubleCompanionObject) {
        Intrinsics.checkNotNullParameter(doubleCompanionObject, "<this>");
        return C22082b0.f65661a;
    }

    /* renamed from: E */
    public static final InterfaceC20417b m66283E(FloatCompanionObject floatCompanionObject) {
        Intrinsics.checkNotNullParameter(floatCompanionObject, "<this>");
        return C22132l0.f65750a;
    }

    /* renamed from: F */
    public static final InterfaceC20417b m66284F(IntCompanionObject intCompanionObject) {
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        return C22178v0.f65814a;
    }

    /* renamed from: G */
    public static final InterfaceC20417b m66285G(LongCompanionObject longCompanionObject) {
        Intrinsics.checkNotNullParameter(longCompanionObject, "<this>");
        return C22108g1.f65701a;
    }

    /* renamed from: H */
    public static final InterfaceC20417b m66286H(ShortCompanionObject shortCompanionObject) {
        Intrinsics.checkNotNullParameter(shortCompanionObject, "<this>");
        return C22176u2.f65811a;
    }

    /* renamed from: I */
    public static final InterfaceC20417b m66287I(StringCompanionObject stringCompanionObject) {
        Intrinsics.checkNotNullParameter(stringCompanionObject, "<this>");
        return C22180v2.f65818a;
    }

    /* renamed from: J */
    public static final InterfaceC20417b m66288J(Duration.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C22087c0.f65667a;
    }

    /* renamed from: K */
    public static final InterfaceC20417b m66289K(Uuid.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C22160q3.f65785a;
    }

    /* renamed from: a */
    public static final InterfaceC20417b m66290a(KClass kClass, InterfaceC20417b elementSerializer) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new C22149o2(kClass, elementSerializer);
    }

    /* renamed from: b */
    public static final InterfaceC20417b m66291b() {
        return C22111h.f65717c;
    }

    /* renamed from: c */
    public static final InterfaceC20417b m66292c() {
        return C22126k.f65742c;
    }

    /* renamed from: d */
    public static final InterfaceC20417b m66293d() {
        return C22156q.f65781c;
    }

    /* renamed from: e */
    public static final InterfaceC20417b m66294e() {
        return C22077a0.f65657c;
    }

    /* renamed from: f */
    public static final InterfaceC20417b m66295f() {
        return C22127k0.f65743c;
    }

    /* renamed from: g */
    public static final InterfaceC20417b m66296g() {
        return C22174u0.f65807c;
    }

    /* renamed from: h */
    public static final InterfaceC20417b m66297h(InterfaceC20417b elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new C22101f(elementSerializer);
    }

    /* renamed from: i */
    public static final InterfaceC20417b m66298i() {
        return C22103f1.f65693c;
    }

    /* renamed from: j */
    public static final InterfaceC20417b m66299j(InterfaceC20417b keySerializer, InterfaceC20417b valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new C22118i1(keySerializer, valueSerializer);
    }

    /* renamed from: k */
    public static final InterfaceC20417b m66300k(InterfaceC20417b keySerializer, InterfaceC20417b valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new C22078a1(keySerializer, valueSerializer);
    }

    /* renamed from: l */
    public static final InterfaceC20417b m66301l() {
        return C22158q1.f65783a;
    }

    /* renamed from: m */
    public static final InterfaceC20417b m66302m(InterfaceC20417b keySerializer, InterfaceC20417b valueSerializer) {
        Intrinsics.checkNotNullParameter(keySerializer, "keySerializer");
        Intrinsics.checkNotNullParameter(valueSerializer, "valueSerializer");
        return new C22183w1(keySerializer, valueSerializer);
    }

    /* renamed from: n */
    public static final InterfaceC20417b m66303n(InterfaceC20417b elementSerializer) {
        Intrinsics.checkNotNullParameter(elementSerializer, "elementSerializer");
        return new C22088c1(elementSerializer);
    }

    /* renamed from: o */
    public static final InterfaceC20417b m66304o() {
        return C22172t2.f65806c;
    }

    /* renamed from: p */
    public static final InterfaceC20417b m66305p(InterfaceC20417b aSerializer, InterfaceC20417b bSerializer, InterfaceC20417b cSerializer) {
        Intrinsics.checkNotNullParameter(aSerializer, "aSerializer");
        Intrinsics.checkNotNullParameter(bSerializer, "bSerializer");
        Intrinsics.checkNotNullParameter(cSerializer, "cSerializer");
        return new C22085b3(aSerializer, bSerializer, cSerializer);
    }

    /* renamed from: q */
    public static final InterfaceC20417b m66306q() {
        return C22100e3.f65689c;
    }

    /* renamed from: r */
    public static final InterfaceC20417b m66307r() {
        return C22115h3.f65723c;
    }

    /* renamed from: s */
    public static final InterfaceC20417b m66308s() {
        return C22130k3.f65747c;
    }

    /* renamed from: t */
    public static final InterfaceC20417b m66309t() {
        return C22145n3.f65762c;
    }

    /* renamed from: u */
    public static final InterfaceC20417b m66310u(InterfaceC20417b interfaceC20417b) {
        Intrinsics.checkNotNullParameter(interfaceC20417b, "<this>");
        return interfaceC20417b.getDescriptor().mo68980b() ? interfaceC20417b : new C22163r1(interfaceC20417b);
    }

    /* renamed from: v */
    public static final InterfaceC20417b m66311v(UByte.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C22105f3.f65695a;
    }

    /* renamed from: w */
    public static final InterfaceC20417b m66312w(UInt.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C22120i3.f65730a;
    }

    /* renamed from: x */
    public static final InterfaceC20417b m66313x(ULong.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C22135l3.f65754a;
    }

    /* renamed from: y */
    public static final InterfaceC20417b m66314y(UShort.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return C22150o3.f65769a;
    }

    /* renamed from: z */
    public static final InterfaceC20417b m66315z(Unit unit) {
        Intrinsics.checkNotNullParameter(unit, "<this>");
        return C22155p3.f65779b;
    }
}
