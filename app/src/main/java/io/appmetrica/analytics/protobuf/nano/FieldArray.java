package io.appmetrica.analytics.protobuf.nano;

/* loaded from: classes6.dex */
public final class FieldArray implements Cloneable {
    private static final FieldData DELETED = new FieldData();
    private FieldData[] mData;
    private int[] mFieldNumbers;
    private boolean mGarbage;
    private int mSize;

    public FieldArray() {
        this(10);
    }

    private boolean arrayEquals(int[] iArr, int[] iArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (iArr[i12] != iArr2[i12]) {
                return false;
            }
        }
        return true;
    }

    private int binarySearch(int i11) {
        int i12 = this.mSize - 1;
        int i13 = 0;
        while (i13 <= i12) {
            int i14 = (i13 + i12) >>> 1;
            int i15 = this.mFieldNumbers[i14];
            if (i15 < i11) {
                i13 = i14 + 1;
            } else {
                if (i15 <= i11) {
                    return i14;
                }
                i12 = i14 - 1;
            }
        }
        return ~i13;
    }

    /* renamed from: gc */
    private void m55683gc() {
        int i11 = this.mSize;
        int[] iArr = this.mFieldNumbers;
        FieldData[] fieldDataArr = this.mData;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            FieldData fieldData = fieldDataArr[i13];
            if (fieldData != DELETED) {
                if (i13 != i12) {
                    iArr[i12] = iArr[i13];
                    fieldDataArr[i12] = fieldData;
                    fieldDataArr[i13] = null;
                }
                i12++;
            }
        }
        this.mGarbage = false;
        this.mSize = i12;
    }

    private int idealByteArraySize(int i11) {
        for (int i12 = 4; i12 < 32; i12++) {
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                return i13;
            }
        }
        return i11;
    }

    private int idealIntArraySize(int i11) {
        return idealByteArraySize(i11 * 4) / 4;
    }

    public FieldData dataAt(int i11) {
        if (this.mGarbage) {
            m55683gc();
        }
        return this.mData[i11];
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FieldArray)) {
            return false;
        }
        FieldArray fieldArray = (FieldArray) obj;
        return size() == fieldArray.size() && arrayEquals(this.mFieldNumbers, fieldArray.mFieldNumbers, this.mSize) && arrayEquals(this.mData, fieldArray.mData, this.mSize);
    }

    public FieldData get(int i11) {
        FieldData fieldData;
        int iBinarySearch = binarySearch(i11);
        if (iBinarySearch < 0 || (fieldData = this.mData[iBinarySearch]) == DELETED) {
            return null;
        }
        return fieldData;
    }

    public int hashCode() {
        if (this.mGarbage) {
            m55683gc();
        }
        int iHashCode = 17;
        for (int i11 = 0; i11 < this.mSize; i11++) {
            iHashCode = (((iHashCode * 31) + this.mFieldNumbers[i11]) * 31) + this.mData[i11].hashCode();
        }
        return iHashCode;
    }

    public boolean isEmpty() {
        return size() == 0;
    }

    public void put(int i11, FieldData fieldData) {
        int iBinarySearch = binarySearch(i11);
        if (iBinarySearch >= 0) {
            this.mData[iBinarySearch] = fieldData;
            return;
        }
        int i12 = ~iBinarySearch;
        int i13 = this.mSize;
        if (i12 < i13) {
            FieldData[] fieldDataArr = this.mData;
            if (fieldDataArr[i12] == DELETED) {
                this.mFieldNumbers[i12] = i11;
                fieldDataArr[i12] = fieldData;
                return;
            }
        }
        if (this.mGarbage && i13 >= this.mFieldNumbers.length) {
            m55683gc();
            i12 = ~binarySearch(i11);
        }
        int i14 = this.mSize;
        if (i14 >= this.mFieldNumbers.length) {
            int iIdealIntArraySize = idealIntArraySize(i14 + 1);
            int[] iArr = new int[iIdealIntArraySize];
            FieldData[] fieldDataArr2 = new FieldData[iIdealIntArraySize];
            int[] iArr2 = this.mFieldNumbers;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            FieldData[] fieldDataArr3 = this.mData;
            System.arraycopy(fieldDataArr3, 0, fieldDataArr2, 0, fieldDataArr3.length);
            this.mFieldNumbers = iArr;
            this.mData = fieldDataArr2;
        }
        int i15 = this.mSize - i12;
        if (i15 != 0) {
            int[] iArr3 = this.mFieldNumbers;
            int i16 = i12 + 1;
            System.arraycopy(iArr3, i12, iArr3, i16, i15);
            FieldData[] fieldDataArr4 = this.mData;
            System.arraycopy(fieldDataArr4, i12, fieldDataArr4, i16, this.mSize - i12);
        }
        this.mFieldNumbers[i12] = i11;
        this.mData[i12] = fieldData;
        this.mSize++;
    }

    public void remove(int i11) {
        int iBinarySearch = binarySearch(i11);
        if (iBinarySearch >= 0) {
            FieldData[] fieldDataArr = this.mData;
            FieldData fieldData = fieldDataArr[iBinarySearch];
            FieldData fieldData2 = DELETED;
            if (fieldData != fieldData2) {
                fieldDataArr[iBinarySearch] = fieldData2;
                this.mGarbage = true;
            }
        }
    }

    public int size() {
        if (this.mGarbage) {
            m55683gc();
        }
        return this.mSize;
    }

    public FieldArray(int i11) {
        this.mGarbage = false;
        int iIdealIntArraySize = idealIntArraySize(i11);
        this.mFieldNumbers = new int[iIdealIntArraySize];
        this.mData = new FieldData[iIdealIntArraySize];
        this.mSize = 0;
    }

    private boolean arrayEquals(FieldData[] fieldDataArr, FieldData[] fieldDataArr2, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (!fieldDataArr[i12].equals(fieldDataArr2[i12])) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final FieldArray m74302clone() {
        int size = size();
        FieldArray fieldArray = new FieldArray(size);
        System.arraycopy(this.mFieldNumbers, 0, fieldArray.mFieldNumbers, 0, size);
        for (int i11 = 0; i11 < size; i11++) {
            FieldData fieldData = this.mData[i11];
            if (fieldData != null) {
                fieldArray.mData[i11] = fieldData.m74303clone();
            }
        }
        fieldArray.mSize = size;
        return fieldArray;
    }
}
