package com.alibaba.aliexpresshd.home.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* loaded from: classes.dex */
public class PayloadList implements Parcelable {
    public static final Parcelable.Creator<PayloadList> CREATOR = new Parcelable.Creator<PayloadList>() { // from class: com.alibaba.aliexpresshd.home.pojo.PayloadList.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PayloadList createFromParcel(Parcel parcel) {
            return new PayloadList(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public PayloadList[] newArray(int i11) {
            return new PayloadList[i11];
        }
    };
    public Payload payload;
    public int version;

    public static class Payload implements Parcelable {
        public static final Parcelable.Creator<Payload> CREATOR = new Parcelable.Creator<Payload>() { // from class: com.alibaba.aliexpresshd.home.pojo.PayloadList.Payload.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Payload createFromParcel(Parcel parcel) {
                return new Payload(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Payload[] newArray(int i11) {
                return new Payload[i11];
            }
        };
        public List<Tab> tabs;

        public Payload() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeTypedList(this.tabs);
        }

        public Payload(Parcel parcel) {
            this.tabs = parcel.createTypedArrayList(Tab.CREATOR);
        }
    }

    public static class Tab implements Parcelable {
        public static final Parcelable.Creator<Tab> CREATOR = new Parcelable.Creator<Tab>() { // from class: com.alibaba.aliexpresshd.home.pojo.PayloadList.Tab.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Tab createFromParcel(Parcel parcel) {
                return new Tab(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public Tab[] newArray(int i11) {
                return new Tab[i11];
            }
        };
        public String name;

        public Tab() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeString(this.name);
        }

        public Tab(Parcel parcel) {
            this.name = parcel.readString();
        }
    }

    public PayloadList() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.payload, i11);
        parcel.writeInt(this.version);
    }

    public PayloadList(Parcel parcel) {
        this.payload = (Payload) parcel.readParcelable(Payload.class.getClassLoader());
        this.version = parcel.readInt();
    }
}
