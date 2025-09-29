package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.image.EncodedImage;

/* loaded from: classes.dex */
public final class ThumbnailSizeChecker {
    public static final float ACCEPTABLE_REQUESTED_TO_ACTUAL_SIZE_RATIO = 1.3333334f;
    public static final ThumbnailSizeChecker INSTANCE = new ThumbnailSizeChecker();
    private static final int ROTATED_90_DEGREES_CLOCKWISE = 90;
    private static final int ROTATED_90_DEGREES_COUNTER_CLOCKWISE = 270;

    private ThumbnailSizeChecker() {
    }

    public static final int getAcceptableSize(int i) {
        return (int) (i * 1.3333334f);
    }

    public static final boolean isImageBigEnough(int i, int i2, ResizeOptions resizeOptions) {
        if (resizeOptions == null) {
            if (getAcceptableSize(i) < 2048.0f || getAcceptableSize(i2) < 2048) {
                return false;
            }
        } else if (getAcceptableSize(i) < resizeOptions.width || getAcceptableSize(i2) < resizeOptions.height) {
            return false;
        }
        return true;
    }

    public static final boolean isImageBigEnough(EncodedImage encodedImage, ResizeOptions resizeOptions) {
        if (encodedImage == null) {
            return false;
        }
        int rotationAngle = encodedImage.getRotationAngle();
        if (rotationAngle != 90 && rotationAngle != 270) {
            return isImageBigEnough(encodedImage.getWidth(), encodedImage.getHeight(), resizeOptions);
        }
        return isImageBigEnough(encodedImage.getHeight(), encodedImage.getWidth(), resizeOptions);
    }
}
