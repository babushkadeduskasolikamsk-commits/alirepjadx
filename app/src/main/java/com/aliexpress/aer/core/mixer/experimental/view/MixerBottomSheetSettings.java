package com.aliexpress.aer.core.mixer.experimental.view;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.paging.AbstractC2394o;
import com.aliexpress.module.share.service.ShareConstants;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import org.jetbrains.annotations.NotNull;

@Parcelize
@Metadata(m57990d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u0000 \"2\u00020\u0001:\u0001\u001aB'\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0018\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006#"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/MixerBottomSheetSettings;", "Landroid/os/Parcelable;", "", "heightRatio", "", ShareConstants.SHARE_TITLE, "", "hasToolbar", "<init>", "(Ljava/lang/Double;Ljava/lang/String;Z)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Double;", "b", "()Ljava/lang/Double;", "Ljava/lang/String;", "c", "Z", "()Z", "d", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final /* data */ class MixerBottomSheetSettings implements Parcelable {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final Double heightRatio;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean hasToolbar;

    /* renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public static final Parcelable.Creator<MixerBottomSheetSettings> CREATOR = new C4993b();

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0045  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0067  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings m20749a(java.util.Map r5) {
            /*
                r4 = this;
                java.lang.String r0 = "paramMap"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
                java.lang.String r0 = "bottom-sheet-height"
                java.lang.Object r0 = r5.get(r0)
                r1 = 0
                if (r0 == 0) goto L27
                boolean r2 = r0 instanceof java.lang.String
                if (r2 == 0) goto L15
                java.lang.String r0 = (java.lang.String) r0
                goto L16
            L15:
                r0 = r1
            L16:
                if (r0 == 0) goto L27
                boolean r2 = kotlin.text.StringsKt.isBlank(r0)
                if (r2 != 0) goto L1f
                goto L20
            L1f:
                r0 = r1
            L20:
                if (r0 == 0) goto L27
                java.lang.Double r0 = kotlin.text.StringsKt.toDoubleOrNull(r0)
                goto L28
            L27:
                r0 = r1
            L28:
                java.lang.String r2 = "title"
                java.lang.Object r2 = r5.get(r2)
                if (r2 == 0) goto L45
                boolean r3 = r2 instanceof java.lang.String
                if (r3 == 0) goto L37
                java.lang.String r2 = (java.lang.String) r2
                goto L38
            L37:
                r2 = r1
            L38:
                if (r2 == 0) goto L45
                boolean r3 = kotlin.text.StringsKt.isBlank(r2)
                if (r3 != 0) goto L41
                goto L42
            L41:
                r2 = r1
            L42:
                if (r2 == 0) goto L45
                goto L47
            L45:
                java.lang.String r2 = ""
            L47:
                java.lang.String r3 = "has-toolbar"
                java.lang.Object r5 = r5.get(r3)
                if (r5 == 0) goto L67
                boolean r3 = r5 instanceof java.lang.String
                if (r3 == 0) goto L56
                java.lang.String r5 = (java.lang.String) r5
                goto L57
            L56:
                r5 = r1
            L57:
                if (r5 == 0) goto L67
                boolean r3 = kotlin.text.StringsKt.isBlank(r5)
                if (r3 != 0) goto L60
                r1 = r5
            L60:
                if (r1 == 0) goto L67
                boolean r5 = java.lang.Boolean.parseBoolean(r1)
                goto L68
            L67:
                r5 = 0
            L68:
                com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings r1 = new com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings
                r1.<init>(r0, r2, r5)
                return r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings.Companion.m20749a(java.util.Map):com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings");
        }

        public Companion() {
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.MixerBottomSheetSettings$b */
    public static final class C4993b implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final MixerBottomSheetSettings createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MixerBottomSheetSettings(parcel.readInt() == 0 ? null : Double.valueOf(parcel.readDouble()), parcel.readString(), parcel.readInt() != 0);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final MixerBottomSheetSettings[] newArray(int i11) {
            return new MixerBottomSheetSettings[i11];
        }
    }

    public MixerBottomSheetSettings() {
        this(null, null, false, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final boolean getHasToolbar() {
        return this.hasToolbar;
    }

    /* renamed from: b, reason: from getter */
    public final Double getHeightRatio() {
        return this.heightRatio;
    }

    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MixerBottomSheetSettings)) {
            return false;
        }
        MixerBottomSheetSettings mixerBottomSheetSettings = (MixerBottomSheetSettings) other;
        return Intrinsics.areEqual((Object) this.heightRatio, (Object) mixerBottomSheetSettings.heightRatio) && Intrinsics.areEqual(this.title, mixerBottomSheetSettings.title) && this.hasToolbar == mixerBottomSheetSettings.hasToolbar;
    }

    public int hashCode() {
        Double d11 = this.heightRatio;
        return ((((d11 == null ? 0 : d11.hashCode()) * 31) + this.title.hashCode()) * 31) + AbstractC2394o.m11299a(this.hasToolbar);
    }

    public String toString() {
        return "MixerBottomSheetSettings(heightRatio=" + this.heightRatio + ", title=" + this.title + ", hasToolbar=" + this.hasToolbar + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Double d11 = this.heightRatio;
        if (d11 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeDouble(d11.doubleValue());
        }
        dest.writeString(this.title);
        dest.writeInt(this.hasToolbar ? 1 : 0);
    }

    public MixerBottomSheetSettings(Double d11, String title, boolean z11) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.heightRatio = d11;
        this.title = title;
        this.hasToolbar = z11;
    }

    public /* synthetic */ MixerBottomSheetSettings(Double d11, String str, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : d11, (i11 & 2) != 0 ? "" : str, (i11 & 4) != 0 ? false : z11);
    }
}
