package p459of;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import p415mf.AbstractC19123a;
import p415mf.InterfaceC19124b;

/* renamed from: of.j */
/* loaded from: classes.dex */
public final class C19654j extends AbstractC19650f {

    /* renamed from: c */
    public final String f57621c;

    /* renamed from: d */
    public final String f57622d;

    /* renamed from: e */
    public final List f57623e;

    /* renamed from: f */
    public final String f57624f;

    /* renamed from: g */
    public final boolean f57625g;

    /* renamed from: h */
    public final boolean f57626h;

    /* renamed from: i */
    public final InterfaceC19124b f57627i;

    /* renamed from: j */
    public final List f57628j;

    public /* synthetic */ C19654j(String str, String str2, List list, String str3, boolean z11, boolean z12, List list2, InterfaceC19124b interfaceC19124b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, str3, z11, z12, list2, (i11 & 128) != 0 ? AbstractC19123a.m61449b() : interfaceC19124b);
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public String mo62758t() {
        return this.f57624f;
    }

    @Override // p459of.InterfaceC19652h
    public String getKey() {
        return this.f57621c;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: r */
    public boolean mo62756r() {
        return this.f57626h;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: u */
    public InterfaceC19124b mo62759u() {
        return this.f57627i;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: w */
    public List mo62761w() {
        return this.f57623e;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: y */
    public boolean mo62763y() {
        return this.f57625g;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public String mo62755q(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null) {
                return str;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19654j(String key, String name, List sourceExtractors, String str, boolean z11, boolean z12, List forceVariants, InterfaceC19124b forceController) {
        super(null);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceExtractors, "sourceExtractors");
        Intrinsics.checkNotNullParameter(forceVariants, "forceVariants");
        Intrinsics.checkNotNullParameter(forceController, "forceController");
        this.f57621c = key;
        this.f57622d = name;
        this.f57623e = sourceExtractors;
        this.f57624f = str;
        this.f57625g = z11;
        this.f57626h = z12;
        this.f57627i = forceController;
        List list = forceVariants;
        boolean zContains = CollectionsKt.contains(list, mo62758t());
        if (!zContains) {
            if (zContains) {
                throw new NoWhenBranchMatchedException();
            }
            forceVariants = CollectionsKt.plus((Collection) CollectionsKt.listOf(mo62758t()), (Iterable) list);
        }
        this.f57628j = forceVariants;
    }
}
