package com.hyphenate.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.media.ExifInterface;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.text.TextUtils;
import cn.leancloud.LCStatus;
import com.facebook.imagepipeline.common.RotationOptions;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;

/* loaded from: classes2.dex */
public class ImageUtils {
    public static final int SCALE_IMAGE_HEIGHT = 960;
    public static final int SCALE_IMAGE_WIDTH = 640;

    public static int calculateInSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        if (i3 <= i2 && i4 <= i) {
            return 1;
        }
        int iRound = Math.round(i3 / i2);
        int iRound2 = Math.round(i4 / i);
        return iRound > iRound2 ? iRound : iRound2;
    }

    public static Bitmap decodeScaleImage(Context context, int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(context.getResources(), i, options);
        options.inSampleSize = calculateInSampleSize(options, i2, i3);
        options.inJustDecodeBounds = false;
        return BitmapFactory.decodeResource(context.getResources(), i, options);
    }

    public static Bitmap getBitmapByUri(Context context, Uri uri, BitmapFactory.Options options) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        Bitmap bitmapDecodeFileDescriptor = BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
        parcelFileDescriptorOpenFileDescriptor.close();
        return bitmapDecodeFileDescriptor;
    }

    public static BitmapFactory.Options getBitmapOptions(Context context, Uri uri) throws IOException {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        BitmapFactory.decodeFileDescriptor(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor(), null, options);
        parcelFileDescriptorOpenFileDescriptor.close();
        return options;
    }

    public static long getFileLength(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        return UriUtils.getFileLength(context, Uri.parse(str));
    }

    public static String getFilename(Context context, String str) {
        return (!TextUtils.isEmpty(str) && UriUtils.isFileExistByUri(context, Uri.parse(str))) ? UriUtils.getFileNameByUri(context, Uri.parse(str)) : "";
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap) {
        return getRoundedCornerBitmap(bitmap, 6.0f);
    }

    public static Uri getScaledImage(Context context, Uri uri) throws IOException {
        if (uri == null) {
            return uri;
        }
        try {
            if (UriUtils.getFileLength(context, uri) <= 102400) {
                EMLog.d("img", "use original small image");
                return uri;
            }
            Bitmap bitmapDecodeScaleImage = decodeScaleImage(context, uri, SCALE_IMAGE_WIDTH, SCALE_IMAGE_HEIGHT);
            File fileCreateTempFile = File.createTempFile(LCStatus.ATTR_IMAGE, ".jpg", context.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            if (bitmapDecodeScaleImage != null) {
                bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.d("img", "compared to small fle" + fileCreateTempFile.getAbsolutePath() + " size:" + fileCreateTempFile.length());
            return Uri.fromFile(fileCreateTempFile);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getScaledImageByUri(Context context, String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        EMLog.d("img", "original localPath: " + str);
        Uri uri = Uri.parse(str);
        if (!UriUtils.isFileExistByUri(context, uri)) {
            return str;
        }
        String filePath = UriUtils.getFilePath(context, uri);
        if (!TextUtils.isEmpty(filePath)) {
            return getScaledImage(context, filePath);
        }
        Uri scaledImage = getScaledImage(context, uri);
        return scaledImage == null ? str : scaledImage.toString();
    }

    public static String getThumbnailImage(String str, int i) throws IOException {
        Bitmap bitmapDecodeScaleImage = decodeScaleImage(str, i, i);
        try {
            File fileCreateTempFile = File.createTempFile(LCStatus.ATTR_IMAGE, ".jpg");
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            if (bitmapDecodeScaleImage != null) {
                bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.d("img", "generate thumbnail image at:" + fileCreateTempFile.getAbsolutePath() + " size:" + fileCreateTempFile.length());
            return fileCreateTempFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static Bitmap getVideoThumbnail(String str, int i, int i2, int i3) {
        Bitmap bitmapCreateVideoThumbnail = ThumbnailUtils.createVideoThumbnail(str, i3);
        EMLog.d("getVideoThumbnail", "video thumb width:" + bitmapCreateVideoThumbnail.getWidth());
        EMLog.d("getVideoThumbnail", "video thumb height:" + bitmapCreateVideoThumbnail.getHeight());
        return ThumbnailUtils.extractThumbnail(bitmapCreateVideoThumbnail, i, i2, 2);
    }

    public static Bitmap mergeImages(int i, int i2, List<Bitmap> list) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(-3355444);
        EMLog.d("img", "merge images to size:" + i + "*" + i2 + " with images:" + list.size());
        int i3 = list.size() <= 4 ? 2 : 3;
        int i4 = (i - 4) / i3;
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            for (int i7 = 0; i7 < i3; i7++) {
                Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(list.get(i5), i4, i4, true);
                Bitmap roundedCornerBitmap = getRoundedCornerBitmap(bitmapCreateScaledBitmap, 2.0f);
                bitmapCreateScaledBitmap.recycle();
                canvas.drawBitmap(roundedCornerBitmap, (i7 * i4) + i7 + 2, (i6 * i4) + i6 + 2, (Paint) null);
                roundedCornerBitmap.recycle();
                i5++;
                if (i5 == list.size()) {
                    return bitmapCreateBitmap;
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public static int readPictureDegree(Context context, Uri uri) throws IOException {
        int i = 0;
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            int attributeInt = new ExifInterface(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                i = 180;
            } else if (attributeInt == 6) {
                i = 90;
            } else if (attributeInt == 8) {
                i = RotationOptions.ROTATE_270;
            }
            parcelFileDescriptorOpenFileDescriptor.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return i;
    }

    public static Bitmap rotateImageView(int i, Bitmap bitmap) {
        Matrix matrix = new Matrix();
        matrix.postRotate(i);
        return Bitmap.createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, true);
    }

    public static String saveVideoThumb(File file, int i, int i2, int i3) throws IOException {
        FileOutputStream fileOutputStream;
        Bitmap videoThumbnail = getVideoThumbnail(file.getAbsolutePath(), i, i2, i3);
        File file2 = new File(PathUtil.getInstance().getVideoPath(), "th" + file.getName());
        try {
            file2.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
        try {
            fileOutputStream = new FileOutputStream(file2);
        } catch (FileNotFoundException e2) {
            e2.printStackTrace();
            fileOutputStream = null;
        }
        videoThumbnail.compress(Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
        if (fileOutputStream != null) {
            try {
                fileOutputStream.flush();
            } catch (IOException e3) {
                e3.printStackTrace();
            }
        }
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
        return file2.getAbsolutePath();
    }

    public static Bitmap decodeScaleImage(Context context, Uri uri, int i, int i2) throws IOException {
        BitmapFactory.Options bitmapOptions = getBitmapOptions(context, uri);
        int iCalculateInSampleSize = calculateInSampleSize(bitmapOptions, i, i2);
        EMLog.d("img", "original wid" + bitmapOptions.outWidth + " original height:" + bitmapOptions.outHeight + " sample:" + iCalculateInSampleSize);
        bitmapOptions.inSampleSize = iCalculateInSampleSize;
        bitmapOptions.inJustDecodeBounds = false;
        Bitmap bitmapByUri = getBitmapByUri(context, uri, bitmapOptions);
        int pictureDegree = readPictureDegree(context, uri);
        if (bitmapByUri == null || pictureDegree == 0) {
            return bitmapByUri;
        }
        Bitmap bitmapRotateImageView = rotateImageView(pictureDegree, bitmapByUri);
        bitmapByUri.recycle();
        return bitmapRotateImageView;
    }

    public static BitmapFactory.Options getBitmapOptions(Context context, String str) {
        if (TextUtils.isEmpty(str) || !UriUtils.isFileExistByUri(context, Uri.parse(str))) {
            return null;
        }
        String filePath = UriUtils.getFilePath(context, str);
        if (!TextUtils.isEmpty(filePath)) {
            return getBitmapOptions(filePath);
        }
        try {
            return getBitmapOptions(context, Uri.parse(str));
        } catch (IOException e) {
            EMLog.e("img", "get bitmap options fail by " + e.getMessage());
            return null;
        }
    }

    public static Bitmap getRoundedCornerBitmap(Bitmap bitmap, float f) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
        RectF rectF = new RectF(rect);
        paint.setAntiAlias(true);
        canvas.drawARGB(0, 0, 0, 0);
        paint.setColor(-12434878);
        canvas.drawRoundRect(rectF, f, f, paint);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
        canvas.drawBitmap(bitmap, rect, rect, paint);
        return bitmapCreateBitmap;
    }

    public static String getScaledImage(Context context, String str) throws IOException {
        File file = new File(str);
        if (!file.exists()) {
            return str;
        }
        long length = file.length();
        EMLog.d("img", "original img size:" + length);
        if (length <= 102400) {
            EMLog.d("img", "use original small image");
            return str;
        }
        Bitmap bitmapDecodeScaleImage = decodeScaleImage(str, SCALE_IMAGE_WIDTH, SCALE_IMAGE_HEIGHT);
        try {
            File fileCreateTempFile = File.createTempFile(LCStatus.ATTR_IMAGE, ".jpg", context.getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            if (bitmapDecodeScaleImage != null) {
                bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 70, fileOutputStream);
            }
            fileOutputStream.close();
            EMLog.d("img", "compared to small fle" + fileCreateTempFile.getAbsolutePath() + " size:" + fileCreateTempFile.length());
            return fileCreateTempFile.getAbsolutePath();
        } catch (Exception e) {
            e.printStackTrace();
            return str;
        }
    }

    public static int readPictureDegree(String str) {
        try {
            int attributeInt = new ExifInterface(str).getAttributeInt("Orientation", 1);
            if (attributeInt == 3) {
                return 180;
            }
            if (attributeInt == 6) {
                return 90;
            }
            if (attributeInt != 8) {
                return 0;
            }
            return RotationOptions.ROTATE_270;
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static Bitmap decodeScaleImage(String str, int i, int i2) {
        BitmapFactory.Options bitmapOptions = getBitmapOptions(str);
        int iCalculateInSampleSize = calculateInSampleSize(bitmapOptions, i, i2);
        EMLog.d("img", "original wid" + bitmapOptions.outWidth + " original height:" + bitmapOptions.outHeight + " sample:" + iCalculateInSampleSize);
        bitmapOptions.inSampleSize = iCalculateInSampleSize;
        bitmapOptions.inJustDecodeBounds = false;
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, bitmapOptions);
        int pictureDegree = readPictureDegree(str);
        if (bitmapDecodeFile == null || pictureDegree == 0) {
            return bitmapDecodeFile;
        }
        Bitmap bitmapRotateImageView = rotateImageView(pictureDegree, bitmapDecodeFile);
        bitmapDecodeFile.recycle();
        return bitmapRotateImageView;
    }

    public static BitmapFactory.Options getBitmapOptions(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(str, options);
        return options;
    }

    public static String getScaledImage(Context context, String str, int i) throws IOException {
        File file = new File(str);
        if (file.exists()) {
            long length = file.length();
            EMLog.d("img", "original img size:" + length);
            if (length > 102400) {
                Bitmap bitmapDecodeScaleImage = decodeScaleImage(str, SCALE_IMAGE_WIDTH, SCALE_IMAGE_HEIGHT);
                try {
                    File file2 = new File(context.getExternalCacheDir(), "eaemobTemp" + i + ".jpg");
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    if (bitmapDecodeScaleImage != null) {
                        bitmapDecodeScaleImage.compress(Bitmap.CompressFormat.JPEG, 60, fileOutputStream);
                    }
                    fileOutputStream.close();
                    EMLog.d("img", "compared to small fle" + file2.getAbsolutePath() + " size:" + file2.length());
                    return file2.getAbsolutePath();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        return str;
    }
}
