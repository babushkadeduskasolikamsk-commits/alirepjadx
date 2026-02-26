package com.aliexpress.module.navigation.aerConfig;

import com.aliexpress.module.navigation.aerConfig.CategoriesSplitRedirectConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000  2\u00020\u0001:\u0003!\u001c B+\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig;", "", "", "seen0", "", "Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig$CategoryIdAndRedirectUrl;", "categoriesIdAndRedirectUrls", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "Companion", "CategoryIdAndRedirectUrl", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class CategoriesSplitRedirectConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final Lazy[] f24742b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: os.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return CategoriesSplitRedirectConfig.m30171b();
        }
    })};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List categoriesIdAndRedirectUrls;

    @Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 \u001e2\u00020\u0001:\u0002\u001b\u001eB/\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig$CategoryIdAndRedirectUrl;", "", "", "seen0", "", "id", "url", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/lang/String;Ljava/lang/String;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "c", "(Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig$CategoryIdAndRedirectUrl;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Companion", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class CategoryIdAndRedirectUrl {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String url;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig$CategoryIdAndRedirectUrl$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig$CategoryIdAndRedirectUrl;", "serializer", "()Lqa0/b;", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C8021a.f24746a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: com.aliexpress.module.navigation.aerConfig.CategoriesSplitRedirectConfig$CategoryIdAndRedirectUrl$a */
        public /* synthetic */ class C8021a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C8021a f24746a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C8021a c8021a = new C8021a();
                f24746a = c8021a;
                C22109g2 c22109g2 = new C22109g2("com.aliexpress.module.navigation.aerConfig.CategoriesSplitRedirectConfig.CategoryIdAndRedirectUrl", c8021a, 2);
                c22109g2.m70506o("id", false);
                c22109g2.m70506o("url", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CategoryIdAndRedirectUrl deserialize(InterfaceC21831e decoder) {
                String strMo60357D;
                String strMo60357D2;
                int i11;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                AbstractC22159q2 abstractC22159q2 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                    strMo60357D2 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                    i11 = 3;
                } else {
                    strMo60357D = null;
                    String strMo60357D3 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            strMo60357D = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 0);
                            i12 |= 1;
                        } else {
                            if (iMo60093w != 1) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            strMo60357D3 = interfaceC21829cMo60071b.mo60357D(interfaceC21492f, 1);
                            i12 |= 2;
                        }
                    }
                    strMo60357D2 = strMo60357D3;
                    i11 = i12;
                }
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new CategoryIdAndRedirectUrl(i11, strMo60357D, strMo60357D2, abstractC22159q2);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, CategoryIdAndRedirectUrl value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                CategoryIdAndRedirectUrl.m30175c(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                C22180v2 c22180v2 = C22180v2.f65818a;
                return new InterfaceC20417b[]{c22180v2, c22180v2};
            }

            @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
            public final InterfaceC21492f getDescriptor() {
                return descriptor;
            }

            @Override // ua0.InterfaceC22137m0
            public InterfaceC20417b[] typeParametersSerializers() {
                return InterfaceC22137m0.a.m70582a(this);
            }
        }

        public /* synthetic */ CategoryIdAndRedirectUrl(int i11, String str, String str2, AbstractC22159q2 abstractC22159q2) {
            if (3 != (i11 & 3)) {
                AbstractC22084b2.m70440a(i11, 3, C8021a.f24746a.getDescriptor());
            }
            this.id = str;
            this.url = str2;
        }

        /* renamed from: c */
        public static final /* synthetic */ void m30175c(CategoryIdAndRedirectUrl self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            output.mo69759s(serialDesc, 0, self.id);
            output.mo69759s(serialDesc, 1, self.url);
        }

        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: b, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoryIdAndRedirectUrl)) {
                return false;
            }
            CategoryIdAndRedirectUrl categoryIdAndRedirectUrl = (CategoryIdAndRedirectUrl) other;
            return Intrinsics.areEqual(this.id, categoryIdAndRedirectUrl.id) && Intrinsics.areEqual(this.url, categoryIdAndRedirectUrl.url);
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.url.hashCode();
        }

        public String toString() {
            return "CategoryIdAndRedirectUrl(id=" + this.id + ", url=" + this.url + ")";
        }
    }

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/module/navigation/aerConfig/CategoriesSplitRedirectConfig;", "serializer", "()Lqa0/b;", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C8022a.f24747a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.module.navigation.aerConfig.CategoriesSplitRedirectConfig$a */
    public /* synthetic */ class C8022a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C8022a f24747a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C8022a c8022a = new C8022a();
            f24747a = c8022a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.module.navigation.aerConfig.CategoriesSplitRedirectConfig", c8022a, 1);
            c22109g2.m70506o("categoriesIdAndRedirectUrls", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CategoriesSplitRedirectConfig deserialize(InterfaceC21831e decoder) {
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = CategoriesSplitRedirectConfig.f24742b;
            int i11 = 1;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), null);
            } else {
                List list2 = null;
                boolean z11 = true;
                int i12 = 0;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else {
                        if (iMo60093w != 0) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), list2);
                        i12 = 1;
                    }
                }
                list = list2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new CategoriesSplitRedirectConfig(i11, list, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, CategoriesSplitRedirectConfig value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            CategoriesSplitRedirectConfig.m30173e(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{CategoriesSplitRedirectConfig.f24742b[0].getValue()};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ CategoriesSplitRedirectConfig(int i11, List list, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C8022a.f24747a.getDescriptor());
        }
        this.categoriesIdAndRedirectUrls = list;
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC20417b m30171b() {
        return new C22101f(CategoryIdAndRedirectUrl.C8021a.f24746a);
    }

    /* renamed from: e */
    public static final /* synthetic */ void m30173e(CategoriesSplitRedirectConfig self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, (InterfaceC20427l) f24742b[0].getValue(), self.categoriesIdAndRedirectUrls);
    }

    /* renamed from: d, reason: from getter */
    public final List getCategoriesIdAndRedirectUrls() {
        return this.categoriesIdAndRedirectUrls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CategoriesSplitRedirectConfig) && Intrinsics.areEqual(this.categoriesIdAndRedirectUrls, ((CategoriesSplitRedirectConfig) other).categoriesIdAndRedirectUrls);
    }

    public int hashCode() {
        return this.categoriesIdAndRedirectUrls.hashCode();
    }

    public String toString() {
        return "CategoriesSplitRedirectConfig(categoriesIdAndRedirectUrls=" + this.categoriesIdAndRedirectUrls + ")";
    }
}
