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

public class MediaMetaData extends AbstractModel {

    /**
    * Size of the uploaded media file (for HLS videos, the size is the sum of the m3u8 and ts file sizes), in bytes.
    */
    @SerializedName("Size")
    @Expose
    private Long Size;

    /**
    * Container type, such as m4a and mp4.
    */
    @SerializedName("Container")
    @Expose
    private String Container;

    /**
    * Sum of the average video bitrate and average audio bitrate, in bps.
    */
    @SerializedName("Bitrate")
    @Expose
    private Long Bitrate;

    /**
    * Maximum video height, in px.
    */
    @SerializedName("Height")
    @Expose
    private Long Height;

    /**
    * Maximum video width, in px.
    */
    @SerializedName("Width")
    @Expose
    private Long Width;

    /**
    * Video duration, in seconds.
    */
    @SerializedName("Duration")
    @Expose
    private Float Duration;

    /**
    * Angle selected when shooting the video, in degrees.
    */
    @SerializedName("Rotate")
    @Expose
    private Long Rotate;

    /**
    * Video stream information.
    */
    @SerializedName("VideoStreamSet")
    @Expose
    private MediaVideoStreamItem [] VideoStreamSet;

    /**
    * Audio stream information.
    */
    @SerializedName("AudioStreamSet")
    @Expose
    private MediaAudioStreamItem [] AudioStreamSet;

    /**
    * Video duration, in seconds.
    */
    @SerializedName("VideoDuration")
    @Expose
    private Float VideoDuration;

    /**
    * Audio duration, in seconds.
    */
    @SerializedName("AudioDuration")
    @Expose
    private Float AudioDuration;

    /**
    * Md5 value of the media file.
<li><font color=red>Note</font>: To get the Md5 value of a media file, call the DescribeFileAttributes API after the task is completed.</li>
    */
    @SerializedName("Md5")
    @Expose
    private String Md5;

    /**
     * Get Size of the uploaded media file (for HLS videos, the size is the sum of the m3u8 and ts file sizes), in bytes. 
     * @return Size Size of the uploaded media file (for HLS videos, the size is the sum of the m3u8 and ts file sizes), in bytes.
     */
    public Long getSize() {
        return this.Size;
    }

    /**
     * Set Size of the uploaded media file (for HLS videos, the size is the sum of the m3u8 and ts file sizes), in bytes.
     * @param Size Size of the uploaded media file (for HLS videos, the size is the sum of the m3u8 and ts file sizes), in bytes.
     */
    public void setSize(Long Size) {
        this.Size = Size;
    }

    /**
     * Get Container type, such as m4a and mp4. 
     * @return Container Container type, such as m4a and mp4.
     */
    public String getContainer() {
        return this.Container;
    }

    /**
     * Set Container type, such as m4a and mp4.
     * @param Container Container type, such as m4a and mp4.
     */
    public void setContainer(String Container) {
        this.Container = Container;
    }

    /**
     * Get Sum of the average video bitrate and average audio bitrate, in bps. 
     * @return Bitrate Sum of the average video bitrate and average audio bitrate, in bps.
     */
    public Long getBitrate() {
        return this.Bitrate;
    }

    /**
     * Set Sum of the average video bitrate and average audio bitrate, in bps.
     * @param Bitrate Sum of the average video bitrate and average audio bitrate, in bps.
     */
    public void setBitrate(Long Bitrate) {
        this.Bitrate = Bitrate;
    }

    /**
     * Get Maximum video height, in px. 
     * @return Height Maximum video height, in px.
     */
    public Long getHeight() {
        return this.Height;
    }

    /**
     * Set Maximum video height, in px.
     * @param Height Maximum video height, in px.
     */
    public void setHeight(Long Height) {
        this.Height = Height;
    }

    /**
     * Get Maximum video width, in px. 
     * @return Width Maximum video width, in px.
     */
    public Long getWidth() {
        return this.Width;
    }

    /**
     * Set Maximum video width, in px.
     * @param Width Maximum video width, in px.
     */
    public void setWidth(Long Width) {
        this.Width = Width;
    }

    /**
     * Get Video duration, in seconds. 
     * @return Duration Video duration, in seconds.
     */
    public Float getDuration() {
        return this.Duration;
    }

    /**
     * Set Video duration, in seconds.
     * @param Duration Video duration, in seconds.
     */
    public void setDuration(Float Duration) {
        this.Duration = Duration;
    }

    /**
     * Get Angle selected when shooting the video, in degrees. 
     * @return Rotate Angle selected when shooting the video, in degrees.
     */
    public Long getRotate() {
        return this.Rotate;
    }

    /**
     * Set Angle selected when shooting the video, in degrees.
     * @param Rotate Angle selected when shooting the video, in degrees.
     */
    public void setRotate(Long Rotate) {
        this.Rotate = Rotate;
    }

