package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.statist.RequestStatistic;
import anetwork.channel.statist.StatisticData;
import p383l5.C18868c;
import p601s5.AbstractC21430c;
import p616t5.InterfaceC21762h;

/* loaded from: classes.dex */
public class DefaultFinishEvent implements InterfaceC21762h, Parcelable {
    public static final Parcelable.Creator<DefaultFinishEvent> CREATOR = new C3059a();

    /* renamed from: a */
    public Object f11174a;

    /* renamed from: b */
    public int f11175b;

    /* renamed from: c */
    public String f11176c;

    /* renamed from: d */
    public StatisticData f11177d;

    /* renamed from: e */
    public final RequestStatistic f11178e;

    /* renamed from: f */
    public final C18868c f11179f;

    /* renamed from: anetwork.channel.aidl.DefaultFinishEvent$a */
    public static class C3059a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultFinishEvent createFromParcel(Parcel parcel) {
            return DefaultFinishEvent.m14373b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DefaultFinishEvent[] newArray(int i11) {
            return new DefaultFinishEvent[i11];
        }
    }

    public DefaultFinishEvent(int i11) {
        this(i11, null, null, null);
    }

    /* renamed from: b */
    public static DefaultFinishEvent m14373b(Parcel parcel) {
        DefaultFinishEvent defaultFinishEvent = new DefaultFinishEvent(0);
        try {
            defaultFinishEvent.f11175b = parcel.readInt();
            defaultFinishEvent.f11176c = parcel.readString();
            defaultFinishEvent.f11177d = (StatisticData) parcel.readSerializable();
        } catch (Throwable unused) {
        }
        return defaultFinishEvent;
    }

    @Override // p616t5.InterfaceC21762h
    /* renamed from: a */
    public int mo14374a() {
        return this.f11175b;
    }

    /* renamed from: c */
    public void m14375c(Object obj) {
        this.f11174a = obj;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // p616t5.InterfaceC21762h
    /* renamed from: i */
    public StatisticData mo14376i() {
        return this.f11177d;
    }

    @Override // p616t5.InterfaceC21762h
    /* renamed from: j */
    public String mo14377j() {
        return this.f11176c;
    }

    public String toString() {
        return "DefaultFinishEvent [code=" + this.f11175b + ", desc=" + this.f11176c + ", context=" + this.f11174a + ", statisticData=" + this.f11177d + "]";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f11175b);
        parcel.writeString(this.f11176c);
        StatisticData statisticData = this.f11177d;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
    }

    public DefaultFinishEvent(int i11, String str, C18868c c18868c) {
        this(i11, str, c18868c, c18868c != null ? c18868c.f55027r : null);
    }

    public DefaultFinishEvent(int i11, String str, C18868c c18868c, RequestStatistic requestStatistic) {
        this.f11177d = new StatisticData();
        this.f11175b = i11;
        this.f11176c = str == null ? AbstractC21430c.m68800b(i11) : str;
        this.f11179f = c18868c;
        this.f11178e = requestStatistic;
    }
}
