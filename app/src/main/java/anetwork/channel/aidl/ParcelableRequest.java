package anetwork.channel.aidl;

import android.os.Parcel;
import android.os.Parcelable;
import anet.channel.request.BodyEntry;
import anet.channel.util.ALog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p616t5.InterfaceC21755a;
import p616t5.InterfaceC21765k;
import p616t5.InterfaceC21766l;

/* loaded from: classes3.dex */
public class ParcelableRequest implements Parcelable {
    public static final Parcelable.Creator<ParcelableRequest> CREATOR = new C3064a();

    /* renamed from: a */
    public InterfaceC21766l f11199a;

    /* renamed from: b */
    public BodyEntry f11200b;

    /* renamed from: c */
    public int f11201c;

    /* renamed from: d */
    public String f11202d;

    /* renamed from: e */
    public String f11203e;

    /* renamed from: f */
    public boolean f11204f;

    /* renamed from: g */
    public String f11205g;

    /* renamed from: h */
    public Map f11206h;

    /* renamed from: i */
    public Map f11207i;

    /* renamed from: j */
    public int f11208j;

    /* renamed from: k */
    public int f11209k;

    /* renamed from: l */
    public String f11210l;

    /* renamed from: m */
    public String f11211m;

    /* renamed from: n */
    public Map f11212n;

    /* renamed from: anetwork.channel.aidl.ParcelableRequest$a */
    public static class C3064a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ParcelableRequest createFromParcel(Parcel parcel) {
            return ParcelableRequest.m14406b(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ParcelableRequest[] newArray(int i11) {
            return new ParcelableRequest[i11];
        }
    }

    public ParcelableRequest(InterfaceC21766l interfaceC21766l) {
        this.f11206h = null;
        this.f11207i = null;
        this.f11199a = interfaceC21766l;
        if (interfaceC21766l != null) {
            this.f11202d = interfaceC21766l.mo432l();
            this.f11201c = interfaceC21766l.mo430j();
            this.f11203e = interfaceC21766l.mo437q();
            this.f11204f = interfaceC21766l.mo428h();
            this.f11205g = interfaceC21766l.getMethod();
            List<InterfaceC21755a> headers = interfaceC21766l.getHeaders();
            if (headers != null) {
                this.f11206h = new HashMap();
                for (InterfaceC21755a interfaceC21755a : headers) {
                    this.f11206h.put(interfaceC21755a.getName(), interfaceC21755a.getValue());
                }
            }
            List<InterfaceC21765k> params = interfaceC21766l.getParams();
            if (params != null) {
                this.f11207i = new HashMap();
                for (InterfaceC21765k interfaceC21765k : params) {
                    this.f11207i.put(interfaceC21765k.getKey(), interfaceC21765k.getValue());
                }
            }
            this.f11200b = interfaceC21766l.mo439s();
            this.f11208j = interfaceC21766l.mo421a();
            this.f11209k = interfaceC21766l.getReadTimeout();
            this.f11210l = interfaceC21766l.getBizId();
            this.f11211m = interfaceC21766l.mo440t();
            this.f11212n = interfaceC21766l.mo433m();
        }
    }

    /* renamed from: b */
    public static ParcelableRequest m14406b(Parcel parcel) {
        ParcelableRequest parcelableRequest = new ParcelableRequest();
        try {
            parcelableRequest.f11201c = parcel.readInt();
            parcelableRequest.f11202d = parcel.readString();
            parcelableRequest.f11203e = parcel.readString();
            boolean z11 = true;
            if (parcel.readInt() != 1) {
                z11 = false;
            }
            parcelableRequest.f11204f = z11;
            parcelableRequest.f11205g = parcel.readString();
            if (parcel.readInt() != 0) {
                parcelableRequest.f11206h = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            if (parcel.readInt() != 0) {
                parcelableRequest.f11207i = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            parcelableRequest.f11200b = (BodyEntry) parcel.readParcelable(ParcelableRequest.class.getClassLoader());
            parcelableRequest.f11208j = parcel.readInt();
            parcelableRequest.f11209k = parcel.readInt();
            parcelableRequest.f11210l = parcel.readString();
            parcelableRequest.f11211m = parcel.readString();
            if (parcel.readInt() != 0) {
                parcelableRequest.f11212n = parcel.readHashMap(ParcelableRequest.class.getClassLoader());
            }
            return parcelableRequest;
        } catch (Throwable th2) {
            ALog.m14364j("anet.ParcelableRequest", "[readFromParcel]", null, th2, new Object[0]);
            return parcelableRequest;
        }
    }

    /* renamed from: a */
    public String m14407a(String str) {
        Map map = this.f11212n;
        if (map == null) {
            return null;
        }
        return (String) map.get(str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        InterfaceC21766l interfaceC21766l = this.f11199a;
        if (interfaceC21766l == null) {
            return;
        }
        try {
            parcel.writeInt(interfaceC21766l.mo430j());
            parcel.writeString(this.f11202d);
            parcel.writeString(this.f11199a.mo437q());
            parcel.writeInt(this.f11199a.mo428h() ? 1 : 0);
            parcel.writeString(this.f11199a.getMethod());
            parcel.writeInt(this.f11206h == null ? 0 : 1);
            Map map = this.f11206h;
            if (map != null) {
                parcel.writeMap(map);
            }
            parcel.writeInt(this.f11207i == null ? 0 : 1);
            Map map2 = this.f11207i;
            if (map2 != null) {
                parcel.writeMap(map2);
            }
            parcel.writeParcelable(this.f11200b, 0);
            parcel.writeInt(this.f11199a.mo421a());
            parcel.writeInt(this.f11199a.getReadTimeout());
            parcel.writeString(this.f11199a.getBizId());
            parcel.writeString(this.f11199a.mo440t());
            Map mapMo433m = this.f11199a.mo433m();
            parcel.writeInt(mapMo433m == null ? 0 : 1);
            if (mapMo433m != null) {
                parcel.writeMap(mapMo433m);
            }
        } catch (Throwable th2) {
            ALog.m14364j("anet.ParcelableRequest", "[writeToParcel]", null, th2, new Object[0]);
        }
    }

    public ParcelableRequest() {
        this.f11206h = null;
        this.f11207i = null;
    }
}