    /**
     * Get Video stream information. 
     * @return VideoStreamSet Video stream information.
     */
    public MediaVideoStreamItem [] getVideoStreamSet() {
        return this.VideoStreamSet;
    }

    /**
     * Set Video stream information.
     * @param VideoStreamSet Video stream information.
     */
    public void setVideoStreamSet(MediaVideoStreamItem [] VideoStreamSet) {
        this.VideoStreamSet = VideoStreamSet;
    }

    /**
     * Get Audio stream information. 
     * @return AudioStreamSet Audio stream information.
     */
    public MediaAudioStreamItem [] getAudioStreamSet() {
        return this.AudioStreamSet;
    }

    /**
     * Set Audio stream information.
     * @param AudioStreamSet Audio stream information.
     */
    public void setAudioStreamSet(MediaAudioStreamItem [] AudioStreamSet) {
        this.AudioStreamSet = AudioStreamSet;
    }

    /**
     * Get Video duration, in seconds. 
     * @return VideoDuration Video duration, in seconds.
     */
    public Float getVideoDuration() {
        return this.VideoDuration;
    }

    /**
     * Set Video duration, in seconds.
     * @param VideoDuration Video duration, in seconds.
     */
    public void setVideoDuration(Float VideoDuration) {
        this.VideoDuration = VideoDuration;
    }

    /**
     * Get Audio duration, in seconds. 
     * @return AudioDuration Audio duration, in seconds.
     */
    public Float getAudioDuration() {
        return this.AudioDuration;
    }

    /**
     * Set Audio duration, in seconds.
     * @param AudioDuration Audio duration, in seconds.
     */
    public void setAudioDuration(Float AudioDuration) {
        this.AudioDuration = AudioDuration;
    }

    /**
     * Get Md5 value of the media file.
<li><font color=red>Note</font>: To get the Md5 value of a media file, call the DescribeFileAttributes API after the task is completed.</li> 
     * @return Md5 Md5 value of the media file.
<li><font color=red>Note</font>: To get the Md5 value of a media file, call the DescribeFileAttributes API after the task is completed.</li>
     */
    public String getMd5() {
        return this.Md5;
    }

    /**
     * Set Md5 value of the media file.
<li><font color=red>Note</font>: To get the Md5 value of a media file, call the DescribeFileAttributes API after the task is completed.</li>
     * @param Md5 Md5 value of the media file.
<li><font color=red>Note</font>: To get the Md5 value of a media file, call the DescribeFileAttributes API after the task is completed.</li>
     */
    public void setMd5(String Md5) {
        this.Md5 = Md5;
    }

    public MediaMetaData() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MediaMetaData(MediaMetaData source) {
        if (source.Size != null) {
            this.Size = new Long(source.Size);
        }
        if (source.Container != null) {
            this.Container = new String(source.Container);
        }
        if (source.Bitrate != null) {
            this.Bitrate = new Long(source.Bitrate);
        }
        if (source.Height != null) {
            this.Height = new Long(source.Height);
        }
        if (source.Width != null) {
            this.Width = new Long(source.Width);
        }
        if (source.Duration != null) {
            this.Duration = new Float(source.Duration);
        }
        if (source.Rotate != null) {
            this.Rotate = new Long(source.Rotate);
        }
        if (source.VideoStreamSet != null) {
            this.VideoStreamSet = new MediaVideoStreamItem[source.VideoStreamSet.length];
            for (int i = 0; i < source.VideoStreamSet.length; i++) {
                this.VideoStreamSet[i] = new MediaVideoStreamItem(source.VideoStreamSet[i]);
            }
        }
        if (source.AudioStreamSet != null) {
            this.AudioStreamSet = new MediaAudioStreamItem[source.AudioStreamSet.length];
            for (int i = 0; i < source.AudioStreamSet.length; i++) {
                this.AudioStreamSet[i] = new MediaAudioStreamItem(source.AudioStreamSet[i]);
            }
        }
        if (source.VideoDuration != null) {
            this.VideoDuration = new Float(source.VideoDuration);
        }
        if (source.AudioDuration != null) {
            this.AudioDuration = new Float(source.AudioDuration);
        }
        if (source.Md5 != null) {
            this.Md5 = new String(source.Md5);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Size", this.Size);
        this.setParamSimple(map, prefix + "Container", this.Container);
        this.setParamSimple(map, prefix + "Bitrate", this.Bitrate);
        this.setParamSimple(map, prefix + "Height", this.Height);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamSimple(map, prefix + "Rotate", this.Rotate);
        this.setParamArrayObj(map, prefix + "VideoStreamSet.", this.VideoStreamSet);
        this.setParamArrayObj(map, prefix + "AudioStreamSet.", this.AudioStreamSet);
        this.setParamSimple(map, prefix + "VideoDuration", this.VideoDuration);
        this.setParamSimple(map, prefix + "AudioDuration", this.AudioDuration);
        this.setParamSimple(map, prefix + "Md5", this.Md5);

    }
}

