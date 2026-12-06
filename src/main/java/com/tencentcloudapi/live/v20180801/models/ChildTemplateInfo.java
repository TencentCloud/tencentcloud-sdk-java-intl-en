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
package com.tencentcloudapi.live.v20180801.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ChildTemplateInfo extends AbstractModel {

    /**
    * <p>Adaptive bitrate transcoding template, sub-template Id.<br>When used as an input parameter, fill in this field to update a sub-template; Otherwise, a new sub-template will be created.</p>
    */
    @SerializedName("TemplateId")
    @Expose
    private Long TemplateId;

    /**
    * <p>Sub-template name.</p>
    */
    @SerializedName("TemplateName")
    @Expose
    private String TemplateName;

    /**
    * <p>Video codec: h264/h265/origin. Default value: origin.</p><p>origin: Keep the original codec.</p>
    */
    @SerializedName("Vcodec")
    @Expose
    private String Vcodec;

    /**
    * <p>Video bitrate. Value range: 0kbps - 8000kbps.<br>0 means keeping the original bitrate.<br>Note: Transcoding templates require a unique bitrate, so the final saved bitrate may differ from the input bitrate.</p>
    */
    @SerializedName("VideoBitrate")
    @Expose
    private Long VideoBitrate;

    /**
    * <p>Width. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original width.</p>
    */
    @SerializedName("Width")
    @Expose
    private Long Width;

    /**
    * <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.</p>
    */
    @SerializedName("Height")
    @Expose
    private Long Height;

    /**
    * <p>Frame rate. Default value: 0.<br>Range: 0-60fps.</p>
    */
    @SerializedName("Fps")
    @Expose
    private Long Fps;

    /**
    * <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Value range: 2-6.<br>All sub-templates under the same parent template must have the same gop, and gop is required.</p>
    */
    @SerializedName("Gop")
    @Expose
    private Long Gop;

    /**
    * <p>Whether to keep the video. 0: No; 1: Yes. Default value: 1.</p>
    */
    @SerializedName("NeedVideo")
    @Expose
    private Long NeedVideo;

    /**
    * <p>Whether to keep the audio. 0: No; 1: Yes. Default value: 1.</p>
    */
    @SerializedName("NeedAudio")
    @Expose
    private Long NeedAudio;

    /**
    * <p>Whether to use the original bitrate when the specified bitrate &gt; the original bitrate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
    */
    @SerializedName("BitrateToOrig")
    @Expose
    private Long BitrateToOrig;

    /**
    * <p>Whether to use the original height when the specified height &gt; the original height.<br>0: No; 1: Yes.<br>Default value: 0.</p>
    */
    @SerializedName("HeightToOrig")
    @Expose
    private Long HeightToOrig;

    /**
    * <p>Whether to use the original frame rate when the specified frame rate &gt; the original frame rate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
    */
    @SerializedName("FpsToOrig")
    @Expose
    private Long FpsToOrig;

    /**
    * <p>Whether to use the short side as the height. 0: No; 1: Yes. Default value: 0.</p>
    */
    @SerializedName("ShortEdgeAsHeight")
    @Expose
    private Long ShortEdgeAsHeight;

    /**
    * <p>HLS segment type.<br>Valid values: ts and fmp4.<br>Note: This parameter takes effect only when the encoding method is H.265.</p>
    */
    @SerializedName("HlsContainerFormat")
    @Expose
    private String HlsContainerFormat;

    /**
    * <p>Encoding tag.<br>Valid values: hvc1 and hev1.<br>Note: This parameter takes effect only when the HLS segment type is fmp4.</p>
    */
    @SerializedName("HlsMp4VideoCodecTag")
    @Expose
    private String HlsMp4VideoCodecTag;

    /**
    * <p>Substream audio coding type. Default value: Auto.</p>
    */
    @SerializedName("Acodec")
    @Expose
    private String Acodec;

    /**
    * <p>Substream audio bitrate</p><p>Unit: Kbps</p>
    */
    @SerializedName("AudioBitrate")
    @Expose
    private Long AudioBitrate;

    /**
     * Get <p>Adaptive bitrate transcoding template, sub-template Id.<br>When used as an input parameter, fill in this field to update a sub-template; Otherwise, a new sub-template will be created.</p> 
     * @return TemplateId <p>Adaptive bitrate transcoding template, sub-template Id.<br>When used as an input parameter, fill in this field to update a sub-template; Otherwise, a new sub-template will be created.</p>
     */
    public Long getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set <p>Adaptive bitrate transcoding template, sub-template Id.<br>When used as an input parameter, fill in this field to update a sub-template; Otherwise, a new sub-template will be created.</p>
     * @param TemplateId <p>Adaptive bitrate transcoding template, sub-template Id.<br>When used as an input parameter, fill in this field to update a sub-template; Otherwise, a new sub-template will be created.</p>
     */
    public void setTemplateId(Long TemplateId) {
        this.TemplateId = TemplateId;
    }

    /**
     * Get <p>Sub-template name.</p> 
     * @return TemplateName <p>Sub-template name.</p>
     */
    public String getTemplateName() {
        return this.TemplateName;
    }

    /**
     * Set <p>Sub-template name.</p>
     * @param TemplateName <p>Sub-template name.</p>
     */
    public void setTemplateName(String TemplateName) {
        this.TemplateName = TemplateName;
    }

    /**
     * Get <p>Video codec: h264/h265/origin. Default value: origin.</p><p>origin: Keep the original codec.</p> 
     * @return Vcodec <p>Video codec: h264/h265/origin. Default value: origin.</p><p>origin: Keep the original codec.</p>
     */
    public String getVcodec() {
        return this.Vcodec;
    }

    /**
     * Set <p>Video codec: h264/h265/origin. Default value: origin.</p><p>origin: Keep the original codec.</p>
     * @param Vcodec <p>Video codec: h264/h265/origin. Default value: origin.</p><p>origin: Keep the original codec.</p>
     */
    public void setVcodec(String Vcodec) {
        this.Vcodec = Vcodec;
    }

    /**
     * Get <p>Video bitrate. Value range: 0kbps - 8000kbps.<br>0 means keeping the original bitrate.<br>Note: Transcoding templates require a unique bitrate, so the final saved bitrate may differ from the input bitrate.</p> 
     * @return VideoBitrate <p>Video bitrate. Value range: 0kbps - 8000kbps.<br>0 means keeping the original bitrate.<br>Note: Transcoding templates require a unique bitrate, so the final saved bitrate may differ from the input bitrate.</p>
     */
    public Long getVideoBitrate() {
        return this.VideoBitrate;
    }

    /**
     * Set <p>Video bitrate. Value range: 0kbps - 8000kbps.<br>0 means keeping the original bitrate.<br>Note: Transcoding templates require a unique bitrate, so the final saved bitrate may differ from the input bitrate.</p>
     * @param VideoBitrate <p>Video bitrate. Value range: 0kbps - 8000kbps.<br>0 means keeping the original bitrate.<br>Note: Transcoding templates require a unique bitrate, so the final saved bitrate may differ from the input bitrate.</p>
     */
    public void setVideoBitrate(Long VideoBitrate) {
        this.VideoBitrate = VideoBitrate;
    }

    /**
     * Get <p>Width. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original width.</p> 
     * @return Width <p>Width. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original width.</p>
     */
    public Long getWidth() {
        return this.Width;
    }

    /**
     * Set <p>Width. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original width.</p>
     * @param Width <p>Width. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original width.</p>
     */
    public void setWidth(Long Width) {
        this.Width = Width;
    }

    /**
     * Get <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.</p> 
     * @return Height <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.</p>
     */
    public Long getHeight() {
        return this.Height;
    }

    /**
     * Set <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.</p>
     * @param Height <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.</p>
     */
    public void setHeight(Long Height) {
        this.Height = Height;
    }

    /**
     * Get <p>Frame rate. Default value: 0.<br>Range: 0-60fps.</p> 
     * @return Fps <p>Frame rate. Default value: 0.<br>Range: 0-60fps.</p>
     */
    public Long getFps() {
        return this.Fps;
    }

    /**
     * Set <p>Frame rate. Default value: 0.<br>Range: 0-60fps.</p>
     * @param Fps <p>Frame rate. Default value: 0.<br>Range: 0-60fps.</p>
     */
    public void setFps(Long Fps) {
        this.Fps = Fps;
    }

    /**
     * Get <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Value range: 2-6.<br>All sub-templates under the same parent template must have the same gop, and gop is required.</p> 
     * @return Gop <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Value range: 2-6.<br>All sub-templates under the same parent template must have the same gop, and gop is required.</p>
     */
    public Long getGop() {
        return this.Gop;
    }

    /**
     * Set <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Value range: 2-6.<br>All sub-templates under the same parent template must have the same gop, and gop is required.</p>
     * @param Gop <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Value range: 2-6.<br>All sub-templates under the same parent template must have the same gop, and gop is required.</p>
     */
    public void setGop(Long Gop) {
        this.Gop = Gop;
    }

    /**
     * Get <p>Whether to keep the video. 0: No; 1: Yes. Default value: 1.</p> 
     * @return NeedVideo <p>Whether to keep the video. 0: No; 1: Yes. Default value: 1.</p>
     */
    public Long getNeedVideo() {
        return this.NeedVideo;
    }

    /**
     * Set <p>Whether to keep the video. 0: No; 1: Yes. Default value: 1.</p>
     * @param NeedVideo <p>Whether to keep the video. 0: No; 1: Yes. Default value: 1.</p>
     */
    public void setNeedVideo(Long NeedVideo) {
        this.NeedVideo = NeedVideo;
    }

    /**
     * Get <p>Whether to keep the audio. 0: No; 1: Yes. Default value: 1.</p> 
     * @return NeedAudio <p>Whether to keep the audio. 0: No; 1: Yes. Default value: 1.</p>
     */
    public Long getNeedAudio() {
        return this.NeedAudio;
    }

    /**
     * Set <p>Whether to keep the audio. 0: No; 1: Yes. Default value: 1.</p>
     * @param NeedAudio <p>Whether to keep the audio. 0: No; 1: Yes. Default value: 1.</p>
     */
    public void setNeedAudio(Long NeedAudio) {
        this.NeedAudio = NeedAudio;
    }

    /**
     * Get <p>Whether to use the original bitrate when the specified bitrate &gt; the original bitrate.<br>0: No; 1: Yes.<br>Default value: 0.</p> 
     * @return BitrateToOrig <p>Whether to use the original bitrate when the specified bitrate &gt; the original bitrate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     */
    public Long getBitrateToOrig() {
        return this.BitrateToOrig;
    }

    /**
     * Set <p>Whether to use the original bitrate when the specified bitrate &gt; the original bitrate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     * @param BitrateToOrig <p>Whether to use the original bitrate when the specified bitrate &gt; the original bitrate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     */
    public void setBitrateToOrig(Long BitrateToOrig) {
        this.BitrateToOrig = BitrateToOrig;
    }

    /**
     * Get <p>Whether to use the original height when the specified height &gt; the original height.<br>0: No; 1: Yes.<br>Default value: 0.</p> 
     * @return HeightToOrig <p>Whether to use the original height when the specified height &gt; the original height.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     */
    public Long getHeightToOrig() {
        return this.HeightToOrig;
    }

    /**
     * Set <p>Whether to use the original height when the specified height &gt; the original height.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     * @param HeightToOrig <p>Whether to use the original height when the specified height &gt; the original height.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     */
    public void setHeightToOrig(Long HeightToOrig) {
        this.HeightToOrig = HeightToOrig;
    }

    /**
     * Get <p>Whether to use the original frame rate when the specified frame rate &gt; the original frame rate.<br>0: No; 1: Yes.<br>Default value: 0.</p> 
     * @return FpsToOrig <p>Whether to use the original frame rate when the specified frame rate &gt; the original frame rate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     */
    public Long getFpsToOrig() {
        return this.FpsToOrig;
    }

    /**
     * Set <p>Whether to use the original frame rate when the specified frame rate &gt; the original frame rate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     * @param FpsToOrig <p>Whether to use the original frame rate when the specified frame rate &gt; the original frame rate.<br>0: No; 1: Yes.<br>Default value: 0.</p>
     */
    public void setFpsToOrig(Long FpsToOrig) {
        this.FpsToOrig = FpsToOrig;
    }

    /**
     * Get <p>Whether to use the short side as the height. 0: No; 1: Yes. Default value: 0.</p> 
     * @return ShortEdgeAsHeight <p>Whether to use the short side as the height. 0: No; 1: Yes. Default value: 0.</p>
     */
    public Long getShortEdgeAsHeight() {
        return this.ShortEdgeAsHeight;
    }

    /**
     * Set <p>Whether to use the short side as the height. 0: No; 1: Yes. Default value: 0.</p>
     * @param ShortEdgeAsHeight <p>Whether to use the short side as the height. 0: No; 1: Yes. Default value: 0.</p>
     */
    public void setShortEdgeAsHeight(Long ShortEdgeAsHeight) {
        this.ShortEdgeAsHeight = ShortEdgeAsHeight;
    }

    /**
     * Get <p>HLS segment type.<br>Valid values: ts and fmp4.<br>Note: This parameter takes effect only when the encoding method is H.265.</p> 
     * @return HlsContainerFormat <p>HLS segment type.<br>Valid values: ts and fmp4.<br>Note: This parameter takes effect only when the encoding method is H.265.</p>
     */
    public String getHlsContainerFormat() {
        return this.HlsContainerFormat;
    }

    /**
     * Set <p>HLS segment type.<br>Valid values: ts and fmp4.<br>Note: This parameter takes effect only when the encoding method is H.265.</p>
     * @param HlsContainerFormat <p>HLS segment type.<br>Valid values: ts and fmp4.<br>Note: This parameter takes effect only when the encoding method is H.265.</p>
     */
    public void setHlsContainerFormat(String HlsContainerFormat) {
        this.HlsContainerFormat = HlsContainerFormat;
    }

    /**
     * Get <p>Encoding tag.<br>Valid values: hvc1 and hev1.<br>Note: This parameter takes effect only when the HLS segment type is fmp4.</p> 
     * @return HlsMp4VideoCodecTag <p>Encoding tag.<br>Valid values: hvc1 and hev1.<br>Note: This parameter takes effect only when the HLS segment type is fmp4.</p>
     */
    public String getHlsMp4VideoCodecTag() {
        return this.HlsMp4VideoCodecTag;
    }

    /**
     * Set <p>Encoding tag.<br>Valid values: hvc1 and hev1.<br>Note: This parameter takes effect only when the HLS segment type is fmp4.</p>
     * @param HlsMp4VideoCodecTag <p>Encoding tag.<br>Valid values: hvc1 and hev1.<br>Note: This parameter takes effect only when the HLS segment type is fmp4.</p>
     */
    public void setHlsMp4VideoCodecTag(String HlsMp4VideoCodecTag) {
        this.HlsMp4VideoCodecTag = HlsMp4VideoCodecTag;
    }

    /**
     * Get <p>Substream audio coding type. Default value: Auto.</p> 
     * @return Acodec <p>Substream audio coding type. Default value: Auto.</p>
     */
    public String getAcodec() {
        return this.Acodec;
    }

    /**
     * Set <p>Substream audio coding type. Default value: Auto.</p>
     * @param Acodec <p>Substream audio coding type. Default value: Auto.</p>
     */
    public void setAcodec(String Acodec) {
        this.Acodec = Acodec;
    }

    /**
     * Get <p>Substream audio bitrate</p><p>Unit: Kbps</p> 
     * @return AudioBitrate <p>Substream audio bitrate</p><p>Unit: Kbps</p>
     */
    public Long getAudioBitrate() {
        return this.AudioBitrate;
    }

    /**
     * Set <p>Substream audio bitrate</p><p>Unit: Kbps</p>
     * @param AudioBitrate <p>Substream audio bitrate</p><p>Unit: Kbps</p>
     */
    public void setAudioBitrate(Long AudioBitrate) {
        this.AudioBitrate = AudioBitrate;
    }

    public ChildTemplateInfo() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ChildTemplateInfo(ChildTemplateInfo source) {
        if (source.TemplateId != null) {
            this.TemplateId = new Long(source.TemplateId);
        }
        if (source.TemplateName != null) {
            this.TemplateName = new String(source.TemplateName);
        }
        if (source.Vcodec != null) {
            this.Vcodec = new String(source.Vcodec);
        }
        if (source.VideoBitrate != null) {
            this.VideoBitrate = new Long(source.VideoBitrate);
        }
        if (source.Width != null) {
            this.Width = new Long(source.Width);
        }
        if (source.Height != null) {
            this.Height = new Long(source.Height);
        }
        if (source.Fps != null) {
            this.Fps = new Long(source.Fps);
        }
        if (source.Gop != null) {
            this.Gop = new Long(source.Gop);
        }
        if (source.NeedVideo != null) {
            this.NeedVideo = new Long(source.NeedVideo);
        }
        if (source.NeedAudio != null) {
            this.NeedAudio = new Long(source.NeedAudio);
        }
        if (source.BitrateToOrig != null) {
            this.BitrateToOrig = new Long(source.BitrateToOrig);
        }
        if (source.HeightToOrig != null) {
            this.HeightToOrig = new Long(source.HeightToOrig);
        }
        if (source.FpsToOrig != null) {
            this.FpsToOrig = new Long(source.FpsToOrig);
        }
        if (source.ShortEdgeAsHeight != null) {
            this.ShortEdgeAsHeight = new Long(source.ShortEdgeAsHeight);
        }
        if (source.HlsContainerFormat != null) {
            this.HlsContainerFormat = new String(source.HlsContainerFormat);
        }
        if (source.HlsMp4VideoCodecTag != null) {
            this.HlsMp4VideoCodecTag = new String(source.HlsMp4VideoCodecTag);
        }
        if (source.Acodec != null) {
            this.Acodec = new String(source.Acodec);
        }
        if (source.AudioBitrate != null) {
            this.AudioBitrate = new Long(source.AudioBitrate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);
        this.setParamSimple(map, prefix + "TemplateName", this.TemplateName);
        this.setParamSimple(map, prefix + "Vcodec", this.Vcodec);
        this.setParamSimple(map, prefix + "VideoBitrate", this.VideoBitrate);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "Height", this.Height);
        this.setParamSimple(map, prefix + "Fps", this.Fps);
        this.setParamSimple(map, prefix + "Gop", this.Gop);
        this.setParamSimple(map, prefix + "NeedVideo", this.NeedVideo);
        this.setParamSimple(map, prefix + "NeedAudio", this.NeedAudio);
        this.setParamSimple(map, prefix + "BitrateToOrig", this.BitrateToOrig);
        this.setParamSimple(map, prefix + "HeightToOrig", this.HeightToOrig);
        this.setParamSimple(map, prefix + "FpsToOrig", this.FpsToOrig);
        this.setParamSimple(map, prefix + "ShortEdgeAsHeight", this.ShortEdgeAsHeight);
        this.setParamSimple(map, prefix + "HlsContainerFormat", this.HlsContainerFormat);
        this.setParamSimple(map, prefix + "HlsMp4VideoCodecTag", this.HlsMp4VideoCodecTag);
        this.setParamSimple(map, prefix + "Acodec", this.Acodec);
        this.setParamSimple(map, prefix + "AudioBitrate", this.AudioBitrate);

    }
}

