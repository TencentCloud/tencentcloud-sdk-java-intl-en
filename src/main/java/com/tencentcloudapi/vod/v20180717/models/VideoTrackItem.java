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

public class VideoTrackItem extends AbstractModel {

    /**
    * Media material source of the video clip, which can be:
<li>VOD media file ID.</li>
<li>Download URL of other media files.</li>
Note: When you use the download URL of other media files as the material source and access control (such as hotlink protection) is enabled, you need to include access control parameters (such as the hotlink protection signature) in the URL.
    */
    @SerializedName("SourceMedia")
    @Expose
    private String SourceMedia;

    /**
    * Start time of the video clip in the material file, in seconds. Default value: 0.
    */
    @SerializedName("SourceMediaStartTime")
    @Expose
    private Float SourceMediaStartTime;

    /**
    * Duration of the video clip, in seconds. By default, the length of the video material itself is used, indicating that the entire material is captured. If the source file is an image, Duration must be greater than 0.
    */
    @SerializedName("Duration")
    @Expose
    private Float Duration;

    /**
    * Target duration of the video clip, in seconds.
<li>When TargetDuration is not specified or is set to 0, the target duration is the same as Duration.</li>
<li>When TargetDuration is set to a value greater than 0, the video clip will be sped up or slowed down so that the duration of the output clip equals TargetDuration.</li>
    */
    @SerializedName("TargetDuration")
    @Expose
    private Float TargetDuration;

    /**
    * Video origin position. Valid values:
<li>Center: The coordinate origin is the center position, such as the center of the canvas.</li>
Default value: Center.
    */
    @SerializedName("CoordinateOrigin")
    @Expose
    private String CoordinateOrigin;

    /**
    * Horizontal distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that XPos of the video clip is at the specified percentage of the canvas width. For example, 10% means XPos is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of XPos of the video clip is pixel. For example, 100px means XPos is 100 pixels.</li>
Default value: 0px.
    */
    @SerializedName("XPos")
    @Expose
    private String XPos;

    /**
    * Vertical distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that YPos of the video clip is at the specified percentage of the canvas height. For example, 10% means YPos is 10% of the canvas height.</li>
<li>When the string ends with px, it indicates that the unit of YPos of the video clip is pixel. For example, 100px means YPos is 100 pixels.</li>
Default value: 0px.
    */
    @SerializedName("YPos")
    @Expose
    private String YPos;

    /**
    * Width of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Width of the video clip is a percentage of the canvas width. For example, 10% means Width is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of Width of the video clip is pixel. For example, 100px means Width is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
    */
    @SerializedName("Width")
    @Expose
    private String Width;

    /**
    * Height of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Height of the video clip is a percentage of the canvas height. For example, 10% means Height is 10% of the canvas height;
</li><li>When the string ends with px, it indicates that the unit of Height of the video clip is pixel. For example, 100px means Height is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
    */
    @SerializedName("Height")
    @Expose
    private String Height;

    /**
    * Performs operations on the audio, such as muting.
    */
    @SerializedName("AudioOperations")
    @Expose
    private AudioTransform [] AudioOperations;

    /**
    * Performs operations on the image, such as image rotation.
    */
    @SerializedName("ImageOperations")
    @Expose
    private ImageTransform [] ImageOperations;

    /**
     * Get Media material source of the video clip, which can be:
<li>VOD media file ID.</li>
<li>Download URL of other media files.</li>
Note: When you use the download URL of other media files as the material source and access control (such as hotlink protection) is enabled, you need to include access control parameters (such as the hotlink protection signature) in the URL. 
     * @return SourceMedia Media material source of the video clip, which can be:
<li>VOD media file ID.</li>
<li>Download URL of other media files.</li>
Note: When you use the download URL of other media files as the material source and access control (such as hotlink protection) is enabled, you need to include access control parameters (such as the hotlink protection signature) in the URL.
     */
    public String getSourceMedia() {
        return this.SourceMedia;
    }

