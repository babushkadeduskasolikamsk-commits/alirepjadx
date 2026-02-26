package com.p130vk.dto.common.p132id;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.AbstractC12373i;
import com.google.gson.C12446l;
import com.google.gson.InterfaceC12367g;
import com.google.gson.InterfaceC12372h;
import com.google.gson.InterfaceC12447m;
import com.google.gson.InterfaceC12448n;
import com.taobao.accs.common.Constants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0002\u0019\u001aB\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\r\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\n\u001a\u00020\u0006HÆ\u0003J\u0013\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\b\u0010\f\u001a\u00020\rH\u0016J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\rHÖ\u0001J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\rH\u0016R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u001b"}, m57991d2 = {"Lcom/vk/dto/common/id/UserId;", "Landroid/os/Parcelable;", "parcel", "Landroid/os/Parcel;", "(Landroid/os/Parcel;)V", "value", "", "(J)V", "getValue", "()J", "component1", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", Constants.KEY_FLAGS, "Companion", "GsonSerializer", "id_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class UserId implements Parcelable {
    private final long value;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    public static final UserId DEFAULT = new UserId(0);

    @JvmField
    @NotNull
    public static final Parcelable.Creator<UserId> CREATOR = new Parcelable.Creator<UserId>() { // from class: com.vk.dto.common.id.UserId$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public UserId createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new UserId(source);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        @NotNull
        public UserId[] newArray(int size) {
            return new UserId[size];
        }
    };

    @Metadata(m57990d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\tH\u0007J\u001c\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u000b2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\fH\u0007J\b\u0010\r\u001a\u00020\u000eH\u0007J\u0016\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0011H\u0007R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m57991d2 = {"Lcom/vk/dto/common/id/UserId$Companion;", "", "()V", "CREATOR", "Landroid/os/Parcelable$Creator;", "Lcom/vk/dto/common/id/UserId;", "DEFAULT", "fromLegacyValue", "value", "", "fromLegacyValues", "", "", "removeLegacyGlobalObserver", "", "setLegacyGlobalObserver", "observer", "Lkotlin/Function0;", "id_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Deprecated(message = "don't use it in new code", replaceWith = @ReplaceWith(expression = "UserId()", imports = {"com.vk.dto.common.id.UserId"}))
        @JvmStatic
        @NotNull
        public final UserId fromLegacyValue(int value) {
            UserIdKt.legacyObserver.invoke();
            return new UserId(value);
        }

        @Deprecated(message = "don't use it in new code", replaceWith = @ReplaceWith(expression = "UserId()", imports = {"com.vk.dto.common.id.UserId"}))
        @JvmStatic
        @NotNull
        public final List<UserId> fromLegacyValues(@NotNull Collection<Integer> value) {
            Intrinsics.checkNotNullParameter(value, "value");
            UserIdKt.legacyObserver.invoke();
            Collection<Integer> collection = value;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(collection, 10));
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                arrayList.add(UserId.INSTANCE.fromLegacyValue(((Number) it.next()).intValue()));
            }
            return arrayList;
        }

        @Deprecated(message = "Only for debug usage")
        public final synchronized void removeLegacyGlobalObserver() {
            UserIdKt.legacyObserver = new Function0<Unit>() { // from class: com.vk.dto.common.id.UserId$Companion$removeLegacyGlobalObserver$1
                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.INSTANCE;
                }
            };
        }

        @Deprecated(message = "Only for debug usage")
        public final synchronized void setLegacyGlobalObserver(@NotNull Function0<Unit> observer) {
            Intrinsics.checkNotNullParameter(observer, "observer");
            UserIdKt.legacyObserver = observer;
        }

        private Companion() {
        }
    }

    @Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0003B\u0011\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J-\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ/\u0010\u0013\u001a\u0004\u0018\u00010\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015¨\u0006\u0016"}, m57991d2 = {"Lcom/vk/dto/common/id/UserId$GsonSerializer;", "Lcom/google/gson/n;", "Lcom/vk/dto/common/id/UserId;", "Lcom/google/gson/h;", "", "shiftByMaxInt", "<init>", "(Z)V", "src", "Ljava/lang/reflect/Type;", "typeOfSrc", "Lcom/google/gson/m;", "context", "Lcom/google/gson/i;", "serialize", "(Lcom/vk/dto/common/id/UserId;Ljava/lang/reflect/Type;Lcom/google/gson/m;)Lcom/google/gson/i;", "json", "typeOfT", "Lcom/google/gson/g;", "deserialize", "(Lcom/google/gson/i;Ljava/lang/reflect/Type;Lcom/google/gson/g;)Lcom/vk/dto/common/id/UserId;", "Z", "id_release"}, m57992k = 1, m57993mv = {1, 6, 0}, m57995xi = 48)
    public static final class GsonSerializer implements InterfaceC12448n, InterfaceC12372h {
        private final boolean shiftByMaxInt;

        public GsonSerializer() {
            this(false, 1, null);
        }

        public GsonSerializer(boolean z11) {
            this.shiftByMaxInt = z11;
        }

        @Override // com.google.gson.InterfaceC12372h
        @Nullable
        public UserId deserialize(@Nullable AbstractC12373i json, @Nullable Type typeOfT, @Nullable InterfaceC12367g context) {
            if (json == null || json.m44646o()) {
                return null;
            }
            long jMo44625i = json.mo44625i();
            if (!this.shiftByMaxInt) {
                return new UserId(jMo44625i);
            }
            boolean z11 = jMo44625i < 0;
            long jAbs = Math.abs(jMo44625i);
            if (jAbs < 2147483647L) {
                throw new IllegalStateException("abs of owner id should be >= MAX_INT");
            }
            long j11 = jAbs - Integer.MAX_VALUE;
            if (z11) {
                j11 = -j11;
            }
            return new UserId(j11);
        }

        @Override // com.google.gson.InterfaceC12448n
        @NotNull
        public AbstractC12373i serialize(@Nullable UserId src, @Nullable Type typeOfSrc, @Nullable InterfaceC12447m context) {
            return new C12446l(Long.valueOf(src == null ? -1L : !this.shiftByMaxInt ? src.getValue() : src.getValue() < 0 ? src.getValue() - Integer.MAX_VALUE : src.getValue() + Integer.MAX_VALUE));
        }

        public /* synthetic */ GsonSerializer(boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this((i11 & 1) != 0 ? false : z11);
        }
    }

    public UserId(long j11) {
        this.value = j11;
    }

    public static /* synthetic */ UserId copy$default(UserId userId, long j11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            j11 = userId.value;
        }
        return userId.copy(j11);
    }

    @Deprecated(message = "don't use it in new code", replaceWith = @ReplaceWith(expression = "UserId()", imports = {"com.vk.dto.common.id.UserId"}))
    @JvmStatic
    @NotNull
    public static final UserId fromLegacyValue(int i11) {
        return INSTANCE.fromLegacyValue(i11);
    }

    @Deprecated(message = "don't use it in new code", replaceWith = @ReplaceWith(expression = "UserId()", imports = {"com.vk.dto.common.id.UserId"}))
    @JvmStatic
    @NotNull
    public static final List<UserId> fromLegacyValues(@NotNull Collection<Integer> collection) {
        return INSTANCE.fromLegacyValues(collection);
    }

    /* renamed from: component1, reason: from getter */
    public final long getValue() {
        return this.value;
    }

    @NotNull
    public final UserId copy(long value) {
        return new UserId(value);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UserId) && this.value == ((UserId) other).value;
    }

    public final long getValue() {
        return this.value;
    }

    public int hashCode() {
        return AbstractC0051k.m126a(this.value);
    }

    @NotNull
    public String toString() {
        return String.valueOf(this.value);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UserId(@NotNull Parcel parcel) {
        this(parcel.readLong());
        Intrinsics.checkNotNullParameter(parcel, "parcel");
    }
}
