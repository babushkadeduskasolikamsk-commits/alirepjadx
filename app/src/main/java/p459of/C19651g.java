package p459of;

import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import p415mf.AbstractC19123a;
import p415mf.InterfaceC19124b;

/* renamed from: of.g */
/* loaded from: classes.dex */
public final class C19651g extends AbstractC19650f {

    /* renamed from: c */
    public final String f57614c;

    /* renamed from: d */
    public final String f57615d;

    /* renamed from: e */
    public final List f57616e;

    /* renamed from: f */
    public final boolean f57617f;

    /* renamed from: g */
    public final boolean f57618g;

    /* renamed from: h */
    public final boolean f57619h;

    /* renamed from: i */
    public final InterfaceC19124b f57620i;

    public /* synthetic */ C19651g(String str, String str2, List list, boolean z11, boolean z12, boolean z13, InterfaceC19124b interfaceC19124b, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, z11, z12, z13, (i11 & 64) != 0 ? AbstractC19123a.m61448a() : interfaceC19124b);
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: A, reason: merged with bridge method [inline-methods] */
    public Boolean mo62758t() {
        return Boolean.valueOf(this.f57617f);
    }

    @Override // p459of.InterfaceC19652h
    public String getKey() {
        return this.f57614c;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: r */
    public boolean mo62756r() {
        return this.f57619h;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: u */
    public InterfaceC19124b mo62759u() {
        return this.f57620i;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: w */
    public List mo62761w() {
        return this.f57616e;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: y */
    public boolean mo62763y() {
        return this.f57618g;
    }

    @Override // p459of.AbstractC19650f
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public Boolean mo62755q(Sequence sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator it = sequence.iterator();
        Boolean bool = null;
        while (it.hasNext()) {
            Boolean bool2 = (Boolean) it.next();
            Boolean bool3 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool2, bool3)) {
                bool = bool3;
            } else {
                Boolean bool4 = Boolean.FALSE;
                if (Intrinsics.areEqual(bool2, bool4)) {
                    return bool4;
                }
                if (bool2 != null) {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        return bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19651g(String key, String name, List sourceExtractors, boolean z11, boolean z12, boolean z13, InterfaceC19124b forceController) {
        super(null);
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sourceExtractors, "sourceExtractors");
        Intrinsics.checkNotNullParameter(forceController, "forceController");
        this.f57614c = key;
        this.f57615d = name;
        this.f57616e = sourceExtractors;
        this.f57617f = z11;
        this.f57618g = z12;
        this.f57619h = z13;
        this.f57620i = forceController;
    }
}