    /**
     * Set Media material source of the video clip, which can be:
<li>VOD media file ID.</li>
<li>Download URL of other media files.</li>
Note: When you use the download URL of other media files as the material source and access control (such as hotlink protection) is enabled, you need to include access control parameters (such as the hotlink protection signature) in the URL.
     * @param SourceMedia Media material source of the video clip, which can be:
<li>VOD media file ID.</li>
<li>Download URL of other media files.</li>
Note: When you use the download URL of other media files as the material source and access control (such as hotlink protection) is enabled, you need to include access control parameters (such as the hotlink protection signature) in the URL.
     */
    public void setSourceMedia(String SourceMedia) {
        this.SourceMedia = SourceMedia;
    }

    /**
     * Get Start time of the video clip in the material file, in seconds. Default value: 0. 
     * @return SourceMediaStartTime Start time of the video clip in the material file, in seconds. Default value: 0.
     */
    public Float getSourceMediaStartTime() {
        return this.SourceMediaStartTime;
    }

    /**
     * Set Start time of the video clip in the material file, in seconds. Default value: 0.
     * @param SourceMediaStartTime Start time of the video clip in the material file, in seconds. Default value: 0.
     */
    public void setSourceMediaStartTime(Float SourceMediaStartTime) {
        this.SourceMediaStartTime = SourceMediaStartTime;
    }

    /**
     * Get Duration of the video clip, in seconds. By default, the length of the video material itself is used, indicating that the entire material is captured. If the source file is an image, Duration must be greater than 0. 
     * @return Duration Duration of the video clip, in seconds. By default, the length of the video material itself is used, indicating that the entire material is captured. If the source file is an image, Duration must be greater than 0.
     */
    public Float getDuration() {
        return this.Duration;
    }

    /**
     * Set Duration of the video clip, in seconds. By default, the length of the video material itself is used, indicating that the entire material is captured. If the source file is an image, Duration must be greater than 0.
     * @param Duration Duration of the video clip, in seconds. By default, the length of the video material itself is used, indicating that the entire material is captured. If the source file is an image, Duration must be greater than 0.
     */
    public void setDuration(Float Duration) {
        this.Duration = Duration;
    }

    /**
     * Get Target duration of the video clip, in seconds.
<li>When TargetDuration is not specified or is set to 0, the target duration is the same as Duration.</li>
<li>When TargetDuration is set to a value greater than 0, the video clip will be sped up or slowed down so that the duration of the output clip equals TargetDuration.</li> 
     * @return TargetDuration Target duration of the video clip, in seconds.
<li>When TargetDuration is not specified or is set to 0, the target duration is the same as Duration.</li>
<li>When TargetDuration is set to a value greater than 0, the video clip will be sped up or slowed down so that the duration of the output clip equals TargetDuration.</li>
     */
    public Float getTargetDuration() {
        return this.TargetDuration;
    }

    /**
     * Set Target duration of the video clip, in seconds.
<li>When TargetDuration is not specified or is set to 0, the target duration is the same as Duration.</li>
<li>When TargetDuration is set to a value greater than 0, the video clip will be sped up or slowed down so that the duration of the output clip equals TargetDuration.</li>
     * @param TargetDuration Target duration of the video clip, in seconds.
<li>When TargetDuration is not specified or is set to 0, the target duration is the same as Duration.</li>
<li>When TargetDuration is set to a value greater than 0, the video clip will be sped up or slowed down so that the duration of the output clip equals TargetDuration.</li>
     */
    public void setTargetDuration(Float TargetDuration) {
        this.TargetDuration = TargetDuration;
    }

    /**
     * Get Video origin position. Valid values:
<li>Center: The coordinate origin is the center position, such as the center of the canvas.</li>
Default value: Center. 
     * @return CoordinateOrigin Video origin position. Valid values:
<li>Center: The coordinate origin is the center position, such as the center of the canvas.</li>
Default value: Center.
     */
    public String getCoordinateOrigin() {
        return this.CoordinateOrigin;
    }

    /**
     * Set Video origin position. Valid values:
<li>Center: The coordinate origin is the center position, such as the center of the canvas.</li>
Default value: Center.
     * @param CoordinateOrigin Video origin position. Valid values:
<li>Center: The coordinate origin is the center position, such as the center of the canvas.</li>
Default value: Center.
     */
    public void setCoordinateOrigin(String CoordinateOrigin) {
        this.CoordinateOrigin = CoordinateOrigin;
    }

