package com.fusion.parser.binary;

import com.fusion.C8555c;
import com.fusion.C8790l;
import com.fusion.TemplateParsingException;
import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.identifiers.MoleculeFileHeader;
import com.fusion.identifiers.atoms.AtomTypes;
import com.fusion.nodes.InterfaceC8820b;
import com.fusion.parser.atom.standard.C8863h;
import ea0.C14208h;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import p345jw.InterfaceC17555e;
import p345jw.InterfaceC17557g;
import p536qy.AbstractC20555a;
import p536qy.InterfaceC20557c;
import p592rx.C21313d;
import p592rx.C21316g;
import py.C20302a;

/* renamed from: com.fusion.parser.binary.a */
/* loaded from: classes.dex */
public final class C8864a {

    /* renamed from: c */
    public static final a f27635c = new a(null);

    /* renamed from: a */
    public final InterfaceC17557g f27636a;

    /* renamed from: b */
    public final C14208h f27637b;

    /* renamed from: com.fusion.parser.binary.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C8864a(InterfaceC17557g pluginRegistry, C14208h logger) {
        Intrinsics.checkNotNullParameter(pluginRegistry, "pluginRegistry");
        Intrinsics.checkNotNullParameter(logger, "logger");
        this.f27636a = pluginRegistry;
        this.f27637b = logger;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, rx.d] */
    /* renamed from: c */
    public static final AbstractC20555a m33501c(Ref.ObjectRef objectRef, C8868e c8868e, C8864a c8864a, Ref.IntRef intRef, AbstractC20555a abstractC20555a, InterfaceC17555e interfaceC17555e, C8867d c8867d) {
        Unit unit;
        C8864a c8864a2 = c8864a;
        Ref.IntRef intRef2 = intRef;
        ?? M33527f = c8868e.m33527f();
        Ref.ObjectRef objectRef2 = objectRef;
        objectRef2.element = M33527f;
        InterfaceC20557c interfaceC20557cMo57336c = c8864a2.f27636a.mo57336c(M33527f);
        AbstractC20555a abstractC20555aMo61809a = interfaceC20557cMo57336c != null ? interfaceC20557cMo57336c.mo61809a(intRef2.element, AbstractC8869f.m33548a()) : null;
        if (abstractC20555aMo61809a != null) {
            abstractC20555aMo61809a.m65741j(abstractC20555a);
        }
        intRef2.element++;
        byte bM33524c = c8868e.m33524c();
        int i11 = 0;
        for (int i12 = 0; i12 < bM33524c; i12++) {
            C21313d c21313dM33527f = c8868e.m33527f();
            byte bM33525d = c8868e.m33525d();
            for (int i13 = 0; i13 < bM33525d; i13++) {
                c8864a2.m33504d(c8868e, c8867d, c21313dM33527f, abstractC20555aMo61809a, interfaceC17555e);
            }
        }
        if (abstractC20555aMo61809a != null) {
            InterfaceC8556a interfaceC8556aMo57339f = c8864a2.f27636a.mo57339f();
            AbstractC20555a abstractC20555aMo32448c = interfaceC8556aMo57339f != null ? interfaceC8556aMo57339f.mo32448c(abstractC20555aMo61809a) : null;
            if (abstractC20555aMo32448c != null) {
                abstractC20555aMo61809a = abstractC20555aMo32448c;
            }
        }
        int iM33526e = c8868e.m33526e();
        while (i11 < iM33526e) {
            C8864a c8864a3 = c8864a2;
            AbstractC20555a abstractC20555aM33501c = m33501c(objectRef2, c8868e, c8864a3, intRef2, abstractC20555aMo61809a, null, c8867d);
            c8864a2 = c8864a3;
            if (abstractC20555aM33501c == null || abstractC20555aMo61809a == null) {
                unit = null;
            } else {
                abstractC20555aMo61809a.mo33420c(abstractC20555aM33501c);
                unit = Unit.INSTANCE;
            }
            if (unit == null) {
                C14208h.m50248g(c8864a2.f27637b, "Couldn't find a factory for child number: " + i11, "FusionBinaryLoader", null, null, 12, null);
            }
            i11++;
            objectRef2 = objectRef;
            intRef2 = intRef;
        }
        return abstractC20555aMo61809a;
    }

