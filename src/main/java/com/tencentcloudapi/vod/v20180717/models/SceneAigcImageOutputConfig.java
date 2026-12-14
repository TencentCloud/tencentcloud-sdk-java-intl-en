/*
 * Copyright (c) 2017-2025 Tencent. All Rights Reserved.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *    http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package com.tencentcloudapi.vod.v20180717.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class SceneAigcImageOutputConfig extends AbstractModel {

    /**
    * <p>Storage mode</p><p>Valid values:</p><ul><li>Temporary: Temporary storage. The generated video file will not be stored in VOD. A temporary access URL valid for 7 days can be obtained in the event notification.</li><li>Permanent: Permanent storage. The generated video file will be stored in VOD. The FileId can be obtained in the event notification.</li></ul><p>Default value: Temporary</p>
    */
    @SerializedName("StorageMode")
    @Expose
    private String StorageMode;

    /**
    * <p>Output file name, up to 64 characters. If not specified, the system will generate a file name.</p>
    */
    @SerializedName("MediaName")
    @Expose
    private String MediaName;

    /**
    * <p>Category ID for media category management. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.</p><li>Default value: 0, which indicates Other.</li>
    */
    @SerializedName("ClassId")
    @Expose
    private Long ClassId;

    /**
    * <p>Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in ISO 8601 format. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * <p>Specifies the aspect ratio of the generated image. The input format is W:H.<br>This field is valid in the following scenarios:</p><ul><li>Product image generation. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 16:9, 9:16, and 21:9.</li><li>AI image expansion. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 9:16, 16:9, and 21:9. This parameter can be used together with ImageWidth and ImageHeight. The rules are as follows: <ol><li>If only AspectRatio is specified, adaptive adjustment is performed based on the input image.</li><li>If AspectRatio and ImageWidth are specified, ImageHeight is calculated from the two, and vice versa.</li><li>If AspectRatio, ImageWidth, and ImageHeight are all specified, ImageWidth and ImageHeight take precedence.</li></ol></li></ul>
    */
    @SerializedName("AspectRatio")
    @Expose
    private String AspectRatio;

    /**
    * <p>Output image encoding format parameter.</p>
    */
    @SerializedName("EncodeConfig")
    @Expose
    private ImageSceneAigcEncodeConfig EncodeConfig;

    /**
    * <p>Output image width. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
    */
    @SerializedName("ImageWidth")
    @Expose
    private Long ImageWidth;

    /**
    * <p>Output image height. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
    */
    @SerializedName("ImageHeight")
    @Expose
    private Long ImageHeight;

    /**
    * <p>Output resolution. This field is valid only for the <code>ai_try_on</code> scenario. Valid values: 1K, 2K, and 4K.</p>
    */
    @SerializedName("Resolution")
    @Expose
    private String Resolution;

    /**
     * Get <p>Storage mode</p><p>Valid values:</p><ul><li>Temporary: Temporary storage. The generated video file will not be stored in VOD. A temporary access URL valid for 7 days can be obtained in the event notification.</li><li>Permanent: Permanent storage. The generated video file will be stored in VOD. The FileId can be obtained in the event notification.</li></ul><p>Default value: Temporary</p> 
     * @return StorageMode <p>Storage mode</p><p>Valid values:</p><ul><li>Temporary: Temporary storage. The generated video file will not be stored in VOD. A temporary access URL valid for 7 days can be obtained in the event notification.</li><li>Permanent: Permanent storage. The generated video file will be stored in VOD. The FileId can be obtained in the event notification.</li></ul><p>Default value: Temporary</p>
     */
    public String getStorageMode() {
        return this.StorageMode;
    }

    /**
     * Set <p>Storage mode</p><p>Valid values:</p><ul><li>Temporary: Temporary storage. The generated video file will not be stored in VOD. A temporary access URL valid for 7 days can be obtained in the event notification.</li><li>Permanent: Permanent storage. The generated video file will be stored in VOD. The FileId can be obtained in the event notification.</li></ul><p>Default value: Temporary</p>
     * @param StorageMode <p>Storage mode</p><p>Valid values:</p><ul><li>Temporary: Temporary storage. The generated video file will not be stored in VOD. A temporary access URL valid for 7 days can be obtained in the event notification.</li><li>Permanent: Permanent storage. The generated video file will be stored in VOD. The FileId can be obtained in the event notification.</li></ul><p>Default value: Temporary</p>
     */
    public void setStorageMode(String StorageMode) {
        this.StorageMode = StorageMode;
    }

    /**
     * Get <p>Output file name, up to 64 characters. If not specified, the system will generate a file name.</p> 
     * @return MediaName <p>Output file name, up to 64 characters. If not specified, the system will generate a file name.</p>
     */
    public String getMediaName() {
        return this.MediaName;
    }

    /**
     * Set <p>Output file name, up to 64 characters. If not specified, the system will generate a file name.</p>
     * @param MediaName <p>Output file name, up to 64 characters. If not specified, the system will generate a file name.</p>
     */
    public void setMediaName(String MediaName) {
        this.MediaName = MediaName;
    }

    /**
     * Get <p>Category ID for media category management. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.</p><li>Default value: 0, which indicates Other.</li> 
     * @return ClassId <p>Category ID for media category management. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.</p><li>Default value: 0, which indicates Other.</li>
     */
    public Long getClassId() {
        return this.ClassId;
    }

    /**
     * Set <p>Category ID for media category management. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.</p><li>Default value: 0, which indicates Other.</li>
     * @param ClassId <p>Category ID for media category management. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API.</p><li>Default value: 0, which indicates Other.</li>
     */
    public void setClassId(Long ClassId) {
        this.ClassId = ClassId;
    }

    /**
     * Get <p>Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in ISO 8601 format. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p> 
     * @return ExpireTime <p>Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in ISO 8601 format. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in ISO 8601 format. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p>
     * @param ExpireTime <p>Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in ISO 8601 format. For details, see <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO Date Format</a>.</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get <p>Specifies the aspect ratio of the generated image. The input format is W:H.<br>This field is valid in the following scenarios:</p><ul><li>Product image generation. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 16:9, 9:16, and 21:9.</li><li>AI image expansion. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 9:16, 16:9, and 21:9. This parameter can be used together with ImageWidth and ImageHeight. The rules are as follows: <ol><li>If only AspectRatio is specified, adaptive adjustment is performed based on the input image.</li><li>If AspectRatio and ImageWidth are specified, ImageHeight is calculated from the two, and vice versa.</li><li>If AspectRatio, ImageWidth, and ImageHeight are all specified, ImageWidth and ImageHeight take precedence.</li></ol></li></ul> 
     * @return AspectRatio <p>Specifies the aspect ratio of the generated image. The input format is W:H.<br>This field is valid in the following scenarios:</p><ul><li>Product image generation. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 16:9, 9:16, and 21:9.</li><li>AI image expansion. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 9:16, 16:9, and 21:9. This parameter can be used together with ImageWidth and ImageHeight. The rules are as follows: <ol><li>If only AspectRatio is specified, adaptive adjustment is performed based on the input image.</li><li>If AspectRatio and ImageWidth are specified, ImageHeight is calculated from the two, and vice versa.</li><li>If AspectRatio, ImageWidth, and ImageHeight are all specified, ImageWidth and ImageHeight take precedence.</li></ol></li></ul>
     */
    public String getAspectRatio() {
        return this.AspectRatio;
    }

    /**
     * Set <p>Specifies the aspect ratio of the generated image. The input format is W:H.<br>This field is valid in the following scenarios:</p><ul><li>Product image generation. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 16:9, 9:16, and 21:9.</li><li>AI image expansion. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 9:16, 16:9, and 21:9. This parameter can be used together with ImageWidth and ImageHeight. The rules are as follows: <ol><li>If only AspectRatio is specified, adaptive adjustment is performed based on the input image.</li><li>If AspectRatio and ImageWidth are specified, ImageHeight is calculated from the two, and vice versa.</li><li>If AspectRatio, ImageWidth, and ImageHeight are all specified, ImageWidth and ImageHeight take precedence.</li></ol></li></ul>
     * @param AspectRatio <p>Specifies the aspect ratio of the generated image. The input format is W:H.<br>This field is valid in the following scenarios:</p><ul><li>Product image generation. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 16:9, 9:16, and 21:9.</li><li>AI image expansion. Valid values: 1:1, 3:2, 2:3, 3:4, 4:3, 4:5, 5:4, 9:16, 16:9, and 21:9. This parameter can be used together with ImageWidth and ImageHeight. The rules are as follows: <ol><li>If only AspectRatio is specified, adaptive adjustment is performed based on the input image.</li><li>If AspectRatio and ImageWidth are specified, ImageHeight is calculated from the two, and vice versa.</li><li>If AspectRatio, ImageWidth, and ImageHeight are all specified, ImageWidth and ImageHeight take precedence.</li></ol></li></ul>
     */
    public void setAspectRatio(String AspectRatio) {
        this.AspectRatio = AspectRatio;
    }

    /**
     * Get <p>Output image encoding format parameter.</p> 
     * @return EncodeConfig <p>Output image encoding format parameter.</p>
     */
    public ImageSceneAigcEncodeConfig getEncodeConfig() {
        return this.EncodeConfig;
    }

    /**
     * Set <p>Output image encoding format parameter.</p>
     * @param EncodeConfig <p>Output image encoding format parameter.</p>
     */
    public void setEncodeConfig(ImageSceneAigcEncodeConfig EncodeConfig) {
        this.EncodeConfig = EncodeConfig;
    }

    /**
     * Get <p>Output image width. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p> 
     * @return ImageWidth <p>Output image width. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
     */
    public Long getImageWidth() {
        return this.ImageWidth;
    }

    /**
     * Set <p>Output image width. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
     * @param ImageWidth <p>Output image width. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
     */
    public void setImageWidth(Long ImageWidth) {
        this.ImageWidth = ImageWidth;
    }

    /**
     * Get <p>Output image height. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p> 
     * @return ImageHeight <p>Output image height. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
     */
    public Long getImageHeight() {
        return this.ImageHeight;
    }

    /**
     * Set <p>Output image height. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
     * @param ImageHeight <p>Output image height. <strong>This field is valid only for <code>outpainting (AI image expansion)</code> and <code>ai_try_on (AI outfit change)</code> scenarios</strong>.</p>
     */
    public void setImageHeight(Long ImageHeight) {
        this.ImageHeight = ImageHeight;
    }

    /**
     * Get <p>Output resolution. This field is valid only for the <code>ai_try_on</code> scenario. Valid values: 1K, 2K, and 4K.</p> 
     * @return Resolution <p>Output resolution. This field is valid only for the <code>ai_try_on</code> scenario. Valid values: 1K, 2K, and 4K.</p>
     */
    public String getResolution() {
        return this.Resolution;
    }

    /**
     * Set <p>Output resolution. This field is valid only for the <code>ai_try_on</code> scenario. Valid values: 1K, 2K, and 4K.</p>
     * @param Resolution <p>Output resolution. This field is valid only for the <code>ai_try_on</code> scenario. Valid values: 1K, 2K, and 4K.</p>
     */
    public void setResolution(String Resolution) {
        this.Resolution = Resolution;
    }

    public SceneAigcImageOutputConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SceneAigcImageOutputConfig(SceneAigcImageOutputConfig source) {
        if (source.StorageMode != null) {
            this.StorageMode = new String(source.StorageMode);
        }
        if (source.MediaName != null) {
            this.MediaName = new String(source.MediaName);
        }
        if (source.ClassId != null) {
            this.ClassId = new Long(source.ClassId);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.AspectRatio != null) {
            this.AspectRatio = new String(source.AspectRatio);
        }
        if (source.EncodeConfig != null) {
            this.EncodeConfig = new ImageSceneAigcEncodeConfig(source.EncodeConfig);
        }
        if (source.ImageWidth != null) {
            this.ImageWidth = new Long(source.ImageWidth);
        }
        if (source.ImageHeight != null) {
            this.ImageHeight = new Long(source.ImageHeight);
        }
        if (source.Resolution != null) {
            this.Resolution = new String(source.Resolution);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StorageMode", this.StorageMode);
        this.setParamSimple(map, prefix + "MediaName", this.MediaName);
        this.setParamSimple(map, prefix + "ClassId", this.ClassId);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "AspectRatio", this.AspectRatio);
        this.setParamObj(map, prefix + "EncodeConfig.", this.EncodeConfig);
        this.setParamSimple(map, prefix + "ImageWidth", this.ImageWidth);
        this.setParamSimple(map, prefix + "ImageHeight", this.ImageHeight);
        this.setParamSimple(map, prefix + "Resolution", this.Resolution);

    }
}

