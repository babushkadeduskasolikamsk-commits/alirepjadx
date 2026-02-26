package coil.memory;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Parcel;
import android.os.Parcelable;
import coil.util.AbstractC3826j;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import com.taobao.accs.common.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p384l6.C18873a;
import p384l6.C18874b;
import p384l6.C18876d;
import p384l6.C18877e;
import p384l6.C18878f;
import p384l6.InterfaceC18879g;
import p384l6.InterfaceC18880h;

/* loaded from: classes3.dex */
public interface MemoryCache {

    /* renamed from: coil.memory.MemoryCache$a */
    public static final class C3782a {

        /* renamed from: a */
        public final Context f12893a;

        /* renamed from: b */
        public double f12894b;

        /* renamed from: c */
        public int f12895c;

        /* renamed from: d */
        public boolean f12896d = true;

        /* renamed from: e */
        public boolean f12897e = true;

        public C3782a(Context context) {
            this.f12893a = context;
            this.f12894b = AbstractC3826j.m16533d(context);
        }

        /* renamed from: a */
        public final MemoryCache m16317a() {
            InterfaceC18879g c18873a;
            InterfaceC18880h c18878f = this.f12897e ? new C18878f() : new C18874b();
            if (this.f12896d) {
                double d11 = this.f12894b;
                int iM16531b = d11 > 0.0d ? AbstractC3826j.m16531b(this.f12893a, d11) : this.f12895c;
                c18873a = iM16531b > 0 ? new C18877e(iM16531b, c18878f) : new C18873a(c18878f);
            } else {
                c18873a = new C18873a(c18878f);
            }
            return new C18876d(c18873a, c18878f);
        }
    }

    /* renamed from: coil.memory.MemoryCache$b */
    public static final class C3783b {

        /* renamed from: a */
        public final Bitmap f12898a;

        /* renamed from: b */
        public final Map f12899b;

        public C3783b(Bitmap bitmap, Map map) {
            this.f12898a = bitmap;
            this.f12899b = map;
        }

        /* renamed from: a */
        public final Bitmap m16318a() {
            return this.f12898a;
        }

        /* renamed from: b */
        public final Map m16319b() {
            return this.f12899b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C3783b)) {
                return false;
            }
            C3783b c3783b = (C3783b) obj;
            return Intrinsics.areEqual(this.f12898a, c3783b.f12898a) && Intrinsics.areEqual(this.f12899b, c3783b.f12899b);
        }

        public int hashCode() {
            return (this.f12898a.hashCode() * 31) + this.f12899b.hashCode();
        }

        public String toString() {
            return "Value(bitmap=" + this.f12898a + ", extras=" + this.f12899b + ')';
        }
    }

    /* renamed from: a */
    void mo16309a(int i11);

    /* renamed from: b */
    C3783b mo16310b(Key key);

    /* renamed from: c */
    void mo16311c(Key key, C3783b c3783b);

    @Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001dB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u0013R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m57991d2 = {"Lcoil/memory/MemoryCache$Key;", "Landroid/os/Parcelable;", "", ExperimentGroupDO.COLUMN_KEY, "", "extras", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "a", "(Ljava/lang/String;Ljava/util/Map;)Lcoil/memory/MemoryCache$Key;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "()Ljava/lang/String;", "describeContents", "Landroid/os/Parcel;", "parcel", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "Ljava/lang/String;", "getKey", "b", "Ljava/util/Map;", "c", "()Ljava/util/Map;", "coil-base_release"}, m57992k = 1, m57993mv = {1, 7, 1}, m57995xi = 48)
    public static final class Key implements Parcelable {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Map extras;

        @JvmField
        @Deprecated
        @NotNull
        public static final Parcelable.Creator<Key> CREATOR = new C3780a();

        /* renamed from: coil.memory.MemoryCache$Key$a */
        public static final class C3780a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Key createFromParcel(Parcel parcel) {
                String string = parcel.readString();
                Intrinsics.checkNotNull(string);
                int i11 = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(i11);
                for (int i12 = 0; i12 < i11; i12++) {
                    String string2 = parcel.readString();
                    Intrinsics.checkNotNull(string2);
                    String string3 = parcel.readString();
                    Intrinsics.checkNotNull(string3);
                    linkedHashMap.put(string2, string3);
                }
                return new Key(string, linkedHashMap);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Key[] newArray(int i11) {
                return new Key[i11];
            }
        }

        public Key(String str, Map map) {
            this.key = str;
            this.extras = map;
        }

        /* renamed from: b */
        public static /* synthetic */ Key m16312b(Key key, String str, Map map, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                str = key.key;
            }
            if ((i11 & 2) != 0) {
                map = key.extras;
            }
            return key.m16313a(str, map);
        }

        /* renamed from: a */
        public final Key m16313a(String key, Map extras) {
            return new Key(key, extras);
        }

        /* renamed from: c, reason: from getter */
        public final Map getExtras() {
            return this.extras;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Key)) {
                return false;
            }
            Key key = (Key) other;
            return Intrinsics.areEqual(this.key, key.key) && Intrinsics.areEqual(this.extras, key.extras);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.extras.hashCode();
        }

        public String toString() {
            return "Key(key=" + this.key + ", extras=" + this.extras + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int flags) {
            parcel.writeString(this.key);
            parcel.writeInt(this.extras.size());
            for (Map.Entry entry : this.extras.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                parcel.writeString(str);
                parcel.writeString(str2);
            }
        }

        public /* synthetic */ Key(String str, Map map, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i11 & 2) != 0 ? MapsKt.emptyMap() : map);
        }
    }
}
