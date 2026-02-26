package com.fusion.nodes.standard;

import com.fusion.FusionContext;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.attribute.InterfaceC8816f;
import com.fusion.parser.atom.standard.ViewNodeFactory;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.fusion.nodes.standard.e */
/* loaded from: classes.dex */
public abstract class AbstractC8842e extends AbstractC8853p {

    /* renamed from: com.fusion.nodes.standard.e$a */
    public static final class a {

        /* renamed from: a */
        public final InterfaceC8816f f27476a;

        /* renamed from: b */
        public final InterfaceC8816f f27477b;

        /* renamed from: c */
        public final InterfaceC8816f f27478c;

        /* renamed from: d */
        public final InterfaceC8816f f27479d;

        public a(InterfaceC8816f children, InterfaceC8816f loadingItems, InterfaceC8816f isLoading, InterfaceC8816f isBlurred) {
            Intrinsics.checkNotNullParameter(children, "children");
            Intrinsics.checkNotNullParameter(loadingItems, "loadingItems");
            Intrinsics.checkNotNullParameter(isLoading, "isLoading");
            Intrinsics.checkNotNullParameter(isBlurred, "isBlurred");
            this.f27476a = children;
            this.f27477b = loadingItems;
            this.f27478c = isLoading;
            this.f27479d = isBlurred;
        }

        /* renamed from: a */
        public final InterfaceC8816f m33290a() {
            return this.f27476a;
        }

        /* renamed from: b */
        public final InterfaceC8816f m33291b() {
            return this.f27477b;
        }

        /* renamed from: c */
        public final InterfaceC8816f m33292c() {
            return this.f27479d;
        }

        /* renamed from: d */
        public final boolean m33293d() {
            if (this.f27478c.mo33159c()) {
                return true;
            }
            return Intrinsics.areEqual(this.f27478c.getValue(), Boolean.TRUE) ? this.f27477b.mo33159c() : this.f27476a.mo33159c() || this.f27479d.mo33159c();
        }

        /* renamed from: e */
        public final InterfaceC8816f m33294e() {
            return this.f27478c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f27476a, aVar.f27476a) && Intrinsics.areEqual(this.f27477b, aVar.f27477b) && Intrinsics.areEqual(this.f27478c, aVar.f27478c) && Intrinsics.areEqual(this.f27479d, aVar.f27479d);
        }

        public int hashCode() {
            return (((((this.f27476a.hashCode() * 31) + this.f27477b.hashCode()) * 31) + this.f27478c.hashCode()) * 31) + this.f27479d.hashCode();
        }

        public String toString() {
            return "ContainerAttributes(children=" + this.f27476a + ", loadingItems=" + this.f27477b + ", isLoading=" + this.f27478c + ", isBlurred=" + this.f27479d + ")";
        }
    }

    /* renamed from: com.fusion.nodes.standard.e$b */
    public static final class b {

        /* renamed from: a */
        public final ViewNodeFactory f27480a;

        /* renamed from: b */
        public final FusionContext f27481b;

        /* renamed from: c */
        public final FusionScope f27482c;

        public b(ViewNodeFactory factory, FusionContext context, FusionScope fusionScope) {
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f27480a = factory;
            this.f27481b = context;
            this.f27482c = fusionScope;
        }

        /* renamed from: a */
        public final FusionContext m33295a() {
            return this.f27481b;
        }

        /* renamed from: b */
        public final ViewNodeFactory m33296b() {
            return this.f27480a;
        }

        /* renamed from: c */
        public final FusionScope m33297c() {
            return this.f27482c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f27480a, bVar.f27480a) && Intrinsics.areEqual(this.f27481b, bVar.f27481b) && Intrinsics.areEqual(this.f27482c, bVar.f27482c);
        }

        public int hashCode() {
            int iHashCode = ((this.f27480a.hashCode() * 31) + this.f27481b.hashCode()) * 31;
            FusionScope fusionScope = this.f27482c;
            return iHashCode + (fusionScope == null ? 0 : fusionScope.hashCode());
        }

        public String toString() {
            return "Item(factory=" + this.f27480a + ", context=" + this.f27481b + ", scope=" + this.f27482c + ")";
        }
    }

    /* renamed from: B */
    public abstract a mo33277B();
}