    /**
     * Get Horizontal distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that XPos of the video clip is at the specified percentage of the canvas width. For example, 10% means XPos is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of XPos of the video clip is pixel. For example, 100px means XPos is 100 pixels.</li>
Default value: 0px. 
     * @return XPos Horizontal distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that XPos of the video clip is at the specified percentage of the canvas width. For example, 10% means XPos is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of XPos of the video clip is pixel. For example, 100px means XPos is 100 pixels.</li>
Default value: 0px.
     */
    public String getXPos() {
        return this.XPos;
    }

    /**
     * Set Horizontal distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that XPos of the video clip is at the specified percentage of the canvas width. For example, 10% means XPos is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of XPos of the video clip is pixel. For example, 100px means XPos is 100 pixels.</li>
Default value: 0px.
     * @param XPos Horizontal distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that XPos of the video clip is at the specified percentage of the canvas width. For example, 10% means XPos is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of XPos of the video clip is pixel. For example, 100px means XPos is 100 pixels.</li>
Default value: 0px.
     */
    public void setXPos(String XPos) {
        this.XPos = XPos;
    }

    /**
     * Get Vertical distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that YPos of the video clip is at the specified percentage of the canvas height. For example, 10% means YPos is 10% of the canvas height.</li>
<li>When the string ends with px, it indicates that the unit of YPos of the video clip is pixel. For example, 100px means YPos is 100 pixels.</li>
Default value: 0px. 
     * @return YPos Vertical distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that YPos of the video clip is at the specified percentage of the canvas height. For example, 10% means YPos is 10% of the canvas height.</li>
<li>When the string ends with px, it indicates that the unit of YPos of the video clip is pixel. For example, 100px means YPos is 100 pixels.</li>
Default value: 0px.
     */
    public String getYPos() {
        return this.YPos;
    }

    /**
     * Set Vertical distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that YPos of the video clip is at the specified percentage of the canvas height. For example, 10% means YPos is 10% of the canvas height.</li>
<li>When the string ends with px, it indicates that the unit of YPos of the video clip is pixel. For example, 100px means YPos is 100 pixels.</li>
Default value: 0px.
     * @param YPos Vertical distance between the origin of the video clip and the origin of the canvas. Supports two formats: % and px.
<li>When the string ends with %, it indicates that YPos of the video clip is at the specified percentage of the canvas height. For example, 10% means YPos is 10% of the canvas height.</li>
<li>When the string ends with px, it indicates that the unit of YPos of the video clip is pixel. For example, 100px means YPos is 100 pixels.</li>
Default value: 0px.
     */
    public void setYPos(String YPos) {
        this.YPos = YPos;
    }

    /**
     * Get Width of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Width of the video clip is a percentage of the canvas width. For example, 10% means Width is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of Width of the video clip is pixel. For example, 100px means Width is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li> 
     * @return Width Width of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Width of the video clip is a percentage of the canvas width. For example, 10% means Width is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of Width of the video clip is pixel. For example, 100px means Width is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
     */
    public String getWidth() {
        return this.Width;
    }

    /**
     * Set Width of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Width of the video clip is a percentage of the canvas width. For example, 10% means Width is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of Width of the video clip is pixel. For example, 100px means Width is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
     * @param Width Width of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Width of the video clip is a percentage of the canvas width. For example, 10% means Width is 10% of the canvas width.</li>
<li>When the string ends with px, it indicates that the unit of Width of the video clip is pixel. For example, 100px means Width is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
     */
    public void setWidth(String Width) {
        this.Width = Width;
    }

    /**
     * Get Height of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Height of the video clip is a percentage of the canvas height. For example, 10% means Height is 10% of the canvas height;
</li><li>When the string ends with px, it indicates that the unit of Height of the video clip is pixel. For example, 100px means Height is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li> 
     * @return Height Height of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Height of the video clip is a percentage of the canvas height. For example, 10% means Height is 10% of the canvas height;
</li><li>When the string ends with px, it indicates that the unit of Height of the video clip is pixel. For example, 100px means Height is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
     */
    public String getHeight() {
        return this.Height;
    }

