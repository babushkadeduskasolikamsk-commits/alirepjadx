package com.fusion.parser.binary;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.identifiers.AbstractC8784c;
import com.fusion.identifiers.C8782a;
import com.fusion.identifiers.MoleculeFileHeader;
import com.fusion.identifiers.NumberMode;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.ShortCompanionObject;
import p592rx.C21313d;
import p592rx.C21316g;
import p724wx.C22840a;
import p761xx.C23048a;

/* renamed from: com.fusion.parser.binary.e */
/* loaded from: classes.dex */
public final class C8868e {

    /* renamed from: d */
    public static final a f27643d = new a(null);

    /* renamed from: a */
    public final InterfaceC8556a f27644a;

    /* renamed from: b */
    public final C8870g f27645b;

    /* renamed from: c */
    public MoleculeFileHeader f27646c;

    /* renamed from: com.fusion.parser.binary.e$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.fusion.parser.binary.e$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f27647a;

        static {
            int[] iArr = new int[NumberMode.values().length];
            try {
                iArr[NumberMode.WriteByte.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NumberMode.WriteShort.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NumberMode.WriteInt.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27647a = iArr;
        }
    }

    public C8868e(byte[] bytes, InterfaceC8556a interfaceC8556a) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        this.f27644a = interfaceC8556a;
        this.f27645b = new C8870g(bytes);
    }

    /* renamed from: A */
    public final void m33521A() {
        C8870g c8870g = this.f27645b;
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        c8870g.m33562n(moleculeFileHeader.getExpressionsStart());
    }

