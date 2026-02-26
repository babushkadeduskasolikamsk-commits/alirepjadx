package androidx.datastore.preferences.core;

import androidx.datastore.preferences.core.AbstractC1794c;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class MutablePreferences extends AbstractC1794c {

    /* renamed from: a */
    public final Map f6621a;

    /* renamed from: b */
    public final C1793b f6622b;

    public /* synthetic */ MutablePreferences(Map map, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? new LinkedHashMap() : map, (i11 & 2) != 0 ? true : z11);
    }

    @Override // androidx.datastore.preferences.core.AbstractC1794c
    /* renamed from: a */
    public Map mo8090a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.f6621a.entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(setEntrySet, 10)), 16));
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                Object key = entry.getKey();
                byte[] bArr = (byte[]) value;
                byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
                pair = new Pair(key, bArrCopyOf);
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return AbstractC1792a.m8104b(linkedHashMap);
    }

    @Override // androidx.datastore.preferences.core.AbstractC1794c
    /* renamed from: b */
    public Object mo8091b(AbstractC1794c.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = this.f6621a.get(key);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        return bArrCopyOf;
    }

    /* renamed from: e */
    public final void m8092e() {
        if (this.f6622b.m8105a()) {
            throw new IllegalStateException("Do mutate preferences once returned to DataStore.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.datastore.preferences.core.MutablePreferences
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.datastore.preferences.core.MutablePreferences r6 = (androidx.datastore.preferences.core.MutablePreferences) r6
            java.util.Map r0 = r6.f6621a
            java.util.Map r2 = r5.f6621a
            r3 = 1
            if (r0 != r2) goto L10
            return r3
        L10:
            int r0 = r0.size()
            java.util.Map r2 = r5.f6621a
            int r2 = r2.size()
            if (r0 == r2) goto L1d
            return r1
        L1d:
            java.util.Map r6 = r6.f6621a
            boolean r0 = r6.isEmpty()
            if (r0 == 0) goto L26
            return r3
        L26:
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L2e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.util.Map r2 = r5.f6621a
            java.lang.Object r4 = r0.getKey()
            java.lang.Object r2 = r2.get(r4)
            if (r2 == 0) goto L63
            java.lang.Object r0 = r0.getValue()
            boolean r4 = r0 instanceof byte[]
            if (r4 == 0) goto L5e
            boolean r4 = r2 instanceof byte[]
            if (r4 == 0) goto L63
            byte[] r0 = (byte[]) r0
            byte[] r2 = (byte[]) r2
            boolean r0 = java.util.Arrays.equals(r0, r2)
            if (r0 == 0) goto L63
            r0 = 1
            goto L64
        L5e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            goto L64
        L63:
            r0 = 0
        L64:
            if (r0 != 0) goto L2e
            return r1
        L67:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.core.MutablePreferences.equals(java.lang.Object):boolean");
    }

    /* renamed from: f */
    public final void m8093f() {
        m8092e();
        this.f6621a.clear();
    }

    /* renamed from: g */
    public final void m8094g() {
        this.f6622b.m8106b(true);
    }

    /* renamed from: h */
    public final void m8095h(AbstractC1794c.b... pairs) {
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        m8092e();
        if (pairs.length <= 0) {
            return;
        }
        AbstractC1794c.b bVar = pairs[0];
        throw null;
    }

    public int hashCode() {
        Iterator it = this.f6621a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    /* renamed from: i */
    public final Object m8096i(AbstractC1794c.a key) {
        Intrinsics.checkNotNullParameter(key, "key");
        m8092e();
        return this.f6621a.remove(key);
    }

    /* renamed from: j */
    public final void m8097j(AbstractC1794c.a key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        m8098k(key, obj);
    }

    /* renamed from: k */
    public final void m8098k(AbstractC1794c.a key, Object obj) {
        Intrinsics.checkNotNullParameter(key, "key");
        m8092e();
        if (obj == null) {
            m8096i(key);
            return;
        }
        if (obj instanceof Set) {
            this.f6621a.put(key, AbstractC1792a.m8103a((Set) obj));
            return;
        }
        if (!(obj instanceof byte[])) {
            this.f6621a.put(key, obj);
            return;
        }
        Map map = this.f6621a;
        byte[] bArr = (byte[]) obj;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.checkNotNullExpressionValue(bArrCopyOf, "copyOf(this, size)");
        map.put(key, bArrCopyOf);
    }

    public String toString() {
        return CollectionsKt.joinToString$default(this.f6621a.entrySet(), ",\n", "{\n", "\n}", 0, null, new Function1<Map.Entry<AbstractC1794c.a, Object>, CharSequence>() { // from class: androidx.datastore.preferences.core.MutablePreferences.toString.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull Map.Entry<AbstractC1794c.a, Object> entry) {
                Intrinsics.checkNotNullParameter(entry, "entry");
                Object value = entry.getValue();
                return "  " + entry.getKey().m8109a() + " = " + (value instanceof byte[] ? ArraysKt.joinToString$default((byte[]) value, (CharSequence) AVFSCacheConstants.COMMA_SEP, (CharSequence) "[", (CharSequence) "]", 0, (CharSequence) null, (Function1) null, 56, (Object) null) : String.valueOf(entry.getValue()));
            }
        }, 24, null);
    }

    public MutablePreferences(Map preferencesMap, boolean z11) {
        Intrinsics.checkNotNullParameter(preferencesMap, "preferencesMap");
        this.f6621a = preferencesMap;
        this.f6622b = new C1793b(z11);
    }
}
