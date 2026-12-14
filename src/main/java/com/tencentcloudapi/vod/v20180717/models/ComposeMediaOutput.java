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

public class ComposeMediaOutput extends AbstractModel {

    /**
    * File name, up to 64 characters.
    */
    @SerializedName("FileName")
    @Expose
    private String FileName;

    /**
    * Description, up to 128 characters.
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, indicating other categories.</li>
    */
    @SerializedName("ClassId")
    @Expose
    private Long ClassId;

    /**
    * Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in the ISO 8601 format. For more information, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
    */
    @SerializedName("ExpireTime")
    @Expose
    private String ExpireTime;

    /**
    * Container format. Valid values: mp4 and mp3. mp3 is a pure audio file.
    */
    @SerializedName("Container")
    @Expose
    private String Container;

    /**
    * Information about the output video.
    */
    @SerializedName("VideoStream")
    @Expose
    private OutputVideoStream VideoStream;

    /**
    * Information about the output audio.
    */
    @SerializedName("AudioStream")
    @Expose
    private OutputAudioStream AudioStream;

    /**
    * Indicates whether to remove video data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
    */
    @SerializedName("RemoveVideo")
    @Expose
    private Long RemoveVideo;

    /**
    * Indicates whether to remove audio data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
    */
    @SerializedName("RemoveAudio")
    @Expose
    private Long RemoveAudio;

    /**
     * Get File name, up to 64 characters. 
     * @return FileName File name, up to 64 characters.
     */
    public String getFileName() {
        return this.FileName;
    }

    /**
     * Set File name, up to 64 characters.
     * @param FileName File name, up to 64 characters.
     */
    public void setFileName(String FileName) {
        this.FileName = FileName;
    }

    /**
     * Get Description, up to 128 characters. 
     * @return Description Description, up to 128 characters.
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set Description, up to 128 characters.
     * @param Description Description, up to 128 characters.
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, indicating other categories.</li> 
     * @return ClassId Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, indicating other categories.</li>
     */
    public Long getClassId() {
        return this.ClassId;
    }

    /**
     * Set Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, indicating other categories.</li>
     * @param ClassId Category ID, used for category management of media. You can create a category and obtain the category ID through the [Create Category](https://www.tencentcloud.com/document/product/266/7812?from_cn_redirect=1) API.
<li>Default value: 0, indicating other categories.</li>
     */
    public void setClassId(Long ClassId) {
        this.ClassId = ClassId;
    }

    /**
     * Get Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in the ISO 8601 format. For more information, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I). 
     * @return ExpireTime Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in the ISO 8601 format. For more information, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public String getExpireTime() {
        return this.ExpireTime;
    }

    /**
     * Set Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in the ISO 8601 format. For more information, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     * @param ExpireTime Expiration time of the output file. The file will be deleted after the expiration time. By default, the file never expires. The time is in the ISO 8601 format. For more information, see [ISO Date Format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public void setExpireTime(String ExpireTime) {
        this.ExpireTime = ExpireTime;
    }

    /**
     * Get Container format. Valid values: mp4 and mp3. mp3 is a pure audio file. 
     * @return Container Container format. Valid values: mp4 and mp3. mp3 is a pure audio file.
     */
    public String getContainer() {
        return this.Container;
    }

    /**
     * Set Container format. Valid values: mp4 and mp3. mp3 is a pure audio file.
     * @param Container Container format. Valid values: mp4 and mp3. mp3 is a pure audio file.
     */
    public void setContainer(String Container) {
        this.Container = Container;
    }

    /**
     * Get Information about the output video. 
     * @return VideoStream Information about the output video.
     */
    public OutputVideoStream getVideoStream() {
        return this.VideoStream;
    }

    /**
     * Set Information about the output video.
     * @param VideoStream Information about the output video.
     */
    public void setVideoStream(OutputVideoStream VideoStream) {
        this.VideoStream = VideoStream;
    }

    /**
     * Get Information about the output audio. 
     * @return AudioStream Information about the output audio.
     */
    public OutputAudioStream getAudioStream() {
        return this.AudioStream;
    }

    /**
     * Set Information about the output audio.
     * @param AudioStream Information about the output audio.
     */
    public void setAudioStream(OutputAudioStream AudioStream) {
        this.AudioStream = AudioStream;
    }

    /**
     * Get Indicates whether to remove video data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0. 
     * @return RemoveVideo Indicates whether to remove video data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
     */
    public Long getRemoveVideo() {
        return this.RemoveVideo;
    }

    /**
     * Set Indicates whether to remove video data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
     * @param RemoveVideo Indicates whether to remove video data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
     */
    public void setRemoveVideo(Long RemoveVideo) {
        this.RemoveVideo = RemoveVideo;
    }

    /**
     * Get Indicates whether to remove audio data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0. 
     * @return RemoveAudio Indicates whether to remove audio data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
     */
    public Long getRemoveAudio() {
        return this.RemoveAudio;
    }

    /**
     * Set Indicates whether to remove audio data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
     * @param RemoveAudio Indicates whether to remove audio data. Valid values:
<li>0: Keep</li>
<li>1: Remove</li>
Default value: 0.
     */
    public void setRemoveAudio(Long RemoveAudio) {
        this.RemoveAudio = RemoveAudio;
    }

    public ComposeMediaOutput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ComposeMediaOutput(ComposeMediaOutput source) {
        if (source.FileName != null) {
            this.FileName = new String(source.FileName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.ClassId != null) {
            this.ClassId = new Long(source.ClassId);
        }
        if (source.ExpireTime != null) {
            this.ExpireTime = new String(source.ExpireTime);
        }
        if (source.Container != null) {
            this.Container = new String(source.Container);
        }
        if (source.VideoStream != null) {
            this.VideoStream = new OutputVideoStream(source.VideoStream);
        }
        if (source.AudioStream != null) {
            this.AudioStream = new OutputAudioStream(source.AudioStream);
        }
        if (source.RemoveVideo != null) {
            this.RemoveVideo = new Long(source.RemoveVideo);
        }
        if (source.RemoveAudio != null) {
            this.RemoveAudio = new Long(source.RemoveAudio);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "FileName", this.FileName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "ClassId", this.ClassId);
        this.setParamSimple(map, prefix + "ExpireTime", this.ExpireTime);
        this.setParamSimple(map, prefix + "Container", this.Container);
        this.setParamObj(map, prefix + "VideoStream.", this.VideoStream);
        this.setParamObj(map, prefix + "AudioStream.", this.AudioStream);
        this.setParamSimple(map, prefix + "RemoveVideo", this.RemoveVideo);
        this.setParamSimple(map, prefix + "RemoveAudio", this.RemoveAudio);

    }
}

