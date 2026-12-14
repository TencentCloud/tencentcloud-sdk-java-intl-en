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

public class SceneAigcVideoOutputConfig extends AbstractModel {

    /**
    * Storage mode. Valid values: <li>Permanent: Permanent storage. The generated image files will be stored in VOD, and the FileId can be obtained in the event notification.</li> <li>Temporary: Temporary storage. The generated image files will not be stored in VOD, and the temporary access URL can be obtained in the event notification.</li>
Default value: Temporary
    */
    @SerializedName("StorageMode")
    @Expose
    private String StorageMode;

    /**
    * Output file name, up to 64 characters. By default, the system generates the file name.
    */
    @SerializedName("MediaName")
    @Expose
    private String MediaName;

    /**
    * Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, which indicates other categories.</li>
    */
    @SerializedName("ClassId")
    @Expose
    private Long ClassId;

    /**
    * Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * Specifies the aspect ratio of the generated video. The input format is W:H. This parameter is only valid for the product image generation scenario. Valid values: 16:9 and 9:16.
    */
    @SerializedName("AspectRatio")
    @Expose
    private String AspectRatio;

    /**
    * Duration of the generated video. Valid values: 4, 6, and 8 seconds.
    */
    @SerializedName("Duration")
    @Expose
    private Float Duration;

    /**
    * <p>Resolution. This parameter is only valid for character scenarios. Valid values:</p><ul><li>When Model is character_scene_standard, 480P, 720P, 1080P, and 4K are supported.</li><li>When Model is character_scene_mini, 480P and 720P are supported.</li><li>When Model is character_scene_fast, 720P is supported.</li></ul>
    */
    @SerializedName("Resolution")
    @Expose
    private String Resolution;

    /**
     * Get Storage mode. Valid values: <li>Permanent: Permanent storage. The generated image files will be stored in VOD, and the FileId can be obtained in the event notification.</li> <li>Temporary: Temporary storage. The generated image files will not be stored in VOD, and the temporary access URL can be obtained in the event notification.</li>
Default value: Temporary 
     * @return StorageMode Storage mode. Valid values: <li>Permanent: Permanent storage. The generated image files will be stored in VOD, and the FileId can be obtained in the event notification.</li> <li>Temporary: Temporary storage. The generated image files will not be stored in VOD, and the temporary access URL can be obtained in the event notification.</li>
Default value: Temporary
     */
    public String getStorageMode() {
        return this.StorageMode;
    }

    /**
     * Set Storage mode. Valid values: <li>Permanent: Permanent storage. The generated image files will be stored in VOD, and the FileId can be obtained in the event notification.</li> <li>Temporary: Temporary storage. The generated image files will not be stored in VOD, and the temporary access URL can be obtained in the event notification.</li>
Default value: Temporary
     * @param StorageMode Storage mode. Valid values: <li>Permanent: Permanent storage. The generated image files will be stored in VOD, and the FileId can be obtained in the event notification.</li> <li>Temporary: Temporary storage. The generated image files will not be stored in VOD, and the temporary access URL can be obtained in the event notification.</li>
Default value: Temporary
     */
    public void setStorageMode(String StorageMode) {
        this.StorageMode = StorageMode;
    }

    /**
     * Get Output file name, up to 64 characters. By default, the system generates the file name. 
     * @return MediaName Output file name, up to 64 characters. By default, the system generates the file name.
     */
    public String getMediaName() {
        return this.MediaName;
    }

    /**
     * Set Output file name, up to 64 characters. By default, the system generates the file name.
     * @param MediaName Output file name, up to 64 characters. By default, the system generates the file name.
     */
    public void setMediaName(String MediaName) {
        this.MediaName = MediaName;
    }

    /**
     * Get Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, which indicates other categories.</li> 
     * @return ClassId Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, which indicates other categories.</li>
     */
    public Long getClassId() {
        return this.ClassId;
    }

    /**
     * Set Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, which indicates other categories.</li>
     * @param ClassId Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, which indicates other categories.</li>
     */
    public void setClassId(Long ClassId) {
        this.ClassId = ClassId;
    }

    /**
     * Get Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I). 
     * @return ExpireTime Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     * @param ExpireTime Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The format follows the ISO 8601 standard. For details, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get Specifies the aspect ratio of the generated video. The input format is W:H. This parameter is only valid for the product image generation scenario. Valid values: 16:9 and 9:16. 
     * @return AspectRatio Specifies the aspect ratio of the generated video. The input format is W:H. This parameter is only valid for the product image generation scenario. Valid values: 16:9 and 9:16.
     */
    public String getAspectRatio() {
        return this.AspectRatio;
    }

    /**
     * Set Specifies the aspect ratio of the generated video. The input format is W:H. This parameter is only valid for the product image generation scenario. Valid values: 16:9 and 9:16.
     * @param AspectRatio Specifies the aspect ratio of the generated video. The input format is W:H. This parameter is only valid for the product image generation scenario. Valid values: 16:9 and 9:16.
     */
    public void setAspectRatio(String AspectRatio) {
        this.AspectRatio = AspectRatio;
    }

    /**
     * Get Duration of the generated video. Valid values: 4, 6, and 8 seconds. 
     * @return Duration Duration of the generated video. Valid values: 4, 6, and 8 seconds.
     */
    public Float getDuration() {
        return this.Duration;
    }

    /**
     * Set Duration of the generated video. Valid values: 4, 6, and 8 seconds.
     * @param Duration Duration of the generated video. Valid values: 4, 6, and 8 seconds.
     */
    public void setDuration(Float Duration) {
        this.Duration = Duration;
    }

    /**
     * Get <p>Resolution. This parameter is only valid for character scenarios. Valid values:</p><ul><li>When Model is character_scene_standard, 480P, 720P, 1080P, and 4K are supported.</li><li>When Model is character_scene_mini, 480P and 720P are supported.</li><li>When Model is character_scene_fast, 720P is supported.</li></ul> 
     * @return Resolution <p>Resolution. This parameter is only valid for character scenarios. Valid values:</p><ul><li>When Model is character_scene_standard, 480P, 720P, 1080P, and 4K are supported.</li><li>When Model is character_scene_mini, 480P and 720P are supported.</li><li>When Model is character_scene_fast, 720P is supported.</li></ul>
     */
    public String getResolution() {
        return this.Resolution;
    }

    /**
     * Set <p>Resolution. This parameter is only valid for character scenarios. Valid values:</p><ul><li>When Model is character_scene_standard, 480P, 720P, 1080P, and 4K are supported.</li><li>When Model is character_scene_mini, 480P and 720P are supported.</li><li>When Model is character_scene_fast, 720P is supported.</li></ul>
     * @param Resolution <p>Resolution. This parameter is only valid for character scenarios. Valid values:</p><ul><li>When Model is character_scene_standard, 480P, 720P, 1080P, and 4K are supported.</li><li>When Model is character_scene_mini, 480P and 720P are supported.</li><li>When Model is character_scene_fast, 720P is supported.</li></ul>
     */
    public void setResolution(String Resolution) {
        this.Resolution = Resolution;
    }

    public SceneAigcVideoOutputConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SceneAigcVideoOutputConfig(SceneAigcVideoOutputConfig source) {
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
        if (source.Duration != null) {
            this.Duration = new Float(source.Duration);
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
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamSimple(map, prefix + "Resolution", this.Resolution);

    }
}