    /**
     * Set Height of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Height of the video clip is a percentage of the canvas height. For example, 10% means Height is 10% of the canvas height;
</li><li>When the string ends with px, it indicates that the unit of Height of the video clip is pixel. For example, 100px means Height is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
     * @param Height Height of the video clip. Supports two formats: % and px.
<li>When the string ends with %, it indicates that Height of the video clip is a percentage of the canvas height. For example, 10% means Height is 10% of the canvas height;
</li><li>When the string ends with px, it indicates that the unit of Height of the video clip is pixel. For example, 100px means Height is 100 pixels.</li>
<li>When both Width and Height are empty, the Width and Height of the video material itself are used.</li>
<li>When Width is empty and Height is not empty, Width is scaled proportionally.</li>
<li>When Width is not empty and Height is empty, Height is scaled proportionally.</li>
     */
    public void setHeight(String Height) {
        this.Height = Height;
    }

    /**
     * Get Performs operations on the audio, such as muting. 
     * @return AudioOperations Performs operations on the audio, such as muting.
     */
    public AudioTransform [] getAudioOperations() {
        return this.AudioOperations;
    }

    /**
     * Set Performs operations on the audio, such as muting.
     * @param AudioOperations Performs operations on the audio, such as muting.
     */
    public void setAudioOperations(AudioTransform [] AudioOperations) {
        this.AudioOperations = AudioOperations;
    }

    /**
     * Get Performs operations on the image, such as image rotation. 
     * @return ImageOperations Performs operations on the image, such as image rotation.
     */
    public ImageTransform [] getImageOperations() {
        return this.ImageOperations;
    }

    /**
     * Set Performs operations on the image, such as image rotation.
     * @param ImageOperations Performs operations on the image, such as image rotation.
     */
    public void setImageOperations(ImageTransform [] ImageOperations) {
        this.ImageOperations = ImageOperations;
    }

    public VideoTrackItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public VideoTrackItem(VideoTrackItem source) {
        if (source.SourceMedia != null) {
            this.SourceMedia = new String(source.SourceMedia);
        }
        if (source.SourceMediaStartTime != null) {
            this.SourceMediaStartTime = new Float(source.SourceMediaStartTime);
        }
        if (source.Duration != null) {
            this.Duration = new Float(source.Duration);
        }
        if (source.TargetDuration != null) {
            this.TargetDuration = new Float(source.TargetDuration);
        }
        if (source.CoordinateOrigin != null) {
            this.CoordinateOrigin = new String(source.CoordinateOrigin);
        }
        if (source.XPos != null) {
            this.XPos = new String(source.XPos);
        }
        if (source.YPos != null) {
            this.YPos = new String(source.YPos);
        }
        if (source.Width != null) {
            this.Width = new String(source.Width);
        }
        if (source.Height != null) {
            this.Height = new String(source.Height);
        }
        if (source.AudioOperations != null) {
            this.AudioOperations = new AudioTransform[source.AudioOperations.length];
            for (int i = 0; i < source.AudioOperations.length; i++) {
                this.AudioOperations[i] = new AudioTransform(source.AudioOperations[i]);
            }
        }
        if (source.ImageOperations != null) {
            this.ImageOperations = new ImageTransform[source.ImageOperations.length];
            for (int i = 0; i < source.ImageOperations.length; i++) {
                this.ImageOperations[i] = new ImageTransform(source.ImageOperations[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceMedia", this.SourceMedia);
        this.setParamSimple(map, prefix + "SourceMediaStartTime", this.SourceMediaStartTime);
        this.setParamSimple(map, prefix + "Duration", this.Duration);
        this.setParamSimple(map, prefix + "TargetDuration", this.TargetDuration);
        this.setParamSimple(map, prefix + "CoordinateOrigin", this.CoordinateOrigin);
        this.setParamSimple(map, prefix + "XPos", this.XPos);
        this.setParamSimple(map, prefix + "YPos", this.YPos);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "Height", this.Height);
        this.setParamArrayObj(map, prefix + "AudioOperations.", this.AudioOperations);
        this.setParamArrayObj(map, prefix + "ImageOperations.", this.ImageOperations);

    }
}