    /* renamed from: a */
    public final AbstractC20555a m33502a(String str, String str2, C21313d c21313d) {
        C14208h.m50248g(this.f27637b, "Couldn't find a factory for parsing the molecule:\n" + str + StringUtils.PROCESS_POSTFIX_DELIMITER + str2 + " id:" + c21313d, "FusionBinaryLoader", null, null, 12, null);
        return new C8863h(0, AbstractC8869f.m33548a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, rx.d] */
    /* renamed from: b */
    public final C20302a m33503b(byte[] bytes, String str) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        C8868e c8868e = new C8868e(bytes, this.f27636a.mo57339f());
        Ref.IntRef intRef = new Ref.IntRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = AtomTypes.f27163d.m32989u().mo493g();
        try {
            MoleculeFileHeader moleculeFileHeaderM33542u = c8868e.m33542u();
            List listM32939b = moleculeFileHeaderM33542u.m32939b();
            ArrayList<ConstantsLoader> arrayList = new ArrayList();
            Iterator it = listM32939b.iterator();
            while (it.hasNext()) {
                ConstantsLoader constantsLoaderM33506a = C8866c.f27638a.m33506a((MoleculeFileHeader.ConstantsStoreMetaInfo) it.next());
                if (constantsLoaderM33506a != null) {
                    arrayList.add(constantsLoaderM33506a);
                }
            }
            InterfaceC17557g interfaceC17557g = this.f27636a;
            C8867d c8867d = new C8867d(interfaceC17557g, arrayList, interfaceC17557g.mo57339f());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((ConstantsLoader) it2.next()).m33498e(c8868e);
            }
            c8867d.m33508b(c8868e);
            InterfaceC17555e interfaceC17555eMo57334a = this.f27636a.mo57334a();
            c8868e.m33547z();
            AbstractC20555a abstractC20555aM33501c = m33501c(objectRef, c8868e, this, intRef, null, interfaceC17555eMo57334a, c8867d);
            if (abstractC20555aM33501c == null) {
                abstractC20555aM33501c = m33502a(moleculeFileHeaderM33542u.getMoleculeName(), moleculeFileHeaderM33542u.getMoleculeVersion(), (C21313d) objectRef.element);
            }
            C8555c c8555c = new C8555c(null, 1, null);
            interfaceC17555eMo57334a.mo57340a(c8555c);
            String moleculeName = moleculeFileHeaderM33542u.getMoleculeName();
            String moleculeVersion = moleculeFileHeaderM33542u.getMoleculeVersion();
            int length = bytes.length;
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(arrayList, 10)), 16));
            for (ConstantsLoader constantsLoader : arrayList) {
                Pair pairM57998to = TuplesKt.m57998to(Byte.valueOf(constantsLoader.m33497d()), Integer.valueOf(constantsLoader.m33496c()));
                linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
            }
            String targetFusion = moleculeFileHeaderM33542u.getTargetFusion();
            C20302a c20302a = new C20302a(abstractC20555aM33501c, moleculeName, moleculeVersion, length, linkedHashMap, targetFusion != null ? new C8790l(targetFusion) : null, moleculeFileHeaderM33542u.getExtra(), c8555c.m32445j(), str);
            C14208h.m50247e(this.f27637b, "Molecule " + c20302a.m64988d() + StringUtils.PROCESS_POSTFIX_DELIMITER + c20302a.m64989e() + " binarySize = " + c20302a.m64985a(), "FusionBinaryLoader", null, 4, null);
            return c20302a;
        } catch (Exception e11) {
            TemplateParsingException templateParsingException = e11 instanceof TemplateParsingException ? (TemplateParsingException) e11 : null;
            if (templateParsingException == null) {
                templateParsingException = new TemplateParsingException(null, e11, 1, null);
            }
            TemplateParsingException templateParsingException2 = templateParsingException;
            templateParsingException2.extendValues(MapsKt.plus(c8868e.m33522a(), MapsKt.mapOf(TuplesKt.m57998to("atomTypeId", Integer.valueOf(((C21313d) objectRef.element).m68536a())))));
            C14208h.m50248g(this.f27637b, null, "FusionBinaryLoader", templateParsingException2, null, 9, null);
            throw templateParsingException2;
        }
    }

    /* renamed from: d */
    public final void m33504d(C8868e c8868e, C8867d c8867d, C21313d c21313d, AbstractC20555a abstractC20555a, InterfaceC17555e interfaceC17555e) {
        AbstractC20555a abstractC20555aM65740g;
        C21316g c21316gM33528g = c8868e.m33528g(c21313d);
        InterfaceC8820b interfaceC8820bM33513g = c8867d.m33513g(c8868e.m33537p(), c8868e);
        if (abstractC20555a != null) {
            abstractC20555a.mo33020h(c21316gM33528g, interfaceC8820bM33513g);
        }
        if (abstractC20555a != null && (abstractC20555aM65740g = abstractC20555a.m65740g()) != null) {
            abstractC20555aM65740g.mo33421i(c21316gM33528g, interfaceC8820bM33513g);
        }
        if (interfaceC17555e != null) {
            interfaceC17555e.mo57341b(c21316gM33528g, interfaceC8820bM33513g);
        }
    }
}
