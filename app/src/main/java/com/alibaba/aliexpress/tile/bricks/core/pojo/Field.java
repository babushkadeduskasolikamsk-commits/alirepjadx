package com.alibaba.aliexpress.tile.bricks.core.pojo;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.v4.media.AbstractC0272a;
import com.alibaba.fastjson.JSONObject;
import java.io.Serializable;
import p261h8.C15059d;
import p386l8.InterfaceC18886b;

/* loaded from: classes4.dex */
public class Field implements Parcelable, Serializable {
    public static final Parcelable.Creator<Field> CREATOR = new Parcelable.Creator<Field>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.Field.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Field createFromParcel(Parcel parcel) {
            return new Field(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Field[] newArray(int i11) {
            return new Field[i11];
        }
    };
    public static final String CURRENCY_TYPE = "currency";
    public String bizId;
    public Action event;
    public JSONObject extInfo;
    public Integer index;
    public JSONObject style;
    public String type;
    public String value;

    public Field() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getText() {
        AbstractC0272a.m854a(C15059d.m52605b().mo52606a(InterfaceC18886b.class));
        return this.value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.index.intValue());
        parcel.writeString(this.type);
        parcel.writeString(this.value);
        parcel.writeParcelable(this.event, i11);
        parcel.writeSerializable(this.style);
        parcel.writeSerializable(this.extInfo);
        parcel.writeString(this.bizId);
    }

    public Field(Parcel parcel) {
        this.index = Integer.valueOf(parcel.readInt());
        this.type = parcel.readString();
        this.value = parcel.readString();
        this.event = (Action) parcel.readParcelable(Action.class.getClassLoader());
        this.style = (JSONObject) parcel.readSerializable();
        this.extInfo = (JSONObject) parcel.readSerializable();
        this.bizId = parcel.readString();
    }
}
