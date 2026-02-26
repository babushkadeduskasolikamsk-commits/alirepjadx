package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.util.ALog;
import anetwork.channel.statist.StatisticData;
import java.util.Map;
import p601s5.AbstractC21430c;
import p616t5.InterfaceC21767m;

/* loaded from: classes3.dex */
public class NetworkResponse implements InterfaceC21767m, Parcelable {
    public static final Parcelable.Creator<NetworkResponse> CREATOR = new C3061a();

    /* renamed from: a */
    public int f11185a;

    /* renamed from: b */
    public String f11186b;

    /* renamed from: c */
    public byte[] f11187c;

    /* renamed from: d */
    public Map f11188d;

    /* renamed from: e */
    public Throwable f11189e;

    /* renamed from: f */
    public StatisticData f11190f;

    /* renamed from: anetwork.channel.aidl.NetworkResponse$a */
    public static class C3061a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NetworkResponse createFromParcel(Parcel parcel) {
            return NetworkResponse.m14386b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NetworkResponse[] newArray(int i11) {
            return new NetworkResponse[i11];
        }
    }

    public NetworkResponse() {
    }

    /* renamed from: b */
    public static NetworkResponse m14386b(Parcel parcel) {
        NetworkResponse networkResponse = new NetworkResponse();
        try {
            networkResponse.f11185a = parcel.readInt();
            networkResponse.f11186b = parcel.readString();
            int i11 = parcel.readInt();
            if (i11 > 0) {
                byte[] bArr = new byte[i11];
                networkResponse.f11187c = bArr;
                parcel.readByteArray(bArr);
            }
            networkResponse.f11188d = parcel.readHashMap(NetworkResponse.class.getClassLoader());
            try {
                networkResponse.f11190f = (StatisticData) parcel.readSerializable();
            } catch (Throwable unused) {
                ALog.m14360f("anet.NetworkResponse", "[readFromParcel] source.readSerializable() error", null, new Object[0]);
            }
        } catch (Exception e11) {
            ALog.m14364j("anet.NetworkResponse", "[readFromParcel]", null, e11, new Object[0]);
        }
        return networkResponse;
    }

    @Override // p616t5.InterfaceC21767m
    /* renamed from: a */
    public byte[] mo14387a() {
        return this.f11187c;
    }

    /* renamed from: c */
    public void m14388c(byte[] bArr) {
        this.f11187c = bArr;
    }

    /* renamed from: d */
    public void m14389d(Map map) {
        this.f11188d = map;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public void m14390e(String str) {
        this.f11186b = str;
    }

    /* renamed from: f */
    public void m14391f(StatisticData statisticData) {
        this.f11190f = statisticData;
    }

    /* renamed from: g */
    public void m14392g(int i11) {
        this.f11185a = i11;
        this.f11186b = AbstractC21430c.m68800b(i11);
    }

    @Override // p616t5.InterfaceC21767m
    public int getStatusCode() {
        return this.f11185a;
    }

    @Override // p616t5.InterfaceC21767m
    /* renamed from: i */
    public StatisticData mo14393i() {
        return this.f11190f;
    }

    @Override // p616t5.InterfaceC21767m
    /* renamed from: j */
    public String mo14394j() {
        return this.f11186b;
    }

    @Override // p616t5.InterfaceC21767m
    /* renamed from: k */
    public Map mo14395k() {
        return this.f11188d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("NetworkResponse [");
        sb2.append("statusCode=");
        sb2.append(this.f11185a);
        sb2.append(", desc=");
        sb2.append(this.f11186b);
        sb2.append(", connHeadFields=");
        sb2.append(this.f11188d);
        sb2.append(", bytedata=");
        byte[] bArr = this.f11187c;
        sb2.append(bArr != null ? new String(bArr) : "");
        sb2.append(", error=");
        sb2.append(this.f11189e);
        sb2.append(", statisticData=");
        sb2.append(this.f11190f);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // p616t5.InterfaceC21767m
    /* renamed from: u */
    public Throwable mo14396u() {
        return this.f11189e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f11185a);
        parcel.writeString(this.f11186b);
        byte[] bArr = this.f11187c;
        int length = bArr != null ? bArr.length : 0;
        parcel.writeInt(length);
        if (length > 0) {
            parcel.writeByteArray(this.f11187c);
        }
        parcel.writeMap(this.f11188d);
        StatisticData statisticData = this.f11190f;
        if (statisticData != null) {
            parcel.writeSerializable(statisticData);
        }
    }

    public NetworkResponse(int i11) {
        this.f11185a = i11;
        this.f11186b = AbstractC21430c.m68800b(i11);
    }
}
