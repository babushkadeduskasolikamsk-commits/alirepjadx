package androidx.room.util;

import androidx.room.driver.C2667a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p032b4.InterfaceC3283b;
import p050c4.InterfaceC3594d;

/* loaded from: classes3.dex */
public final class TableInfo {

    /* renamed from: e */
    public static final C2740b f9891e = new C2740b(null);

    /* renamed from: a */
    public final String f9892a;

    /* renamed from: b */
    public final Map f9893b;

    /* renamed from: c */
    public final Set f9894c;

    /* renamed from: d */
    public final Set f9895d;

    @Metadata(m57990d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\b\u0081\u0002\u0018\u00002\u00020\u0001B\u0000¨\u0006\u0002"}, m57991d2 = {"Landroidx/room/util/TableInfo$CreatedFrom;", "", "room-runtime_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    @Retention(RetentionPolicy.SOURCE)
    @kotlin.annotation.Retention(AnnotationRetention.SOURCE)
    public @interface CreatedFrom {
    }

    /* renamed from: androidx.room.util.TableInfo$a */
    public static final class C2739a {

        /* renamed from: h */
        public static final a f9896h = new a(null);

        /* renamed from: a */
        public final String f9897a;

        /* renamed from: b */
        public final String f9898b;

        /* renamed from: c */
        public final boolean f9899c;

        /* renamed from: d */
        public final int f9900d;

        /* renamed from: e */
        public final String f9901e;

        /* renamed from: f */
        public final int f9902f;

        /* renamed from: g */
        public final int f9903g;

        /* renamed from: androidx.room.util.TableInfo$a$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public C2739a(String name, String type, boolean z11, int i11, String str, int i12) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(type, "type");
            this.f9897a = name;
            this.f9898b = type;
            this.f9899c = z11;
            this.f9900d = i11;
            this.f9901e = str;
            this.f9902f = i12;
            this.f9903g = AbstractC2754l.m13045a(type);
        }

        /* renamed from: a */
        public final boolean m13010a() {
            return this.f9900d > 0;
        }

        public boolean equals(Object obj) {
            return AbstractC2756n.m13055c(this, obj);
        }

        public int hashCode() {
            return AbstractC2756n.m13060h(this);
        }

        public String toString() {
            return AbstractC2756n.m13066n(this);
        }
    }

    /* renamed from: androidx.room.util.TableInfo$b */
    public static final class C2740b {
        public /* synthetic */ C2740b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final TableInfo m13011a(InterfaceC3283b connection, String tableName) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            return AbstractC2754l.m13051g(connection, tableName);
        }

        /* renamed from: b */
        public final TableInfo m13012b(InterfaceC3594d database, String tableName) {
            Intrinsics.checkNotNullParameter(database, "database");
            Intrinsics.checkNotNullParameter(tableName, "tableName");
            return m13011a(new C2667a(database), tableName);
        }

        public C2740b() {
        }
    }

    /* renamed from: androidx.room.util.TableInfo$c */
    public static final class C2741c {

        /* renamed from: a */
        public final String f9904a;

        /* renamed from: b */
        public final String f9905b;

        /* renamed from: c */
        public final String f9906c;

        /* renamed from: d */
        public final List f9907d;

        /* renamed from: e */
        public final List f9908e;

        public C2741c(String referenceTable, String onDelete, String onUpdate, List columnNames, List referenceColumnNames) {
            Intrinsics.checkNotNullParameter(referenceTable, "referenceTable");
            Intrinsics.checkNotNullParameter(onDelete, "onDelete");
            Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
            Intrinsics.checkNotNullParameter(columnNames, "columnNames");
            Intrinsics.checkNotNullParameter(referenceColumnNames, "referenceColumnNames");
            this.f9904a = referenceTable;
            this.f9905b = onDelete;
            this.f9906c = onUpdate;
            this.f9907d = columnNames;
            this.f9908e = referenceColumnNames;
        }

        public boolean equals(Object obj) {
            return AbstractC2756n.m13056d(this, obj);
        }

        public int hashCode() {
            return AbstractC2756n.m13061i(this);
        }

        public String toString() {
            return AbstractC2756n.m13067o(this);
        }
    }

    /* renamed from: androidx.room.util.TableInfo$d */
    public static final class C2742d {

        /* renamed from: e */
        public static final a f9909e = new a(null);

        /* renamed from: a */
        public final String f9910a;

        /* renamed from: b */
        public final boolean f9911b;

        /* renamed from: c */
        public final List f9912c;

        /* renamed from: d */
        public List f9913d;

        /* renamed from: androidx.room.util.TableInfo$d$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
        /* JADX WARN: Type inference failed for: r5v2 */
        /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
        public C2742d(String name, boolean z11, List columns, List orders) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(columns, "columns");
            Intrinsics.checkNotNullParameter(orders, "orders");
            this.f9910a = name;
            this.f9911b = z11;
            this.f9912c = columns;
            this.f9913d = orders;
            List arrayList = orders;
            if (arrayList.isEmpty()) {
                int size = columns.size();
                arrayList = new ArrayList(size);
                for (int i11 = 0; i11 < size; i11++) {
                    arrayList.add("ASC");
                }
            }
            this.f9913d = (List) arrayList;
        }

        public boolean equals(Object obj) {
            return AbstractC2756n.m13057e(this, obj);
        }

        public int hashCode() {
            return AbstractC2756n.m13062j(this);
        }

        public String toString() {
            return AbstractC2756n.m13068p(this);
        }
    }

    public TableInfo(String name, Map columns, Set foreignKeys, Set set) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(columns, "columns");
        Intrinsics.checkNotNullParameter(foreignKeys, "foreignKeys");
        this.f9892a = name;
        this.f9893b = columns;
        this.f9894c = foreignKeys;
        this.f9895d = set;
    }

    /* renamed from: a */
    public static final TableInfo m13009a(InterfaceC3594d interfaceC3594d, String str) {
        return f9891e.m13012b(interfaceC3594d, str);
    }

    public boolean equals(Object obj) {
        return AbstractC2756n.m13058f(this, obj);
    }

    public int hashCode() {
        return AbstractC2756n.m13063k(this);
    }

    public String toString() {
        return AbstractC2756n.m13069q(this);
    }
}
