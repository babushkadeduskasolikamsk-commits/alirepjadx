package com.fusion.identifiers;

import com.fusion.identifiers.NumberMode;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import ra0.AbstractC20722a;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22078a1;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\bE\b\u0087\b\u0018\u0000 r2\u00020\u0001:\u00032rsBÅ\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0004\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u000f\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000b\u0012\u0006\u0010\u0011\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000b\u0012\u0006\u0010\u0013\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0016\u0012\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dB\u0091\u0002\b\u0011\u0012\u0006\u0010\u001e\u001a\u00020\u0004\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\b\b\u0001\u0010\n\u001a\u00020\u0004\u0012\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u000e\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0011\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0012\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0013\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0001\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0001\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\u0016\b\u0001\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0016\u0012\u0010\b\u0001\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0018\u0012\n\b\u0001\u0010\u001b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b\u001c\u0010!J(\u0010(\u001a\u00020'2\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%HÁ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b,\u0010-J\u001a\u00100\u001a\u00020/2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b2\u00103\u0012\u0004\b5\u00106\u001a\u0004\b4\u0010+R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u00108\u0012\u0004\b:\u00106\u001a\u0004\b9\u0010-R \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00108\u0012\u0004\b=\u00106\u001a\u0004\b<\u0010-R \u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u00108\u0012\u0004\b@\u00106\u001a\u0004\b?\u0010-R \u0010\b\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bA\u00108\u0012\u0004\bC\u00106\u001a\u0004\bB\u0010-R \u0010\t\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bD\u00108\u0012\u0004\bE\u00106\u001a\u0004\bD\u0010-R \u0010\n\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bF\u00108\u0012\u0004\bG\u00106\u001a\u0004\bA\u0010-R(\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bH\u0010I\u0012\u0004\bM\u00106\u001a\u0004\b;\u0010J\"\u0004\bK\u0010LR(\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bN\u0010I\u0012\u0004\bP\u00106\u001a\u0004\bH\u0010J\"\u0004\bO\u0010LR(\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bB\u0010I\u0012\u0004\bS\u00106\u001a\u0004\bQ\u0010J\"\u0004\bR\u0010LR(\u0010\u000f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b?\u0010I\u0012\u0004\bV\u00106\u001a\u0004\bT\u0010J\"\u0004\bU\u0010LR(\u0010\u0010\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bW\u0010I\u0012\u0004\bY\u00106\u001a\u0004\bN\u0010J\"\u0004\bX\u0010LR(\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\bZ\u0010I\u0012\u0004\b\\\u00106\u001a\u0004\bZ\u0010J\"\u0004\b[\u0010LR(\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b]\u0010I\u0012\u0004\b_\u00106\u001a\u0004\b>\u0010J\"\u0004\b^\u0010LR(\u0010\u0013\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b4\u0010I\u0012\u0004\ba\u00106\u001a\u0004\bF\u0010J\"\u0004\b`\u0010LR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bb\u00103\u0012\u0004\bd\u00106\u001a\u0004\bc\u0010+R\"\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b(\u00103\u0012\u0004\be\u00106\u001a\u0004\bb\u0010+R,\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00168\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bf\u0010g\u0012\u0004\bi\u00106\u001a\u0004\bW\u0010hR&\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bj\u0010k\u0012\u0004\bn\u00106\u001a\u0004\bl\u0010mR \u0010\u001b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bo\u00103\u0012\u0004\bp\u00106\u001a\u0004\b]\u0010+R\u0017\u0010q\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188F¢\u0006\u0006\u001a\u0004\b7\u0010m¨\u0006t"}, m57991d2 = {"Lcom/fusion/identifiers/MoleculeFileHeader;", "", "", "moleculeVersion", "", "stringsStart", "stringsSize", "expressionsStart", "expressionsSize", "atomsStart", "atomsSize", "Lcom/fusion/identifiers/NumberMode;", "atomChildrenCountMode", "expressionArgsCountMode", "stringIdMode", "stringSizeMode", "expressionIdMode", "functionIdMode", "atomIdMode", "attributeIdMode", "compilerVersion", "targetFusion", "", "extra", "", "Lcom/fusion/identifiers/MoleculeFileHeader$ConstantsStoreMetaInfo;", "constantsStores", "moleculeName", "<init>", "(Ljava/lang/String;IIIIIILcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;)V", "seen1", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/lang/String;IIIIIILcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/List;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "q", "(Lcom/fusion/identifiers/MoleculeFileHeader;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "o", "getMoleculeVersion$annotations", "()V", "b", "I", "getStringsStart", "getStringsStart$annotations", "c", "getStringsSize", "getStringsSize$annotations", "d", "k", "getExpressionsStart$annotations", "e", "j", "getExpressionsSize$annotations", "f", "getAtomsStart$annotations", "g", "getAtomsSize$annotations", "h", "Lcom/fusion/identifiers/NumberMode;", "()Lcom/fusion/identifiers/NumberMode;", "setAtomChildrenCountMode", "(Lcom/fusion/identifiers/NumberMode;)V", "getAtomChildrenCountMode$annotations", "i", "setExpressionArgsCountMode", "getExpressionArgsCountMode$annotations", "getStringIdMode", "setStringIdMode", "getStringIdMode$annotations", "getStringSizeMode", "setStringSizeMode", "getStringSizeMode$annotations", "l", "setExpressionIdMode", "getExpressionIdMode$annotations", "m", "setFunctionIdMode", "getFunctionIdMode$annotations", "n", "setAtomIdMode", "getAtomIdMode$annotations", "setAttributeIdMode", "getAttributeIdMode$annotations", "p", "getCompilerVersion", "getCompilerVersion$annotations", "getTargetFusion$annotations", "r", "Ljava/util/Map;", "()Ljava/util/Map;", "getExtra$annotations", "s", "Ljava/util/List;", "getConstantsStores", "()Ljava/util/List;", "getConstantsStores$annotations", "t", "getMoleculeName$annotations", "allConstantStoresInfo", "Companion", "ConstantsStoreMetaInfo", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final /* data */ class MoleculeFileHeader {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: u */
    public static final InterfaceC20417b[] f27126u;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String moleculeVersion;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int stringsStart;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int stringsSize;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int expressionsStart;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int expressionsSize;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int atomsStart;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int atomsSize;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public NumberMode atomChildrenCountMode;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public NumberMode expressionArgsCountMode;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public NumberMode stringIdMode;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public NumberMode stringSizeMode;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public NumberMode expressionIdMode;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public NumberMode functionIdMode;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public NumberMode atomIdMode;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public NumberMode attributeIdMode;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final String compilerVersion;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final String targetFusion;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final Map extra;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final List constantsStores;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final String moleculeName;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/fusion/identifiers/MoleculeFileHeader$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/fusion/identifiers/MoleculeFileHeader;", "serializer", "()Lqa0/b;", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C8779a.f27155a;
        }

        public Companion() {
        }
    }

    /* renamed from: com.fusion.identifiers.MoleculeFileHeader$a */
    public static final class C8779a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C8779a f27155a;
        private static final /* synthetic */ C22109g2 descriptor;

        static {
            C8779a c8779a = new C8779a();
            f27155a = c8779a;
            C22109g2 c22109g2 = new C22109g2("com.fusion.identifiers.MoleculeFileHeader", c8779a, 20);
            c22109g2.m70506o("moleculeVersion", false);
            c22109g2.m70510v(new C8778x65407edd(1));
            c22109g2.m70506o("stringsStart", false);
            c22109g2.m70510v(new C8778x65407edd(2));
            c22109g2.m70506o("stringsSize", false);
            c22109g2.m70510v(new C8778x65407edd(3));
            c22109g2.m70506o("expressionsStart", false);
            c22109g2.m70510v(new C8778x65407edd(4));
            c22109g2.m70506o("expressionsSize", false);
            c22109g2.m70510v(new C8778x65407edd(5));
            c22109g2.m70506o("atomsStart", false);
            c22109g2.m70510v(new C8778x65407edd(6));
            c22109g2.m70506o("atomsSize", false);
            c22109g2.m70510v(new C8778x65407edd(7));
            c22109g2.m70506o("atomChildrenCountMode", false);
            c22109g2.m70510v(new C8778x65407edd(8));
            c22109g2.m70506o("expressionArgsCountMode", false);
            c22109g2.m70510v(new C8778x65407edd(9));
            c22109g2.m70506o("stringIdMode", false);
            c22109g2.m70510v(new C8778x65407edd(10));
            c22109g2.m70506o("stringSizeMode", false);
            c22109g2.m70510v(new C8778x65407edd(11));
            c22109g2.m70506o("expressionIdMode", false);
            c22109g2.m70510v(new C8778x65407edd(12));
            c22109g2.m70506o("functionIdMode", false);
            c22109g2.m70510v(new C8778x65407edd(13));
            c22109g2.m70506o("atomIdMode", false);
            c22109g2.m70510v(new C8778x65407edd(14));
            c22109g2.m70506o("attributeIdMode", false);
            c22109g2.m70510v(new C8778x65407edd(15));
            c22109g2.m70506o("compilerVersion", true);
            c22109g2.m70510v(new C8778x65407edd(16));
            c22109g2.m70506o("targetFusion", true);
            c22109g2.m70510v(new C8778x65407edd(17));
            c22109g2.m70506o("extra", true);
            c22109g2.m70510v(new C8778x65407edd(18));
            c22109g2.m70506o("constantsStores", true);
            c22109g2.m70510v(new C8778x65407edd(19));
            c22109g2.m70506o("moleculeName", false);
            c22109g2.m70510v(new C8778x65407edd(20));
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MoleculeFileHeader deserialize(InterfaceC21831e decoder) {
            int i11;
            NumberMode numberMode;
            NumberMode numberMode2;
            NumberMode numberMode3;
            NumberMode numberMode4;
            String str;
            NumberMode numberMode5;
            NumberMode numberMode6;
            NumberMode numberMode7;
            Map map;
            String str2;
            NumberMode numberMode8;
            List list;
            int i12;
            int i13;
            int i14;
            int i15;
            String str3;
            String strMo60357D;
            int i16;
            int i17;
            int i18;
            int i19;
            int i21;
            NumberMode numberMode9;
            int i22;
            NumberMode numberMode10;
            int i23;
            int i24;
            int i25;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(descriptor2);
            InterfaceC20417b[] interfaceC20417bArr = MoleculeFileHeader.f27126u;
            if (interfaceC21829cMo60071b.mo60364n()) {
                String strMo60357D2 = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                int iMo60356C = interfaceC21829cMo60071b.mo60356C(descriptor2, 1);
                int iMo60356C2 = interfaceC21829cMo60071b.mo60356C(descriptor2, 2);
                int iMo60356C3 = interfaceC21829cMo60071b.mo60356C(descriptor2, 3);
                int iMo60356C4 = interfaceC21829cMo60071b.mo60356C(descriptor2, 4);
                int iMo60356C5 = interfaceC21829cMo60071b.mo60356C(descriptor2, 5);
                int iMo60356C6 = interfaceC21829cMo60071b.mo60356C(descriptor2, 6);
                NumberMode numberMode11 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 7, interfaceC20417bArr[7], null);
                NumberMode numberMode12 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 8, interfaceC20417bArr[8], null);
                NumberMode numberMode13 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 9, interfaceC20417bArr[9], null);
                NumberMode numberMode14 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 10, interfaceC20417bArr[10], null);
                NumberMode numberMode15 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 11, interfaceC20417bArr[11], null);
                NumberMode numberMode16 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 12, interfaceC20417bArr[12], null);
                NumberMode numberMode17 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 13, interfaceC20417bArr[13], null);
                NumberMode numberMode18 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 14, interfaceC20417bArr[14], null);
                C22180v2 c22180v2 = C22180v2.f65818a;
                String str4 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 15, c22180v2, null);
                String str5 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 16, c22180v2, null);
                Map map2 = (Map) interfaceC21829cMo60071b.mo60215u(descriptor2, 17, interfaceC20417bArr[17], null);
                list = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 18, interfaceC20417bArr[18], null);
                str3 = strMo60357D2;
                i17 = iMo60356C;
                numberMode7 = numberMode11;
                i16 = iMo60356C6;
                i12 = iMo60356C5;
                i13 = iMo60356C3;
                numberMode6 = numberMode13;
                i14 = iMo60356C4;
                i15 = iMo60356C2;
                strMo60357D = interfaceC21829cMo60071b.mo60357D(descriptor2, 19);
                numberMode4 = numberMode14;
                numberMode8 = numberMode12;
                map = map2;
                str = str5;
                str2 = str4;
                numberMode = numberMode18;
                numberMode2 = numberMode17;
                numberMode3 = numberMode16;
                numberMode5 = numberMode15;
                i11 = 1048575;
            } else {
                NumberMode numberMode19 = null;
                NumberMode numberMode20 = null;
                NumberMode numberMode21 = null;
                NumberMode numberMode22 = null;
                NumberMode numberMode23 = null;
                String str6 = null;
                NumberMode numberMode24 = null;
                NumberMode numberMode25 = null;
                Map map3 = null;
                String str7 = null;
                NumberMode numberMode26 = null;
                String strMo60357D3 = null;
                List list2 = null;
                String strMo60357D4 = null;
                int iMo60356C7 = 0;
                int iMo60356C8 = 0;
                int iMo60356C9 = 0;
                int iMo60356C10 = 0;
                int iMo60356C11 = 0;
                int iMo60356C12 = 0;
                char c11 = 7;
                char c12 = '\b';
                char c13 = '\t';
                char c14 = '\n';
                int i26 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(descriptor2);
                    switch (iMo60093w) {
                        case -1:
                            i18 = i26;
                            iMo60356C8 = iMo60356C8;
                            iMo60356C7 = iMo60356C7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            z11 = false;
                            i26 = i18;
                        case 0:
                            i19 = iMo60356C7;
                            int i27 = i26;
                            i21 = iMo60356C8;
                            numberMode9 = numberMode19;
                            strMo60357D3 = interfaceC21829cMo60071b.mo60357D(descriptor2, 0);
                            i18 = i27 | 1;
                            numberMode19 = numberMode9;
                            iMo60356C8 = i21;
                            iMo60356C7 = i19;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 1:
                            i18 = i26 | 2;
                            numberMode19 = numberMode19;
                            iMo60356C7 = interfaceC21829cMo60071b.mo60356C(descriptor2, 1);
                            iMo60356C8 = iMo60356C8;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 2:
                            i19 = iMo60356C7;
                            int i28 = i26;
                            i21 = iMo60356C8;
                            numberMode9 = numberMode19;
                            iMo60356C12 = interfaceC21829cMo60071b.mo60356C(descriptor2, 2);
                            i18 = i28 | 4;
                            numberMode19 = numberMode9;
                            iMo60356C8 = i21;
                            iMo60356C7 = i19;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 3:
                            i19 = iMo60356C7;
                            int i29 = i26;
                            i21 = iMo60356C8;
                            numberMode9 = numberMode19;
                            iMo60356C10 = interfaceC21829cMo60071b.mo60356C(descriptor2, 3);
                            i18 = i29 | 8;
                            numberMode19 = numberMode9;
                            iMo60356C8 = i21;
                            iMo60356C7 = i19;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 4:
                            i19 = iMo60356C7;
                            int i31 = i26;
                            i21 = iMo60356C8;
                            numberMode9 = numberMode19;
                            iMo60356C11 = interfaceC21829cMo60071b.mo60356C(descriptor2, 4);
                            i18 = i31 | 16;
                            numberMode19 = numberMode9;
                            iMo60356C8 = i21;
                            iMo60356C7 = i19;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 5:
                            i19 = iMo60356C7;
                            int i32 = i26;
                            i21 = iMo60356C8;
                            numberMode9 = numberMode19;
                            iMo60356C9 = interfaceC21829cMo60071b.mo60356C(descriptor2, 5);
                            i18 = i32 | 32;
                            numberMode19 = numberMode9;
                            iMo60356C8 = i21;
                            iMo60356C7 = i19;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 6:
                            i26 |= 64;
                            numberMode19 = numberMode19;
                            iMo60356C8 = interfaceC21829cMo60071b.mo60356C(descriptor2, 6);
                            iMo60356C7 = iMo60356C7;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                        case 7:
                            i19 = iMo60356C7;
                            int i33 = i26;
                            i21 = iMo60356C8;
                            NumberMode numberMode27 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 7, interfaceC20417bArr[c11], numberMode19);
                            i18 = i33 | 128;
                            numberMode19 = numberMode27;
                            list2 = list2;
                            iMo60356C8 = i21;
                            iMo60356C7 = i19;
                            c11 = 7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 8:
                            numberMode26 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 8, interfaceC20417bArr[c12], numberMode26);
                            i18 = i26 | 256;
                            numberMode19 = numberMode19;
                            iMo60356C8 = iMo60356C8;
                            iMo60356C7 = iMo60356C7;
                            c12 = '\b';
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 9:
                            numberMode25 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 9, interfaceC20417bArr[c13], numberMode25);
                            i18 = i26 | 512;
                            numberMode19 = numberMode19;
                            iMo60356C8 = iMo60356C8;
                            iMo60356C7 = iMo60356C7;
                            c13 = '\t';
                            c14 = '\n';
                            i26 = i18;
                        case 10:
                            numberMode23 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 10, interfaceC20417bArr[c14], numberMode23);
                            i18 = i26 | 1024;
                            numberMode19 = numberMode19;
                            iMo60356C8 = iMo60356C8;
                            iMo60356C7 = iMo60356C7;
                            c14 = '\n';
                            i26 = i18;
                        case 11:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            int i34 = i26;
                            i23 = iMo60356C8;
                            numberMode24 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 11, interfaceC20417bArr[11], numberMode24);
                            i18 = i34 | 2048;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 12:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            int i35 = i26;
                            i23 = iMo60356C8;
                            numberMode22 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 12, interfaceC20417bArr[12], numberMode22);
                            i18 = i35 | 4096;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 13:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            int i36 = i26;
                            i23 = iMo60356C8;
                            numberMode21 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 13, interfaceC20417bArr[13], numberMode21);
                            i18 = i36 | 8192;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 14:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            int i37 = i26;
                            i23 = iMo60356C8;
                            numberMode20 = (NumberMode) interfaceC21829cMo60071b.mo60215u(descriptor2, 14, interfaceC20417bArr[14], numberMode20);
                            i18 = i37 | 16384;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 15:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            i24 = i26;
                            i23 = iMo60356C8;
                            str7 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 15, C22180v2.f65818a, str7);
                            i25 = 32768;
                            i18 = i24 | i25;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 16:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            i24 = i26;
                            i23 = iMo60356C8;
                            str6 = (String) interfaceC21829cMo60071b.mo60363l(descriptor2, 16, C22180v2.f65818a, str6);
                            i25 = 65536;
                            i18 = i24 | i25;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 17:
                            i22 = iMo60356C7;
                            numberMode10 = numberMode19;
                            i24 = i26;
                            i23 = iMo60356C8;
                            map3 = (Map) interfaceC21829cMo60071b.mo60215u(descriptor2, 17, interfaceC20417bArr[17], map3);
                            i25 = 131072;
                            i18 = i24 | i25;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 18:
                            i22 = iMo60356C7;
                            int i38 = i26;
                            i23 = iMo60356C8;
                            numberMode10 = numberMode19;
                            list2 = (List) interfaceC21829cMo60071b.mo60215u(descriptor2, 18, interfaceC20417bArr[18], list2);
                            i18 = i38 | 262144;
                            numberMode19 = numberMode10;
                            iMo60356C8 = i23;
                            iMo60356C7 = i22;
                            i26 = i18;
                        case 19:
                            strMo60357D4 = interfaceC21829cMo60071b.mo60357D(descriptor2, 19);
                            i26 |= 524288;
                        default:
                            throw new UnknownFieldException(iMo60093w);
                    }
                }
                i11 = i26;
                numberMode = numberMode20;
                numberMode2 = numberMode21;
                numberMode3 = numberMode22;
                numberMode4 = numberMode23;
                str = str6;
                numberMode5 = numberMode24;
                numberMode6 = numberMode25;
                numberMode7 = numberMode19;
                map = map3;
                str2 = str7;
                numberMode8 = numberMode26;
                list = list2;
                i12 = iMo60356C9;
                i13 = iMo60356C10;
                i14 = iMo60356C11;
                i15 = iMo60356C12;
                str3 = strMo60357D3;
                strMo60357D = strMo60357D4;
                i16 = iMo60356C8;
                i17 = iMo60356C7;
            }
            interfaceC21829cMo60071b.mo60072c(descriptor2);
            return new MoleculeFileHeader(i11, str3, i17, i15, i13, i14, i12, i16, numberMode7, numberMode8, numberMode6, numberMode4, numberMode5, numberMode3, numberMode2, numberMode, str2, str, map, list, strMo60357D, (AbstractC22159q2) null);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void serialize(InterfaceC21832f encoder, MoleculeFileHeader value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f descriptor2 = getDescriptor();
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(descriptor2);
            MoleculeFileHeader.m32938q(value, interfaceC21830dMo60114b, descriptor2);
            interfaceC21830dMo60114b.mo60221c(descriptor2);
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] childSerializers() {
            InterfaceC20417b[] interfaceC20417bArr = MoleculeFileHeader.f27126u;
            C22180v2 c22180v2 = C22180v2.f65818a;
            InterfaceC20417b interfaceC20417b = interfaceC20417bArr[7];
            InterfaceC20417b interfaceC20417b2 = interfaceC20417bArr[8];
            InterfaceC20417b interfaceC20417b3 = interfaceC20417bArr[9];
            InterfaceC20417b interfaceC20417b4 = interfaceC20417bArr[10];
            InterfaceC20417b interfaceC20417b5 = interfaceC20417bArr[11];
            InterfaceC20417b interfaceC20417b6 = interfaceC20417bArr[12];
            InterfaceC20417b interfaceC20417b7 = interfaceC20417bArr[13];
            InterfaceC20417b interfaceC20417b8 = interfaceC20417bArr[14];
            InterfaceC20417b interfaceC20417bM66310u = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417bM66310u2 = AbstractC20722a.m66310u(c22180v2);
            InterfaceC20417b interfaceC20417b9 = interfaceC20417bArr[17];
            InterfaceC20417b interfaceC20417b10 = interfaceC20417bArr[18];
            C22178v0 c22178v0 = C22178v0.f65814a;
            return new InterfaceC20417b[]{c22180v2, c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, c22178v0, interfaceC20417b, interfaceC20417b2, interfaceC20417b3, interfaceC20417b4, interfaceC20417b5, interfaceC20417b6, interfaceC20417b7, interfaceC20417b8, interfaceC20417bM66310u, interfaceC20417bM66310u2, interfaceC20417b9, interfaceC20417b10, c22180v2};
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

    static {
        NumberMode.Companion companion = NumberMode.INSTANCE;
        InterfaceC20417b interfaceC20417bSerializer = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer2 = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer3 = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer4 = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer5 = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer6 = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer7 = companion.serializer();
        InterfaceC20417b interfaceC20417bSerializer8 = companion.serializer();
        C22180v2 c22180v2 = C22180v2.f65818a;
        f27126u = new InterfaceC20417b[]{null, null, null, null, null, null, null, interfaceC20417bSerializer, interfaceC20417bSerializer2, interfaceC20417bSerializer3, interfaceC20417bSerializer4, interfaceC20417bSerializer5, interfaceC20417bSerializer6, interfaceC20417bSerializer7, interfaceC20417bSerializer8, null, null, new C22078a1(c22180v2, c22180v2), new C22101f(MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer.f27147a), null};
    }

    public /* synthetic */ MoleculeFileHeader(int i11, String str, int i12, int i13, int i14, int i15, int i16, int i17, NumberMode numberMode, NumberMode numberMode2, NumberMode numberMode3, NumberMode numberMode4, NumberMode numberMode5, NumberMode numberMode6, NumberMode numberMode7, NumberMode numberMode8, String str2, String str3, Map map, List list, String str4, AbstractC22159q2 abstractC22159q2) {
        if (557055 != (i11 & 557055)) {
            AbstractC22084b2.m70440a(i11, 557055, C8779a.f27155a.getDescriptor());
        }
        this.moleculeVersion = str;
        this.stringsStart = i12;
        this.stringsSize = i13;
        this.expressionsStart = i14;
        this.expressionsSize = i15;
        this.atomsStart = i16;
        this.atomsSize = i17;
        this.atomChildrenCountMode = numberMode;
        this.expressionArgsCountMode = numberMode2;
        this.stringIdMode = numberMode3;
        this.stringSizeMode = numberMode4;
        this.expressionIdMode = numberMode5;
        this.functionIdMode = numberMode6;
        this.atomIdMode = numberMode7;
        this.attributeIdMode = numberMode8;
        if ((32768 & i11) == 0) {
            this.compilerVersion = null;
        } else {
            this.compilerVersion = str2;
        }
        if ((65536 & i11) == 0) {
            this.targetFusion = null;
        } else {
            this.targetFusion = str3;
        }
        this.extra = (131072 & i11) == 0 ? MapsKt.emptyMap() : map;
        this.constantsStores = (i11 & 262144) == 0 ? CollectionsKt.emptyList() : list;
        this.moleculeName = str4;
    }

    /* renamed from: q */
    public static final /* synthetic */ void m32938q(MoleculeFileHeader self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f27126u;
        output.mo69759s(serialDesc, 0, self.moleculeVersion);
        output.mo69757m(serialDesc, 1, self.stringsStart);
        output.mo69757m(serialDesc, 2, self.stringsSize);
        output.mo69757m(serialDesc, 3, self.expressionsStart);
        output.mo69757m(serialDesc, 4, self.expressionsSize);
        output.mo69757m(serialDesc, 5, self.atomsStart);
        output.mo69757m(serialDesc, 6, self.atomsSize);
        output.mo69755k(serialDesc, 7, interfaceC20417bArr[7], self.atomChildrenCountMode);
        output.mo69755k(serialDesc, 8, interfaceC20417bArr[8], self.expressionArgsCountMode);
        output.mo69755k(serialDesc, 9, interfaceC20417bArr[9], self.stringIdMode);
        output.mo69755k(serialDesc, 10, interfaceC20417bArr[10], self.stringSizeMode);
        output.mo69755k(serialDesc, 11, interfaceC20417bArr[11], self.expressionIdMode);
        output.mo69755k(serialDesc, 12, interfaceC20417bArr[12], self.functionIdMode);
        output.mo69755k(serialDesc, 13, interfaceC20417bArr[13], self.atomIdMode);
        output.mo69755k(serialDesc, 14, interfaceC20417bArr[14], self.attributeIdMode);
        if (output.mo60133u(serialDesc, 15) || self.compilerVersion != null) {
            output.mo60156D(serialDesc, 15, C22180v2.f65818a, self.compilerVersion);
        }
        if (output.mo60133u(serialDesc, 16) || self.targetFusion != null) {
            output.mo60156D(serialDesc, 16, C22180v2.f65818a, self.targetFusion);
        }
        if (output.mo60133u(serialDesc, 17) || !Intrinsics.areEqual(self.extra, MapsKt.emptyMap())) {
            output.mo69755k(serialDesc, 17, interfaceC20417bArr[17], self.extra);
        }
        if (output.mo60133u(serialDesc, 18) || !Intrinsics.areEqual(self.constantsStores, CollectionsKt.emptyList())) {
            output.mo69755k(serialDesc, 18, interfaceC20417bArr[18], self.constantsStores);
        }
        output.mo69759s(serialDesc, 19, self.moleculeName);
    }

    /* renamed from: b */
    public final List m32939b() {
        return CollectionsKt.plus((Collection) CollectionsKt.listOf(new ConstantsStoreMetaInfo((byte) 3, this.stringsStart, this.stringsSize, this.stringIdMode, this.stringSizeMode)), (Iterable) this.constantsStores);
    }

    /* renamed from: c, reason: from getter */
    public final NumberMode getAtomChildrenCountMode() {
        return this.atomChildrenCountMode;
    }

    /* renamed from: d, reason: from getter */
    public final NumberMode getAtomIdMode() {
        return this.atomIdMode;
    }

    /* renamed from: e, reason: from getter */
    public final int getAtomsSize() {
        return this.atomsSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoleculeFileHeader)) {
            return false;
        }
        MoleculeFileHeader moleculeFileHeader = (MoleculeFileHeader) other;
        return Intrinsics.areEqual(this.moleculeVersion, moleculeFileHeader.moleculeVersion) && this.stringsStart == moleculeFileHeader.stringsStart && this.stringsSize == moleculeFileHeader.stringsSize && this.expressionsStart == moleculeFileHeader.expressionsStart && this.expressionsSize == moleculeFileHeader.expressionsSize && this.atomsStart == moleculeFileHeader.atomsStart && this.atomsSize == moleculeFileHeader.atomsSize && this.atomChildrenCountMode == moleculeFileHeader.atomChildrenCountMode && this.expressionArgsCountMode == moleculeFileHeader.expressionArgsCountMode && this.stringIdMode == moleculeFileHeader.stringIdMode && this.stringSizeMode == moleculeFileHeader.stringSizeMode && this.expressionIdMode == moleculeFileHeader.expressionIdMode && this.functionIdMode == moleculeFileHeader.functionIdMode && this.atomIdMode == moleculeFileHeader.atomIdMode && this.attributeIdMode == moleculeFileHeader.attributeIdMode && Intrinsics.areEqual(this.compilerVersion, moleculeFileHeader.compilerVersion) && Intrinsics.areEqual(this.targetFusion, moleculeFileHeader.targetFusion) && Intrinsics.areEqual(this.extra, moleculeFileHeader.extra) && Intrinsics.areEqual(this.constantsStores, moleculeFileHeader.constantsStores) && Intrinsics.areEqual(this.moleculeName, moleculeFileHeader.moleculeName);
    }

    /* renamed from: f, reason: from getter */
    public final int getAtomsStart() {
        return this.atomsStart;
    }

    /* renamed from: g, reason: from getter */
    public final NumberMode getAttributeIdMode() {
        return this.attributeIdMode;
    }

    /* renamed from: h, reason: from getter */
    public final NumberMode getExpressionArgsCountMode() {
        return this.expressionArgsCountMode;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((this.moleculeVersion.hashCode() * 31) + this.stringsStart) * 31) + this.stringsSize) * 31) + this.expressionsStart) * 31) + this.expressionsSize) * 31) + this.atomsStart) * 31) + this.atomsSize) * 31) + this.atomChildrenCountMode.hashCode()) * 31) + this.expressionArgsCountMode.hashCode()) * 31) + this.stringIdMode.hashCode()) * 31) + this.stringSizeMode.hashCode()) * 31) + this.expressionIdMode.hashCode()) * 31) + this.functionIdMode.hashCode()) * 31) + this.atomIdMode.hashCode()) * 31) + this.attributeIdMode.hashCode()) * 31;
        String str = this.compilerVersion;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.targetFusion;
        return ((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.extra.hashCode()) * 31) + this.constantsStores.hashCode()) * 31) + this.moleculeName.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final NumberMode getExpressionIdMode() {
        return this.expressionIdMode;
    }

    /* renamed from: j, reason: from getter */
    public final int getExpressionsSize() {
        return this.expressionsSize;
    }

    /* renamed from: k, reason: from getter */
    public final int getExpressionsStart() {
        return this.expressionsStart;
    }

    /* renamed from: l, reason: from getter */
    public final Map getExtra() {
        return this.extra;
    }

    /* renamed from: m, reason: from getter */
    public final NumberMode getFunctionIdMode() {
        return this.functionIdMode;
    }

    /* renamed from: n, reason: from getter */
    public final String getMoleculeName() {
        return this.moleculeName;
    }

    /* renamed from: o, reason: from getter */
    public final String getMoleculeVersion() {
        return this.moleculeVersion;
    }

    /* renamed from: p, reason: from getter */
    public final String getTargetFusion() {
        return this.targetFusion;
    }

    public String toString() {
        return "MoleculeFileHeader(moleculeVersion=" + this.moleculeVersion + ", stringsStart=" + this.stringsStart + ", stringsSize=" + this.stringsSize + ", expressionsStart=" + this.expressionsStart + ", expressionsSize=" + this.expressionsSize + ", atomsStart=" + this.atomsStart + ", atomsSize=" + this.atomsSize + ", atomChildrenCountMode=" + this.atomChildrenCountMode + ", expressionArgsCountMode=" + this.expressionArgsCountMode + ", stringIdMode=" + this.stringIdMode + ", stringSizeMode=" + this.stringSizeMode + ", expressionIdMode=" + this.expressionIdMode + ", functionIdMode=" + this.functionIdMode + ", atomIdMode=" + this.atomIdMode + ", attributeIdMode=" + this.attributeIdMode + ", compilerVersion=" + this.compilerVersion + ", targetFusion=" + this.targetFusion + ", extra=" + this.extra + ", constantsStores=" + this.constantsStores + ", moleculeName=" + this.moleculeName + ")";
    }

    @Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0087\b\u0018\u0000 22\u00020\u0001:\u000232B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bBQ\b\u0011\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0001\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\n\u0010\u000fJ(\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013HÁ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001f\u0010 R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b!\u0010\"\u0012\u0004\b%\u0010&\u001a\u0004\b#\u0010$R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b'\u0010(\u0012\u0004\b*\u0010&\u001a\u0004\b)\u0010\u001cR \u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b+\u0010(\u0012\u0004\b,\u0010&\u001a\u0004\b+\u0010\u001cR \u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b-\u0010.\u0012\u0004\b0\u0010&\u001a\u0004\b'\u0010/R \u0010\t\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010.\u0012\u0004\b1\u0010&\u001a\u0004\b-\u0010/¨\u00064"}, m57991d2 = {"Lcom/fusion/identifiers/MoleculeFileHeader$ConstantsStoreMetaInfo;", "", "", "type", "", "start", "size", "Lcom/fusion/identifiers/NumberMode;", "idMode", "sizeMode", "<init>", "(BIILcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;)V", "seen1", "Lua0/q2;", "serializationConstructorMarker", "(IBIILcom/fusion/identifiers/NumberMode;Lcom/fusion/identifiers/NumberMode;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "g", "(Lcom/fusion/identifiers/MoleculeFileHeader$ConstantsStoreMetaInfo;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "B", "f", "()B", "getType$annotations", "()V", "b", "I", "e", "getStart$annotations", "c", "getSize$annotations", "d", "Lcom/fusion/identifiers/NumberMode;", "()Lcom/fusion/identifiers/NumberMode;", "getIdMode$annotations", "getSizeMode$annotations", "Companion", "$serializer", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class ConstantsStoreMetaInfo {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: f */
        public static final InterfaceC20417b[] f27149f;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final byte type;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final int start;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final NumberMode idMode;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final NumberMode sizeMode;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/fusion/identifiers/MoleculeFileHeader$ConstantsStoreMetaInfo$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/fusion/identifiers/MoleculeFileHeader$ConstantsStoreMetaInfo;", "serializer", "()Lqa0/b;", "fusion-identifiers"}, m57992k = 1, m57993mv = {1, 9, 0}, m57995xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer.f27147a;
            }

            public Companion() {
            }
        }

        static {
            NumberMode.Companion companion = NumberMode.INSTANCE;
            f27149f = new InterfaceC20417b[]{null, null, null, companion.serializer(), companion.serializer()};
        }

        public ConstantsStoreMetaInfo(byte b11, int i11, int i12, NumberMode idMode, NumberMode sizeMode) {
            Intrinsics.checkNotNullParameter(idMode, "idMode");
            Intrinsics.checkNotNullParameter(sizeMode, "sizeMode");
            this.type = b11;
            this.start = i11;
            this.size = i12;
            this.idMode = idMode;
            this.sizeMode = sizeMode;
        }

        /* renamed from: g */
        public static final /* synthetic */ void m32957g(ConstantsStoreMetaInfo self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            InterfaceC20417b[] interfaceC20417bArr = f27149f;
            output.mo69758p(serialDesc, 0, self.type);
            output.mo69757m(serialDesc, 1, self.start);
            output.mo69757m(serialDesc, 2, self.size);
            output.mo69755k(serialDesc, 3, interfaceC20417bArr[3], self.idMode);
            output.mo69755k(serialDesc, 4, interfaceC20417bArr[4], self.sizeMode);
        }

        /* renamed from: b, reason: from getter */
        public final NumberMode getIdMode() {
            return this.idMode;
        }

        /* renamed from: c, reason: from getter */
        public final int getSize() {
            return this.size;
        }

        /* renamed from: d, reason: from getter */
        public final NumberMode getSizeMode() {
            return this.sizeMode;
        }

        /* renamed from: e, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ConstantsStoreMetaInfo)) {
                return false;
            }
            ConstantsStoreMetaInfo constantsStoreMetaInfo = (ConstantsStoreMetaInfo) other;
            return this.type == constantsStoreMetaInfo.type && this.start == constantsStoreMetaInfo.start && this.size == constantsStoreMetaInfo.size && this.idMode == constantsStoreMetaInfo.idMode && this.sizeMode == constantsStoreMetaInfo.sizeMode;
        }

        /* renamed from: f, reason: from getter */
        public final byte getType() {
            return this.type;
        }

        public int hashCode() {
            return (((((((this.type * 31) + this.start) * 31) + this.size) * 31) + this.idMode.hashCode()) * 31) + this.sizeMode.hashCode();
        }

        public String toString() {
            byte b11 = this.type;
            return "ConstantsStoreMetaInfo(type=" + ((int) b11) + ", start=" + this.start + ", size=" + this.size + ", idMode=" + this.idMode + ", sizeMode=" + this.sizeMode + ")";
        }

        public /* synthetic */ ConstantsStoreMetaInfo(int i11, byte b11, int i12, int i13, NumberMode numberMode, NumberMode numberMode2, AbstractC22159q2 abstractC22159q2) {
            if (31 != (i11 & 31)) {
                AbstractC22084b2.m70440a(i11, 31, MoleculeFileHeader$ConstantsStoreMetaInfo$$serializer.f27147a.getDescriptor());
            }
            this.type = b11;
            this.start = i12;
            this.size = i13;
            this.idMode = numberMode;
            this.sizeMode = numberMode2;
        }
    }

    public MoleculeFileHeader(String moleculeVersion, int i11, int i12, int i13, int i14, int i15, int i16, NumberMode atomChildrenCountMode, NumberMode expressionArgsCountMode, NumberMode stringIdMode, NumberMode stringSizeMode, NumberMode expressionIdMode, NumberMode functionIdMode, NumberMode atomIdMode, NumberMode attributeIdMode, String str, String str2, Map extra, List constantsStores, String moleculeName) {
        Intrinsics.checkNotNullParameter(moleculeVersion, "moleculeVersion");
        Intrinsics.checkNotNullParameter(atomChildrenCountMode, "atomChildrenCountMode");
        Intrinsics.checkNotNullParameter(expressionArgsCountMode, "expressionArgsCountMode");
        Intrinsics.checkNotNullParameter(stringIdMode, "stringIdMode");
        Intrinsics.checkNotNullParameter(stringSizeMode, "stringSizeMode");
        Intrinsics.checkNotNullParameter(expressionIdMode, "expressionIdMode");
        Intrinsics.checkNotNullParameter(functionIdMode, "functionIdMode");
        Intrinsics.checkNotNullParameter(atomIdMode, "atomIdMode");
        Intrinsics.checkNotNullParameter(attributeIdMode, "attributeIdMode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(constantsStores, "constantsStores");
        Intrinsics.checkNotNullParameter(moleculeName, "moleculeName");
        this.moleculeVersion = moleculeVersion;
        this.stringsStart = i11;
        this.stringsSize = i12;
        this.expressionsStart = i13;
        this.expressionsSize = i14;
        this.atomsStart = i15;
        this.atomsSize = i16;
        this.atomChildrenCountMode = atomChildrenCountMode;
        this.expressionArgsCountMode = expressionArgsCountMode;
        this.stringIdMode = stringIdMode;
        this.stringSizeMode = stringSizeMode;
        this.expressionIdMode = expressionIdMode;
        this.functionIdMode = functionIdMode;
        this.atomIdMode = atomIdMode;
        this.attributeIdMode = attributeIdMode;
        this.compilerVersion = str;
        this.targetFusion = str2;
        this.extra = extra;
        this.constantsStores = constantsStores;
        this.moleculeName = moleculeName;
    }

    public /* synthetic */ MoleculeFileHeader(String str, int i11, int i12, int i13, int i14, int i15, int i16, NumberMode numberMode, NumberMode numberMode2, NumberMode numberMode3, NumberMode numberMode4, NumberMode numberMode5, NumberMode numberMode6, NumberMode numberMode7, NumberMode numberMode8, String str2, String str3, Map map, List list, String str4, int i17, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i11, i12, i13, i14, i15, i16, numberMode, numberMode2, numberMode3, numberMode4, numberMode5, numberMode6, numberMode7, numberMode8, (i17 & 32768) != 0 ? null : str2, (i17 & 65536) != 0 ? null : str3, (i17 & 131072) != 0 ? MapsKt.emptyMap() : map, (i17 & 262144) != 0 ? CollectionsKt.emptyList() : list, str4);
    }
}
