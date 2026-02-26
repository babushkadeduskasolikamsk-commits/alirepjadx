package androidx.view;

import android.os.Binder;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import androidx.core.os.AbstractC1586d;
import androidx.view.C2768c;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.InterfaceC18369w0;

/* renamed from: androidx.lifecycle.j0 */
/* loaded from: classes.dex */
public final class C2155j0 {

    /* renamed from: f */
    public static final a f7827f = new a(null);

    /* renamed from: g */
    public static final Class[] f7828g = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* renamed from: a */
    public final Map f7829a;

    /* renamed from: b */
    public final Map f7830b;

    /* renamed from: c */
    public final Map f7831c;

    /* renamed from: d */
    public final Map f7832d;

    /* renamed from: e */
    public final C2768c.c f7833e;

    /* renamed from: androidx.lifecycle.j0$a */
    /* loaded from: classes3.dex */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final C2155j0 m10374a(Bundle bundle, Bundle bundle2) {
            if (bundle == null) {
                if (bundle2 == null) {
                    return new C2155j0();
                }
                HashMap map = new HashMap();
                for (String key : bundle2.keySet()) {
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map.put(key, bundle2.get(key));
                }
                return new C2155j0(map);
            }
            ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
            ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
            if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
                throw new IllegalStateException("Invalid bundle passed as restored state");
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int size = parcelableArrayList.size();
            for (int i11 = 0; i11 < size; i11++) {
                Object obj = parcelableArrayList.get(i11);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                linkedHashMap.put((String) obj, parcelableArrayList2.get(i11));
            }
            return new C2155j0(linkedHashMap);
        }

        /* renamed from: b */
        public final boolean m10375b(Object obj) {
            if (obj == null) {
                return true;
            }
            for (Class cls : C2155j0.f7828g) {
                Intrinsics.checkNotNull(cls);
                if (cls.isInstance(obj)) {
                    return true;
                }
            }
            return false;
        }

        public a() {
        }
    }

    public C2155j0(Map initialState) {
        Intrinsics.checkNotNullParameter(initialState, "initialState");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f7829a = linkedHashMap;
        this.f7830b = new LinkedHashMap();
        this.f7831c = new LinkedHashMap();
        this.f7832d = new LinkedHashMap();
        this.f7833e = new C2768c.c() { // from class: androidx.lifecycle.i0
            @Override // androidx.view.C2768c.c
            /* renamed from: a */
            public final Bundle mo1208a() {
                return C2155j0.m10368g(this.f7824a);
            }
        };
        linkedHashMap.putAll(initialState);
    }

    /* renamed from: g */
    public static final Bundle m10368g(C2155j0 this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        for (Map.Entry entry : MapsKt.toMap(this$0.f7830b).entrySet()) {
            this$0.m10373h((String) entry.getKey(), ((C2768c.c) entry.getValue()).mo1208a());
        }
        Set<String> setKeySet = this$0.f7829a.keySet();
        ArrayList arrayList = new ArrayList(setKeySet.size());
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        for (String str : setKeySet) {
            arrayList.add(str);
            arrayList2.add(this$0.f7829a.get(str));
        }
        return AbstractC1586d.m7068b(TuplesKt.m57998to("keys", arrayList), TuplesKt.m57998to("values", arrayList2));
    }

    /* renamed from: c */
    public final boolean m10369c(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.f7829a.containsKey(key);
    }

    /* renamed from: d */
    public final Object m10370d(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return this.f7829a.get(key);
        } catch (ClassCastException unused) {
            m10371e(key);
            return null;
        }
    }

    /* renamed from: e */
    public final Object m10371e(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object objRemove = this.f7829a.remove(key);
        AbstractC0272a.m854a(this.f7831c.remove(key));
        this.f7832d.remove(key);
        return objRemove;
    }

    /* renamed from: f */
    public final C2768c.c m10372f() {
        return this.f7833e;
    }

    /* renamed from: h */
    public final void m10373h(String key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!f7827f.m10375b(obj)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Can't put value with type ");
            Intrinsics.checkNotNull(obj);
            sb2.append(obj.getClass());
            sb2.append(" into saved state");
            throw new IllegalArgumentException(sb2.toString());
        }
        Object obj2 = this.f7831c.get(key);
        C2141c0 c2141c0 = obj2 instanceof C2141c0 ? (C2141c0) obj2 : null;
        if (c2141c0 != null) {
            c2141c0.mo10283o(obj);
        } else {
            this.f7829a.put(key, obj);
        }
        InterfaceC18369w0 interfaceC18369w0 = (InterfaceC18369w0) this.f7832d.get(key);
        if (interfaceC18369w0 == null) {
            return;
        }
        interfaceC18369w0.setValue(obj);
    }

    public C2155j0() {
        this.f7829a = new LinkedHashMap();
        this.f7830b = new LinkedHashMap();
        this.f7831c = new LinkedHashMap();
        this.f7832d = new LinkedHashMap();
        this.f7833e = new C2768c.c() { // from class: androidx.lifecycle.i0
            @Override // androidx.view.C2768c.c
            /* renamed from: a */
            public final Bundle mo1208a() {
                return C2155j0.m10368g(this.f7824a);
            }
        };
    }
}
