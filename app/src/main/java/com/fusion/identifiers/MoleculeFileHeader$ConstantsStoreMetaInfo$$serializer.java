package com.fusion.identifiers;

import com.fusion.identifiers.MoleculeFileHeader;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.UnknownFieldException;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.C22109g2;
import ua0.C22131l;
import ua0.C22178v0;
import ua0.InterfaceC22137m0;

/* loaded from: classes.dex */
public final class MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer implements InterfaceC22137m0 {

    /* renamed from: a */
    public static final MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer f27147a;
    private static final /* synthetic */ C22109g2 descriptor;

    static {
        MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer moleculeFileHeader$ConstantsStoreMetaInfo$$serializer = new MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer();
        f27147a = moleculeFileHeader$ConstantsStoreMetaInfo$$serializer;
        C22109g2 c22109g2 = new C22109g2("com.fusion.identifiers.MoleculeFileHeader.ConstantsStoreMetaInfo", moleculeFileHeader$ConstantsStoreMetaInfo$$serializer, 5);
        c22109g2.m70506o("type", false);
        c22109g2.m70510v(new C8778x65407edd(1));
        c22109g2.m70506o("start", false);
        c22109g2.m70510v(new C8778x65407edd(2));
        c22109g2.m70506o("size", false);
        c22109g2.m70510v(new C8778x65407edd(3));
        c22109g2.m70506o("idMode", false);
        c22109g2.m70510v(new C8778x65407edd(4));
        c22109g2.m70506o("sizeMode", false);
        c22109g2.m70510v(new C8778x65407edd(5));
        descriptor = c22109g2;
    }

    @Override // qa0.InterfaceC20416a
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MoleculeFileHeader.ConstantsStoreMetaInfo deserialize(InterfaceC21831e decoder) {
        byte bMo60360e;
        int i11;
        int i12;
        int i13;
        NumberMode numberMode;
        NumberMode numberMode2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        InterfaceC21492f descriptor2 = getDescriptor();
        InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
        InterfaceC20417b[] interfaceC20417bArr = MoleculeFileHeader.ConstantsStoreMetaInfo.f27149f;
        if (interfaceC21829cMo60071b.mo60364n()) {
            bMo60360e = interfaceC21829cMo60071b.mo60360e(descriptor2, 0);
            int iMo60356C = interfaceC21829cMo60071b.mo60356C(descriptor2, 1);
            int iMo60356C2 = interfaceC21829cMo60071b.mo60356C(descriptor2, 2);
            NumberMode numberMode3 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 3, interfaceC20417bArr[3], null);
            numberMode2 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 4, interfaceC20417bArr[4], null);
            i11 = iMo60356C2;
            numberMode = numberMode3;
            i13 = iMo60356C;
            i12 = 31;
        } else {
            NumberMode numberMode4 = null;
            NumberMode numberMode5 = null;
            bMo60360e = 0;
            int iMo60356C3 = 0;
            int i14 = 0;
            int iMo60356C4 = 0;
            boolean z11 = true;
            while (z11) {
                int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                if (iMo60093w == -1) {
                    z11 = false;
                } else if (iMo60093w == 0) {
                    bMo60360e = interfaceC21829cMo60071b.mo60360e(descriptor2, 0);
                    i14 |= 1;
                } else if (iMo60093w == 1) {
                    iMo60356C4 = interfaceC21829cMo60071b.mo60356C(descriptor2, 1);
                    i14 |= 2;
                } else if (iMo60093w == 2) {
                    iMo60356C3 = interfaceC21829cMo60071b.mo60356C(descriptor2, 2);
                    i14 |= 4;
                } else if (iMo60093w == 3) {
                    numberMode4 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 3, interfaceC20417bArr[3], numberMode4);
                    i14 |= 8;
                } else {
                    if (iMo60093w != 4) {
                        throw new UnknownFieldException(iMo60093w);
                    }
                    numberMode5 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 4, interfaceC20417bArr[4], numberMode5);
                    i14 |= 16;
                }
            }
            i11 = iMo60356C3;
            i12 = i14;
            i13 = iMo60356C4;
            numberMode = numberMode4;
            numberMode2 = numberMode5;
        }
        byte b11 = bMo60360e;
        interfaceC21829cMo60071b.mo60072c(descriptor2);
        return new MoleculeFileHeader.ConstantsStoreMetaInfo(i12, b11, i13, i11, numberMode, numberMode2, null);
    }

    @Override // qa0.InterfaceC20427l
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void serialize(InterfaceC21832f encoder, MoleculeFileHeader.ConstantsStoreMetaInfo value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC21492f descriptor2 = getDescriptor();
        InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
        MoleculeFileHeader.ConstantsStoreMetaInfo.m32957g(value, interfaceC21830dMo60114b, descriptor2);
        interfaceC21830dMo60114b.mo60221c(descriptor2);
    }

    @Override // ua0.InterfaceC22137m0
    public InterfaceC20417b[] childSerializers() {
        InterfaceC20417b[] interfaceC20417bArr = MoleculeFileHeader.ConstantsStoreMetaInfo.f27149f;
        InterfaceC20417b interfaceC20417b = interfaceC20417bArr[3];
        InterfaceC20417b interfaceC20417b2 = interfaceC20417bArr[4];
        C22178v0 c22178v0 = C22178v0.f65814a;
        return new InterfaceC20417b[]{C22131l.f65748a, c22178v0, c22178v0, interfaceC20417b, interfaceC20417b2};
    }

    @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
    public InterfaceC21492f getDescriptor() {
        return descriptor;
    }

    @Override // ua0.InterfaceC22137m0
    public InterfaceC20417b[] typeParametersSerializers() {
        return InterfaceC22137m0.a.m70582a(this);
    }
}
