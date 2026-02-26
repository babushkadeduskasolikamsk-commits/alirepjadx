package com.alibaba.aliexpress.tile.bricks.core.pojo;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes4.dex */
public class TileStatisticData implements Parcelable {
    public static final Parcelable.Creator<TileStatisticData> CREATOR = new Parcelable.Creator<TileStatisticData>() { // from class: com.alibaba.aliexpress.tile.bricks.core.pojo.TileStatisticData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TileStatisticData createFromParcel(Parcel parcel) {
            return new TileStatisticData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TileStatisticData[] newArray(int i11) {
            return new TileStatisticData[i11];
        }
    };
    public long dataProcessTime;
    public long interactivelyTime;
    public long networkTime;
    public String pageNo;
    public long renderTime;
    public String sceneId;

    public TileStatisticData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public void reset() {
        this.sceneId = null;
        this.pageNo = null;
        this.networkTime = 0L;
        this.dataProcessTime = 0L;
        this.renderTime = 0L;
        this.interactivelyTime = 0L;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.sceneId);
        parcel.writeString(this.pageNo);
        parcel.writeLong(this.networkTime);
        parcel.writeLong(this.dataProcessTime);
        parcel.writeLong(this.renderTime);
        parcel.writeLong(this.interactivelyTime);
    }

    public TileStatisticData(Parcel parcel) {
        this.sceneId = parcel.readString();
        this.pageNo = parcel.readString();
        this.networkTime = parcel.readLong();
        this.dataProcessTime = parcel.readLong();
        this.renderTime = parcel.readLong();
        this.interactivelyTime = parcel.readLong();
    }
}
