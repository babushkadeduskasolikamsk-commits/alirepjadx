package com.aliexpress.aer.core.mixer.notifications;

import android.os.Parcel;
import android.os.Parcelable;
import com.taobao.accs.common.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.parcelize.Parcelize;
import kotlinx.serialization.json.JsonObject;
import org.jetbrains.annotations.NotNull;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification;", "Landroid/os/Parcelable;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "ReloadTemplateNotification", "ForceReloadScreenNotification", "WebViewMixerEvent", "Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification$ForceReloadScreenNotification;", "Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification$ReloadTemplateNotification;", "Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification$WebViewMixerEvent;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public abstract class MixerNotification implements Parcelable {

    @Parcelize
    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification$ForceReloadScreenNotification;", "Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification;", "", "mixerId", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ForceReloadScreenNotification extends MixerNotification {

        @NotNull
        public static final Parcelable.Creator<ForceReloadScreenNotification> CREATOR = new C5119a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String mixerId;

        /* renamed from: com.aliexpress.aer.core.mixer.notifications.MixerNotification$ForceReloadScreenNotification$a */
        /* loaded from: classes4.dex */
        public static final class C5119a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ForceReloadScreenNotification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ForceReloadScreenNotification(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ForceReloadScreenNotification[] newArray(int i11) {
                return new ForceReloadScreenNotification[i11];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ForceReloadScreenNotification(String mixerId) {
            super(null);
            Intrinsics.checkNotNullParameter(mixerId, "mixerId");
            this.mixerId = mixerId;
        }

        /* renamed from: a, reason: from getter */
        public final String getMixerId() {
            return this.mixerId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ForceReloadScreenNotification) && Intrinsics.areEqual(this.mixerId, ((ForceReloadScreenNotification) other).mixerId);
        }

        public int hashCode() {
            return this.mixerId.hashCode();
        }

        public String toString() {
            return "ForceReloadScreenNotification(mixerId=" + this.mixerId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mixerId);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0011\u0010\u000eJ\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0010¨\u0006\u0019"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification$ReloadTemplateNotification;", "Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification;", "", "mixerId", "<init>", "(Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class ReloadTemplateNotification extends MixerNotification {

        @NotNull
        public static final Parcelable.Creator<ReloadTemplateNotification> CREATOR = new C5120a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String mixerId;

        /* renamed from: com.aliexpress.aer.core.mixer.notifications.MixerNotification$ReloadTemplateNotification$a */
        /* loaded from: classes4.dex */
        public static final class C5120a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ReloadTemplateNotification createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ReloadTemplateNotification(parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ReloadTemplateNotification[] newArray(int i11) {
                return new ReloadTemplateNotification[i11];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReloadTemplateNotification(String mixerId) {
            super(null);
            Intrinsics.checkNotNullParameter(mixerId, "mixerId");
            this.mixerId = mixerId;
        }

        /* renamed from: a, reason: from getter */
        public final String getMixerId() {
            return this.mixerId;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ReloadTemplateNotification) && Intrinsics.areEqual(this.mixerId, ((ReloadTemplateNotification) other).mixerId);
        }

        public int hashCode() {
            return this.mixerId.hashCode();
        }

        public String toString() {
            return "ReloadTemplateNotification(mixerId=" + this.mixerId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.mixerId);
        }
    }

    @Parcelize
    @Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B$\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000b\u0010\u0006\u001a\u00070\u0004¢\u0006\u0002\b\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0012J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0014R\u001c\u0010\u0006\u001a\u00070\u0004¢\u0006\u0002\b\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014¨\u0006!"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification$WebViewMixerEvent;", "Lcom/aliexpress/aer/core/mixer/notifications/MixerNotification;", "", "eventName", "Lkotlinx/serialization/json/JsonObject;", "Lkotlinx/parcelize/RawValue;", "params", "mixerId", "<init>", "(Ljava/lang/String;Lkotlinx/serialization/json/JsonObject;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", Constants.KEY_FLAGS, "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "Lkotlinx/serialization/json/JsonObject;", "c", "()Lkotlinx/serialization/json/JsonObject;", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final /* data */ class WebViewMixerEvent extends MixerNotification {

        @NotNull
        public static final Parcelable.Creator<WebViewMixerEvent> CREATOR = new C5121a();

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final JsonObject params;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String mixerId;

        /* renamed from: com.aliexpress.aer.core.mixer.notifications.MixerNotification$WebViewMixerEvent$a */
        /* loaded from: classes4.dex */
        public static final class C5121a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final WebViewMixerEvent createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new WebViewMixerEvent(parcel.readString(), (JsonObject) parcel.readValue(WebViewMixerEvent.class.getClassLoader()), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final WebViewMixerEvent[] newArray(int i11) {
                return new WebViewMixerEvent[i11];
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public WebViewMixerEvent(String eventName, JsonObject params, String mixerId) {
            super(null);
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(mixerId, "mixerId");
            this.eventName = eventName;
            this.params = params;
            this.mixerId = mixerId;
        }

        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        /* renamed from: b, reason: from getter */
        public final String getMixerId() {
            return this.mixerId;
        }

        /* renamed from: c, reason: from getter */
        public final JsonObject getParams() {
            return this.params;
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WebViewMixerEvent)) {
                return false;
            }
            WebViewMixerEvent webViewMixerEvent = (WebViewMixerEvent) other;
            return Intrinsics.areEqual(this.eventName, webViewMixerEvent.eventName) && Intrinsics.areEqual(this.params, webViewMixerEvent.params) && Intrinsics.areEqual(this.mixerId, webViewMixerEvent.mixerId);
        }

        public int hashCode() {
            return (((this.eventName.hashCode() * 31) + this.params.hashCode()) * 31) + this.mixerId.hashCode();
        }

        public String toString() {
            return "WebViewMixerEvent(eventName=" + this.eventName + ", params=" + this.params + ", mixerId=" + this.mixerId + ")";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int flags) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.eventName);
            dest.writeValue(this.params);
            dest.writeString(this.mixerId);
        }
    }

    public /* synthetic */ MixerNotification(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final String getName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    private MixerNotification() {
    }
}
