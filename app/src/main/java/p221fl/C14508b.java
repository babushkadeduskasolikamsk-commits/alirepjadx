package p221fl;

import com.aliexpress.aer.login.p077ui.tools.p079ui.createNewPassword.utils.RuleStata;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: fl.b */
/* loaded from: classes4.dex */
public final class C14508b {

    /* renamed from: a */
    public final List f42888a;

    /* renamed from: fl.b$a */
    public static final class a {

        /* renamed from: a */
        public final int f42889a;

        /* renamed from: b */
        public final Regex f42890b;

        public a(int i11, Regex regex) {
            Intrinsics.checkNotNullParameter(regex, "regex");
            this.f42889a = i11;
            this.f42890b = regex;
        }

        /* renamed from: a */
        public final int m51059a() {
            return this.f42889a;
        }

        /* renamed from: b */
        public final Regex m51060b() {
            return this.f42890b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f42889a == aVar.f42889a && Intrinsics.areEqual(this.f42890b, aVar.f42890b);
        }

        public int hashCode() {
            return (this.f42889a * 31) + this.f42890b.hashCode();
        }

        public String toString() {
            return "RuleInternal(description=" + this.f42889a + ", regex=" + this.f42890b + ")";
        }
    }

    public C14508b(List rules) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        List<C14507a> list = rules;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (C14507a c14507a : list) {
            arrayList.add(new a(c14507a.m51054a(), new Regex(c14507a.m51055b())));
        }
        this.f42888a = arrayList;
    }

    /* renamed from: a */
    public final List m51056a(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m51057b(value, RuleStata.ERROR);
    }

    /* renamed from: b */
    public final List m51057b(String str, RuleStata ruleStata) {
        List<a> list = this.f42888a;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        for (a aVar : list) {
            arrayList.add(new C14510d(aVar.m51059a(), aVar.m51060b().matches(str) ? RuleStata.VALID : ruleStata));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List m51058c(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        return m51057b(value, RuleStata.DEFAULT);
    }
}
