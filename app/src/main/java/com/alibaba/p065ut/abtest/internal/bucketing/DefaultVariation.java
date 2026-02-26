package com.alibaba.p065ut.abtest.internal.bucketing;

import android.os.Parcel;
import android.os.Parcelable;
import com.alibaba.p065ut.abtest.Variation;
import p551rc.AbstractC20728d;

/* loaded from: classes4.dex */
public class DefaultVariation implements Variation {
    public static final Parcelable.Creator<DefaultVariation> CREATOR = new C4518a();

    /* renamed from: a */
    public final String f16323a;

    /* renamed from: b */
    public final String f16324b;

    /* renamed from: com.alibaba.ut.abtest.internal.bucketing.DefaultVariation$a */
    public static class C4518a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DefaultVariation createFromParcel(Parcel parcel) {
            return new DefaultVariation(parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DefaultVariation[] newArray(int i11) {
            return new DefaultVariation[i11];
        }
    }

    public DefaultVariation(String str, String str2) {
        this.f16323a = str;
        this.f16324b = str2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public String getName() {
        return this.f16323a;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public Object getValue(Object obj) {
        String str = this.f16324b;
        return str != null ? str : obj;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public boolean getValueAsBoolean(boolean z11) {
        String str = this.f16324b;
        if (str != null && str.length() != 0) {
            try {
                return Boolean.parseBoolean(this.f16324b);
            } catch (Exception e11) {
                AbstractC20728d.m66358p("DefaultVariation", "变量 '" + this.f16323a + "' 不能转换成 boolean 类型，变量值：" + this.f16324b, e11);
            }
        }
        return z11;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public double getValueAsDouble(double d11) {
        String str = this.f16324b;
        if (str != null && str.length() != 0) {
            try {
                return Double.parseDouble(this.f16324b);
            } catch (Exception e11) {
                AbstractC20728d.m66358p("DefaultVariation", "变量 '" + this.f16323a + "' 不能转换成 double 类型，变量值：" + this.f16324b, e11);
            }
        }
        return d11;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public float getValueAsFloat(float f11) {
        String str = this.f16324b;
        if (str != null && str.length() != 0) {
            try {
                return Float.parseFloat(this.f16324b);
            } catch (Exception e11) {
                AbstractC20728d.m66358p("DefaultVariation", "变量 '" + this.f16323a + "' 不能转换成 float 类型，变量值：" + this.f16324b, e11);
            }
        }
        return f11;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public int getValueAsInt(int i11) {
        String str = this.f16324b;
        if (str != null && str.length() != 0) {
            try {
                return Integer.parseInt(this.f16324b);
            } catch (Exception e11) {
                AbstractC20728d.m66358p("DefaultVariation", "变量 '" + this.f16323a + "' 不能转换成 int 类型，变量值：" + this.f16324b, e11);
            }
        }
        return i11;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public long getValueAsLong(long j11) {
        String str = this.f16324b;
        if (str != null && str.length() != 0) {
            try {
                return Long.parseLong(this.f16324b);
            } catch (Exception e11) {
                AbstractC20728d.m66358p("DefaultVariation", "变量 '" + this.f16323a + "' 不能转换成 long 类型，变量值：" + this.f16324b, e11);
            }
        }
        return j11;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public short getValueAsShort(short s11) {
        String str = this.f16324b;
        if (str != null && str.length() != 0) {
            try {
                return Short.parseShort(this.f16324b);
            } catch (Exception e11) {
                AbstractC20728d.m66358p("DefaultVariation", "变量 '" + this.f16323a + "' 不能转换成 short 类型，变量值：" + this.f16324b, e11);
            }
        }
        return s11;
    }

    @Override // com.alibaba.p065ut.abtest.Variation
    public String getValueAsString(String str) {
        String str2 = this.f16324b;
        return (str2 == null || str2.length() == 0) ? str : this.f16324b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        try {
            parcel.writeString(this.f16323a);
            parcel.writeString(this.f16324b);
        } catch (Throwable th2) {
            AbstractC20728d.m66351i("DefaultVariation", th2.getMessage(), th2);
        }
    }
}
