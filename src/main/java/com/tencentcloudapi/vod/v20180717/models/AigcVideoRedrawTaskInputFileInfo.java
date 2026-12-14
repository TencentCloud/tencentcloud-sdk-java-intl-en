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

public class AigcVideoRedrawTaskInputFileInfo extends AbstractModel {

    /**
    * <p>Type of the input video file. Valid values: <li>File: VOD media file;</li> <li>Url: Accessible Url;</li></p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Media file ID, which is the globally unique identifier of the file in VOD. It is assigned by the VOD backend after the upload succeeds. You can obtain this field from the <a href="https://www.tencentcloud.com/document/product/266/7830?from_cn_redirect=1">Video Upload Completion Event Notification</a> or the <a href="https://console.cloud.tencent.com/vod/media">VOD Console</a>. This parameter is valid when Type is File. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
    */
    @SerializedName("FileId")
    @Expose
    private String FileId;

    /**
    * <p>Accessible file URL. This parameter is valid when Type is Url. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
     * Get <p>Type of the input video file. Valid values: <li>File: VOD media file;</li> <li>Url: Accessible Url;</li></p> 
     * @return Type <p>Type of the input video file. Valid values: <li>File: VOD media file;</li> <li>Url: Accessible Url;</li></p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Type of the input video file. Valid values: <li>File: VOD media file;</li> <li>Url: Accessible Url;</li></p>
     * @param Type <p>Type of the input video file. Valid values: <li>File: VOD media file;</li> <li>Url: Accessible Url;</li></p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Media file ID, which is the globally unique identifier of the file in VOD. It is assigned by the VOD backend after the upload succeeds. You can obtain this field from the <a href="https://www.tencentcloud.com/document/product/266/7830?from_cn_redirect=1">Video Upload Completion Event Notification</a> or the <a href="https://console.cloud.tencent.com/vod/media">VOD Console</a>. This parameter is valid when Type is File. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p> 
     * @return FileId <p>Media file ID, which is the globally unique identifier of the file in VOD. It is assigned by the VOD backend after the upload succeeds. You can obtain this field from the <a href="https://www.tencentcloud.com/document/product/266/7830?from_cn_redirect=1">Video Upload Completion Event Notification</a> or the <a href="https://console.cloud.tencent.com/vod/media">VOD Console</a>. This parameter is valid when Type is File. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
     */
    public String getFileId() {
        return this.FileId;
    }

    /**
     * Set <p>Media file ID, which is the globally unique identifier of the file in VOD. It is assigned by the VOD backend after the upload succeeds. You can obtain this field from the <a href="https://www.tencentcloud.com/document/product/266/7830?from_cn_redirect=1">Video Upload Completion Event Notification</a> or the <a href="https://console.cloud.tencent.com/vod/media">VOD Console</a>. This parameter is valid when Type is File. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
     * @param FileId <p>Media file ID, which is the globally unique identifier of the file in VOD. It is assigned by the VOD backend after the upload succeeds. You can obtain this field from the <a href="https://www.tencentcloud.com/document/product/266/7830?from_cn_redirect=1">Video Upload Completion Event Notification</a> or the <a href="https://console.cloud.tencent.com/vod/media">VOD Console</a>. This parameter is valid when Type is File. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
     */
    public void setFileId(String FileId) {
        this.FileId = FileId;
    }

    /**
     * Get <p>Accessible file URL. This parameter is valid when Type is Url. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p> 
     * @return Url <p>Accessible file URL. This parameter is valid when Type is Url. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set <p>Accessible file URL. This parameter is valid when Type is Url. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
     * @param Url <p>Accessible file URL. This parameter is valid when Type is Url. Note: 1. Images smaller than 10 MB are recommended; 2. Valid image formats: jpeg, jpg, and png.</p>
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    public AigcVideoRedrawTaskInputFileInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcVideoRedrawTaskInputFileInfo(AigcVideoRedrawTaskInputFileInfo source) {
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.FileId != null) {
            this.FileId = new String(source.FileId);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "FileId", this.FileId);
        this.setParamSimple(map, prefix + "Url", this.Url);

    }
}

