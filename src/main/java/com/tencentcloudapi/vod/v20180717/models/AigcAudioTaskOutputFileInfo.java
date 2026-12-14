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

public class AigcAudioTaskOutputFileInfo extends AbstractModel {

    /**
    * <p>Storage mode. Valid values: <li>Permanent: Permanent storage;</li> <li>Temporary: Temporary storage;</li><br>Default value: Temporary</p>
    */
    @SerializedName("StorageMode")
    @Expose
    private String StorageMode;

    /**
    * <p>Output file name, up to 64 characters. If not specified, the system generates a file name. This parameter is valid only when StorageMode is Permanent.</p>
    */
    @SerializedName("MediaName")
    @Expose
    private String MediaName;

    /**
    * <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API. This parameter is valid only when StorageMode is Permanent.</p>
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
    * <p>File type, such as mp4 and flv.</p>
    */
    @SerializedName("FileType")
    @Expose
    private String FileType;

    /**
    * <p>Playback URL of the media file.</p>
    */
    @SerializedName("FileUrl")
    @Expose
    private String FileUrl;

    /**
    * <p>Media file ID. This parameter is valid only when StorageMode is Permanent.</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>Metadata of the output audio.</p>
    */
    @SerializedName("MetaData")
    @Expose
    private MediaMetaData MetaData;

    /**
    * <p>Duration</p><p>Unit: Seconds</p>
    */
    @SerializedName("Duration")
    @Expose
    private Float Duration;

    /**
     * Get <p>Storage mode. Valid values: <li>Permanent: Permanent storage;</li> <li>Temporary: Temporary storage;</li><br>Default value: Temporary</p> 
     * @return StorageMode <p>Storage mode. Valid values: <li>Permanent: Permanent storage;</li> <li>Temporary: Temporary storage;</li><br>Default value: Temporary</p>
     */
    public String getStorageMode() {
        return this.StorageMode;
    }

    /**
     * Set <p>Storage mode. Valid values: <li>Permanent: Permanent storage;</li> <li>Temporary: Temporary storage;</li><br>Default value: Temporary</p>
     * @param StorageMode <p>Storage mode. Valid values: <li>Permanent: Permanent storage;</li> <li>Temporary: Temporary storage;</li><br>Default value: Temporary</p>
     */
    public void setStorageMode(String StorageMode) {
        this.StorageMode = StorageMode;
    }

    /**
     * Get <p>Output file name, up to 64 characters. If not specified, the system generates a file name. This parameter is valid only when StorageMode is Permanent.</p> 
     * @return MediaName <p>Output file name, up to 64 characters. If not specified, the system generates a file name. This parameter is valid only when StorageMode is Permanent.</p>
     */
    public String getMediaName() {
        return this.MediaName;
    }

    /**
     * Set <p>Output file name, up to 64 characters. If not specified, the system generates a file name. This parameter is valid only when StorageMode is Permanent.</p>
     * @param MediaName <p>Output file name, up to 64 characters. If not specified, the system generates a file name. This parameter is valid only when StorageMode is Permanent.</p>
     */
    public void setMediaName(String MediaName) {
        this.MediaName = MediaName;
    }

    /**
     * Get <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API. This parameter is valid only when StorageMode is Permanent.</p> 
     * @return ClassId <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API. This parameter is valid only when StorageMode is Permanent.</p>
     */
    public Long getClassId() {
        return this.ClassId;
    }

    /**
     * Set <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API. This parameter is valid only when StorageMode is Permanent.</p>
     * @param ClassId <p>Category ID, used for category management of media. You can create a category and obtain the category ID through the <a href="https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1">Create Category</a> API. This parameter is valid only when StorageMode is Permanent.</p>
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
     * Get <p>File type, such as mp4 and flv.</p> 
     * @return FileType <p>File type, such as mp4 and flv.</p>
     */
    public String getFileType() {
        return this.FileType;
    }

    /**
     * Set <p>File type, such as mp4 and flv.</p>
     * @param FileType <p>File type, such as mp4 and flv.</p>
     */
    public void setFileType(String FileType) {
        this.FileType = FileType;
    }

    /**
     * Get <p>Playback URL of the media file.</p> 
     * @return FileUrl <p>Playback URL of the media file.</p>
     */
    public String getFileUrl() {
        return this.FileUrl;
    }

    /**
     * Set <p>Playback URL of the media file.</p>
     * @param FileUrl <p>Playback URL of the media file.</p>
     */
    public void setFileUrl(String FileUrl) {
        this.FileUrl = FileUrl;
    }

    /**
     * Get <p>Media file ID. This parameter is valid only when StorageMode is Permanent.</p> 
     * @return FileId <p>Media file ID. This parameter is valid only when StorageMode is Permanent.</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>Media file ID. This parameter is valid only when StorageMode is Permanent.</p>
     * @param FileId <p>Media file ID. This parameter is valid only when StorageMode is Permanent.</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>Metadata of the output audio.</p> 
     * @return MetaData <p>Metadata of the output audio.</p>
     */
    public MediaMetaData getMetaData() {
        return this.MetaData;
    }

    /**
     * Set <p>Metadata of the output audio.</p>
     * @param MetaData <p>Metadata of the output audio.</p>
     */
    public void setMetaData(MediaMetaData MetaData) {
        this.MetaData = MetaData;
    }

    /**
     * Get <p>Duration</p><p>Unit: Seconds</p> 
     * @return Duration <p>Duration</p><p>Unit: Seconds</p>
     */
    public Float getDuration() {
        return this.Duration;
    }

    /**
     * Set <p>Duration</p><p>Unit: Seconds</p>
     * @param Duration <p>Duration</p><p>Unit: Seconds</p>
     */
    public void setDuration(Float Duration) {
        this.Duration = Duration;
    }

    public AigcAudioTaskOutputFileInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcAudioTaskOutputFileInfo(AigcAudioTaskOutputFileInfo source) {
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
        if (source.FileType != null) {
            this.FileType = new String(source.FileType);
        }
        if (source.FileUrl != null) {
            this.FileUrl = new String(source.FileUrl);
        }
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.MetaData != null) {
            this.MetaData = new MediaMetaData(source.MetaData);
        }
        if (source.Duration != null) {
            this.Duration = new Float(source.Duration);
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
        this.setParamSimple(map, prefix + "FileType", this.FileType);
        this.setParamSimple(map, prefix + "FileUrl", this.FileUrl);
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamObj(map, prefix + "MetaData.", this.MetaData);
        this.setParamSimple(map, prefix + "Duration", this.Duration);

    }
}

