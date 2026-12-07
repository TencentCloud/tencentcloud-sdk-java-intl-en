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

public class VideoDepthEstimationOutputConfig extends AbstractModel {

    /**
    * <p>Storage mode. Valid values: Temporary (default, the output is stored temporarily for 7 days and no FileId is returned) and Permanent (the output is written to the media asset library of the current application and a FileId is returned).</p>
    */
    @SerializedName("StorageMode")
    @Expose
    private String StorageMode;

    /**
    * <p>Name of the output media asset. This parameter takes effect only when StorageMode is Permanent. If not specified, the default value is depthVideoGenFile.</p>
    */
    @SerializedName("MediaName")
    @Expose
    private String MediaName;

    /**
    * <p>Expiration time of the output media asset, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>. This parameter takes effect only when StorageMode is Permanent. If not specified, the media asset never expires.</p>
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * <p>Whether to retain the audio of the original video. By default, the audio is not retained.</p><p>Valid values:</p><ul><li>ON: Retain the audio</li><li>OFF: Do not retain the audio</li></ul>
    */
    @SerializedName("KeepAudio")
    @Expose
    private String KeepAudio;

    /**
     * Get <p>Storage mode. Valid values: Temporary (default, the output is stored temporarily for 7 days and no FileId is returned) and Permanent (the output is written to the media asset library of the current application and a FileId is returned).</p> 
     * @return StorageMode <p>Storage mode. Valid values: Temporary (default, the output is stored temporarily for 7 days and no FileId is returned) and Permanent (the output is written to the media asset library of the current application and a FileId is returned).</p>
     */
    public String getStorageMode() {
        return this.StorageMode;
    }

    /**
     * Set <p>Storage mode. Valid values: Temporary (default, the output is stored temporarily for 7 days and no FileId is returned) and Permanent (the output is written to the media asset library of the current application and a FileId is returned).</p>
     * @param StorageMode <p>Storage mode. Valid values: Temporary (default, the output is stored temporarily for 7 days and no FileId is returned) and Permanent (the output is written to the media asset library of the current application and a FileId is returned).</p>
     */
    public void setStorageMode(String StorageMode) {
        this.StorageMode = StorageMode;
    }

    /**
     * Get <p>Name of the output media asset. This parameter takes effect only when StorageMode is Permanent. If not specified, the default value is depthVideoGenFile.</p> 
     * @return MediaName <p>Name of the output media asset. This parameter takes effect only when StorageMode is Permanent. If not specified, the default value is depthVideoGenFile.</p>
     */
    public String getMediaName() {
        return this.MediaName;
    }

    /**
     * Set <p>Name of the output media asset. This parameter takes effect only when StorageMode is Permanent. If not specified, the default value is depthVideoGenFile.</p>
     * @param MediaName <p>Name of the output media asset. This parameter takes effect only when StorageMode is Permanent. If not specified, the default value is depthVideoGenFile.</p>
     */
    public void setMediaName(String MediaName) {
        this.MediaName = MediaName;
    }

    /**
     * Get <p>Expiration time of the output media asset, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>. This parameter takes effect only when StorageMode is Permanent. If not specified, the media asset never expires.</p> 
     * @return ExpireTime <p>Expiration time of the output media asset, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>. This parameter takes effect only when StorageMode is Permanent. If not specified, the media asset never expires.</p>
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set <p>Expiration time of the output media asset, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>. This parameter takes effect only when StorageMode is Permanent. If not specified, the media asset never expires.</p>
     * @param ExpireTime <p>Expiration time of the output media asset, in <a href="https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I">ISO date format</a>. This parameter takes effect only when StorageMode is Permanent. If not specified, the media asset never expires.</p>
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get <p>Whether to retain the audio of the original video. By default, the audio is not retained.</p><p>Valid values:</p><ul><li>ON: Retain the audio</li><li>OFF: Do not retain the audio</li></ul> 
     * @return KeepAudio <p>Whether to retain the audio of the original video. By default, the audio is not retained.</p><p>Valid values:</p><ul><li>ON: Retain the audio</li><li>OFF: Do not retain the audio</li></ul>
     */
    public String getKeepAudio() {
        return this.KeepAudio;
    }

    /**
     * Set <p>Whether to retain the audio of the original video. By default, the audio is not retained.</p><p>Valid values:</p><ul><li>ON: Retain the audio</li><li>OFF: Do not retain the audio</li></ul>
     * @param KeepAudio <p>Whether to retain the audio of the original video. By default, the audio is not retained.</p><p>Valid values:</p><ul><li>ON: Retain the audio</li><li>OFF: Do not retain the audio</li></ul>
     */
    public void setKeepAudio(String KeepAudio) {
        this.KeepAudio = KeepAudio;
    }

    public VideoDepthEstimationOutputConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VideoDepthEstimationOutputConfig(VideoDepthEstimationOutputConfig source) {
        if (source.StorageMode != null) {
            this.StorageMode = new String(source.StorageMode);
        }
        if (source.MediaName != null) {
            this.MediaName = new String(source.MediaName);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.KeepAudio != null) {
            this.KeepAudio = new String(source.KeepAudio);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StorageMode", this.StorageMode);
        this.setParamSimple(map, prefix + "MediaName", this.MediaName);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "KeepAudio", this.KeepAudio);

    }
}

