package com.example.xie.workbench.writing;

import kotlin.Metadata;

/* JADX INFO: compiled from: DesktopRandom.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u0003J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0003R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m444d2 = {"Lcom/example/xie/workbench/writing/DesktopRandom;", "", "seed", "", "<init>", "(I)V", "samples", "", "next", "nextPartner", "nextDouble", "", "max", "percent", "", "first", "second", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class DesktopRandom {
    public static final int $stable = 8;
    private int next;
    private int nextPartner = 21;
    private final int[] samples;

    public DesktopRandom(int i) {
        int[] iArr = new int[56];
        this.samples = iArr;
        int iAbs = 161803398 - (i == Integer.MIN_VALUE ? Integer.MAX_VALUE : Math.abs(i));
        iArr[55] = iAbs;
        int i2 = 1;
        int i3 = iAbs;
        int i4 = 1;
        while (i2 < 55) {
            this.samples[(i2 * 21) % 55] = i4;
            int i5 = i3 - i4;
            if (i5 < 0) {
                i5 += Integer.MAX_VALUE;
            }
            i2++;
            int i6 = i5;
            i3 = i4;
            i4 = i6;
        }
        for (int i7 = 0; i7 < 4; i7++) {
            for (int i8 = 1; i8 < 56; i8++) {
                int[] iArr2 = this.samples;
                int i9 = iArr2[i8] - iArr2[((i8 + 30) % 55) + 1];
                iArr2[i8] = i9;
                if (i9 < 0) {
                    iArr2[i8] = i9 + Integer.MAX_VALUE;
                }
            }
        }
    }

    public final double nextDouble() {
        int i = 1;
        int i2 = this.next + 1;
        this.next = i2;
        if (i2 >= 56) {
            this.next = 1;
            i2 = 1;
        }
        int i3 = this.nextPartner + 1;
        this.nextPartner = i3;
        if (i3 >= 56) {
            this.nextPartner = 1;
        } else {
            i = i3;
        }
        int[] iArr = this.samples;
        int i4 = iArr[i2] - iArr[i];
        if (i4 == Integer.MAX_VALUE) {
            i4--;
        }
        if (i4 < 0) {
            i4 += Integer.MAX_VALUE;
        }
        iArr[i2] = i4;
        return ((double) i4) * 4.656612875245797E-10d;
    }

    public final int next(int max) {
        return (int) (nextDouble() * ((double) max));
    }

    public final float percent(int first, int second) {
        int iMin = Math.min(first, second);
        int iMax = Math.max(first, second);
        return iMin == iMax ? iMin : iMin + (((float) nextDouble()) * (iMax - iMin));
    }
}