    /* renamed from: a */
    public final Map m33522a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("readerIndex", Integer.valueOf(this.f27645b.m33552d()));
        linkedHashMap.put("readerSize", Integer.valueOf(this.f27645b.m33553e()));
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        if (moleculeFileHeader != null) {
            linkedHashMap.put("moleculeName", moleculeFileHeader.getMoleculeName());
            linkedHashMap.put("moleculeVersion", moleculeFileHeader.getMoleculeVersion());
            for (MoleculeFileHeader.ConstantsStoreMetaInfo constantsStoreMetaInfo : moleculeFileHeader.m32939b()) {
                C8782a c8782a = C8782a.f27157a;
                linkedHashMap.put(c8782a.m32970d(constantsStoreMetaInfo.getType()) + "Start", Integer.valueOf(constantsStoreMetaInfo.getStart()));
                linkedHashMap.put(c8782a.m32970d(constantsStoreMetaInfo.getType()) + "Size", Integer.valueOf(constantsStoreMetaInfo.getSize()));
            }
            linkedHashMap.put("atomsStart", Integer.valueOf(moleculeFileHeader.getAtomsStart()));
            linkedHashMap.put("atomsSize", Integer.valueOf(moleculeFileHeader.getAtomsSize()));
            linkedHashMap.put("expressionsStart", Integer.valueOf(moleculeFileHeader.getExpressionsStart()));
            linkedHashMap.put("expressionsSize", Integer.valueOf(moleculeFileHeader.getExpressionsSize()));
        }
        return MapsKt.toMap(linkedHashMap);
    }

    /* renamed from: b */
    public final boolean m33523b(byte b11) {
        return b11 == 10 || b11 == 11;
    }

    /* renamed from: c */
    public final byte m33524c() {
        return (byte) (this.f27645b.m33555g() + ByteCompanionObject.MIN_VALUE);
    }

    /* renamed from: d */
    public final byte m33525d() {
        return (byte) (this.f27645b.m33555g() + ByteCompanionObject.MIN_VALUE);
    }

    /* renamed from: e */
    public final int m33526e() {
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        return m33546y(moleculeFileHeader.getAtomChildrenCountMode(), this.f27645b);
    }

    /* renamed from: f */
    public final C21313d m33527f() {
        C21313d c21313dMo32446a;
        byte bM33543v = m33543v();
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        C21313d c21313d = new C21313d(bM33543v, m33546y(moleculeFileHeader.getAtomIdMode(), this.f27645b), null);
        InterfaceC8556a interfaceC8556a = this.f27644a;
        return (interfaceC8556a == null || (c21313dMo32446a = interfaceC8556a.mo32446a(c21313d)) == null) ? c21313d : c21313dMo32446a;
    }

    /* renamed from: g */
    public final C21316g m33528g(C21313d atomTypeId) {
        Intrinsics.checkNotNullParameter(atomTypeId, "atomTypeId");
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        return new C21316g(atomTypeId, m33546y(moleculeFileHeader.getAttributeIdMode(), this.f27645b));
    }

    /* renamed from: h */
    public final boolean m33529h() {
        return this.f27645b.m33555g() != 0;
    }

    /* renamed from: i */
    public final char m33530i() {
        return (char) this.f27645b.m33558j();
    }

    /* renamed from: j */
    public final MoleculeFileHeader m33531j() {
        String strValueOf;
        if (this.f27645b.m33555g() != 1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        short sM33560l = this.f27645b.m33560l();
        C8870g c8870g = this.f27645b;
        String strM33561m = c8870g.m33561m(c8870g.m33560l());
        int iM33558j = this.f27645b.m33558j();
        int iM33558j2 = this.f27645b.m33558j();
        int iM33558j3 = this.f27645b.m33558j();
        int iM33558j4 = this.f27645b.m33558j();
        int iM33558j5 = this.f27645b.m33558j();
        int iM33558j6 = this.f27645b.m33558j();
        int iM33558j7 = this.f27645b.m33558j();
        NumberMode numberModeM33544w = m33544w();
        NumberMode numberModeM33544w2 = m33544w();
        NumberMode numberModeM33544w3 = m33544w();
        NumberMode numberModeM33544w4 = m33544w();
        NumberMode numberModeM33544w5 = m33544w();
        NumberMode numberModeM33544w6 = m33544w();
        NumberMode numberModeM33544w7 = m33544w();
        NumberMode numberModeM33544w8 = m33544w();
        if (sM33560l >= 2) {
            C8870g c8870g2 = this.f27645b;
            strValueOf = c8870g2.m33561m(c8870g2.m33560l());
        } else {
            strValueOf = String.valueOf(iM33558j);
        }
        MoleculeFileHeader moleculeFileHeader = new MoleculeFileHeader(strValueOf, iM33558j2, iM33558j3, iM33558j4, iM33558j5, iM33558j6, iM33558j7, numberModeM33544w, numberModeM33544w2, numberModeM33544w3, numberModeM33544w4, numberModeM33544w5, numberModeM33544w6, numberModeM33544w7, numberModeM33544w8, (String) null, (String) null, (Map) null, (List) null, strM33561m, 491520, (DefaultConstructorMarker) null);
        this.f27646c = moleculeFileHeader;
        return moleculeFileHeader;
    }

    /* renamed from: k */
    public final int m33532k(MoleculeFileHeader.ConstantsStoreMetaInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return m33546y(info.getIdMode(), this.f27645b);
    }

    /* renamed from: l */
    public final void m33533l(MoleculeFileHeader.ConstantsStoreMetaInfo metaInfo, Function1 onValueRead) {
        Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
        Intrinsics.checkNotNullParameter(onValueRead, "onValueRead");
        this.f27645b.m33562n(metaInfo.getStart());
        int iM33546y = m33546y(metaInfo.getIdMode(), this.f27645b);
        for (int i11 = 0; i11 < iM33546y; i11++) {
            onValueRead.invoke(this.f27645b.m33556h(m33546y(metaInfo.getSizeMode(), this.f27645b)));
        }
    }

    /* renamed from: m */
    public final double m33534m() {
        return this.f27645b.m33557i();
    }

    /* renamed from: n */
    public final int m33535n() {
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        return m33546y(moleculeFileHeader.getExpressionArgsCountMode(), this.f27645b);
    }

    /* renamed from: o */
    public final int m33536o() {
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        return m33546y(moleculeFileHeader.getExpressionIdMode(), this.f27645b);
    }

    /* renamed from: p */
    public final byte m33537p() {
        return this.f27645b.m33555g();
    }

    /* renamed from: q */
    public final int m33538q() {
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        return m33546y(moleculeFileHeader.getExpressionIdMode(), this.f27645b);
    }

    /* renamed from: r */
    public final C22840a m33539r() {
        byte bM33543v = m33543v();
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        return new C22840a(bM33543v, m33546y(moleculeFileHeader.getFunctionIdMode(), this.f27645b), null);
    }

    /* renamed from: s */
    public final int m33540s() {
        return this.f27645b.m33558j();
    }

    /* renamed from: t */
    public final long m33541t() {
        return this.f27645b.m33559k();
    }

    /* renamed from: u */
    public final MoleculeFileHeader m33542u() {
        C8870g c8870g = this.f27645b;
        C8782a c8782a = C8782a.f27157a;
        if (c8870g.m33550b(c8782a.m32967a().m32971a())) {
            return m33531j();
        }
        if (this.f27645b.m33550b(c8782a.m32968b().m32971a())) {
            return m33545x(false);
        }
        if (this.f27645b.m33550b(c8782a.m32969c().m32971a())) {
            return m33545x(true);
        }
        throw new IllegalArgumentException("Wrong header: " + this.f27645b.m33554f(0, 8));
    }

    /* renamed from: v */
    public final byte m33543v() {
        return C23048a.m73008b(this.f27645b.m33555g());
    }

    /* renamed from: w */
    public final NumberMode m33544w() {
        return NumberMode.INSTANCE.m32965a(this.f27645b.m33555g());
    }

    /* renamed from: x */
    public final MoleculeFileHeader m33545x(boolean z11) {
        MoleculeFileHeader moleculeFileHeaderM32991a = AbstractC8784c.m32991a(this.f27645b.m33549a(this.f27645b.m33560l()), z11);
        this.f27646c = moleculeFileHeaderM32991a;
        return moleculeFileHeaderM32991a;
    }

    /* renamed from: y */
    public final int m33546y(NumberMode numberMode, C8870g c8870g) {
        int i11 = b.f27647a[numberMode.ordinal()];
        if (i11 == 1) {
            return c8870g.m33555g() + ByteCompanionObject.MIN_VALUE;
        }
        if (i11 == 2) {
            return c8870g.m33560l() - ShortCompanionObject.MIN_VALUE;
        }
        if (i11 == 3) {
            return c8870g.m33558j();
        }
        throw new NoWhenBranchMatchedException();
    }

    /* renamed from: z */
    public final void m33547z() {
        C8870g c8870g = this.f27645b;
        MoleculeFileHeader moleculeFileHeader = this.f27646c;
        Intrinsics.checkNotNull(moleculeFileHeader);
        c8870g.m33562n(moleculeFileHeader.getAtomsStart());
    }
}
