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

public class CreateLiveTranscodeTemplateRequest extends AbstractModel {

    /**
    * <p>Template name, for example, 900p. Only letters and digits are supported.<br>Length limit:<br>  Standard transcoding: 1-10 characters<br>  TSC transcoding: 3-10 characters</p>
    */
    @SerializedName("TemplateName")
    @Expose
    private String TemplateName;

    /**
    * <p>Video bitrate. Value range: 0kbps - 8000kbps.<br>0 means keeping the original bitrate.<br>Note: Transcoding templates require a unique bitrate, so the final saved bitrate may differ from the input bitrate.</p>
    */
    @SerializedName("VideoBitrate")
    @Expose
    private Long VideoBitrate;

    /**
    * <p>Audio coding. Default value: Auto.</p>
    */
    @SerializedName("Acodec")
    @Expose
    private String Acodec;

    /**
    * <p>Audio bitrate. Default value: 0.<br>Range: 0-500.</p>
    */
    @SerializedName("AudioBitrate")
    @Expose
    private Long AudioBitrate;

    /**
    * <p>Video codec: h264/h265/origin. Default value: origin.</p><p>origin: Keep the original codec.</p>
    */
    @SerializedName("Vcodec")
    @Expose
    private String Vcodec;

    /**
    * <p>Template description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Whether to keep the video. 0: No; 1: Yes. Default value: 1.</p>
    */
    @SerializedName("NeedVideo")
    @Expose
    private Long NeedVideo;

    /**
    * <p>Width. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original width.</p>
    */
    @SerializedName("Width")
    @Expose
    private Long Width;

    /**
    * <p>Whether to keep the audio. 0: No; 1: Yes. Default value: 1.</p>
    */
    @SerializedName("NeedAudio")
    @Expose
    private Long NeedAudio;

    /**
    * <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.<br>Required for TSC templates (when AiTransCode = 1).</p>
    */
    @SerializedName("Height")
    @Expose
    private Long Height;

    /**
    * <p>Frame rate. Default value: 0.<br>Range: 0-60fps</p>
    */
    @SerializedName("Fps")
    @Expose
    private Long Fps;

    /**
    * <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Range: 1-6.</p>
    */
    @SerializedName("Gop")
    @Expose
    private Long Gop;

    /**
    * <p>Rotation angle. Default value: 0.<br>Valid values: 0, 90, 180, and 270.</p>
    */
    @SerializedName("Rotate")
    @Expose
    private Long Rotate;

    /**
    * <p>Encoding quality:<br>baseline/main/high. Default value: baseline.</p>
    */
    @SerializedName("Profile")
    @Expose
    private String Profile;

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
    * <p>Whether it is a TSC template. 0: No; 1: Yes. Default value: 0.</p>
    */
    @SerializedName("AiTransCode")
    @Expose
    private Long AiTransCode;

    /**
    * <p>TSC video bitrate compression ratio.<br>TSC target bitrate = VideoBitrate * (1-AdaptBitratePercent)</p><p>Value range: 0.0 to 0.5<br>Smart bitrate reduction: 0.5 to 0.9.</p>
    */
    @SerializedName("AdaptBitratePercent")
    @Expose
    private Float AdaptBitratePercent;

    /**
    * <p>Whether to use the short side as the height. 0: No; 1: Yes. Default value: 0.</p>
    */
    @SerializedName("ShortEdgeAsHeight")
    @Expose
    private Long ShortEdgeAsHeight;

    /**
    * <p>DRM encryption type. Valid values: fairplay, normalaes, and widevine.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
    */
    @SerializedName("DRMType")
    @Expose
    private String DRMType;

    /**
    * <p>DRM encryption items. Valid values: AUDIO, SD, HD, UHD1, and UHD2. The last four values form a group, and only one of them can be selected.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
    */
    @SerializedName("DRMTracks")
    @Expose
    private String DRMTracks;

    /**
    * <p>Whether to create adaptive bitrate. Default value: 0.<br>0: No.<br>1: Yes.</p>
    */
    @SerializedName("IsAdaptiveBitRate")
    @Expose
    private Long IsAdaptiveBitRate;

    /**
    * <p>Adaptive bitrate, sub-transcoding template information. This parameter is valid only when IsAdaptiveBitRate is 1.</p>
    */
    @SerializedName("AdaptiveChildren")
    @Expose
    private ChildTemplateInfo [] AdaptiveChildren;

    /**
    * <p>HLS segment type.<br>Valid values: ts, fmp4, and empty string.<br>Note: This parameter takes effect only when the encoding method is H.265. For non-H.265 encoding, you can set this field to an empty string.</p>
    */
    @SerializedName("HlsContainerFormat")
    @Expose
    private String HlsContainerFormat;

    /**
    * <p>Encoding tag.<br>Valid values: hvc1, hev1, and empty string.<br>Note: This parameter takes effect only when the HLS segment type is fmp4. For non-fmp4 segment types, you can set this field to an empty string.</p>
    */
    @SerializedName("HlsMp4VideoCodecTag")
    @Expose
    private String HlsMp4VideoCodecTag;

    /**
    * <p>Face blurring feature.<br>0 or not specified: Disable.<br>1: Enable.</p>
    */
    @SerializedName("OpenFaceBlur")
    @Expose
    private Long OpenFaceBlur;

    /**
    * <p>Loudness.</p>
    */
    @SerializedName("Loudness")
    @Expose
    private Float Loudness;

    /**
    * <p>Live subtitling template Id.</p>
    */
    @SerializedName("SubtitleTemplateId")
    @Expose
    private Long SubtitleTemplateId;

    /**
    * <p>Whether to enable smart bitrate reduction. 1 indicates smart bitrate reduction. If smart bitrate reduction is enabled, AiTransCode = 1, Height = 0, VideoBitrate = 0, AdaptBitratePercent, and AudienceThreshold must be passed.</p>
    */
    @SerializedName("AudienceDrivenTranscode")
    @Expose
    private Long AudienceDrivenTranscode;

    /**
    * <p>Threshold of the number of viewers for smart bitrate reduction. This parameter is required when AudienceDrivenTranscode = 1.</p><p>Value range: [100, 1000000]</p>
    */
    @SerializedName("AudienceThreshold")
    @Expose
    private Long AudienceThreshold;

    /**
    * <p>Audio sample rate, which controls the audio sampling frequency.</p><p>Unit: Hz</p><p>Only 44100 and 48000 are supported. 0 indicates that this item is not configured.</p>
    */
    @SerializedName("AudioSampleRate")
    @Expose
    private Long AudioSampleRate;

    /**
    * <p>Number of audio channels.</p><p>Unit: channel</p><p>1=mono, 2=stereo</p>
    */
    @SerializedName("AudioChannels")
    @Expose
    private Long AudioChannels;

    /**
    * <p>Whether to passthrough SEI information    </p><p>0=No, 1=Yes</p>
    */
    @SerializedName("PassthroughSEI")
    @Expose
    private Long PassthroughSEI;

    /**
    * <p>Threshold of the duration to stop the stream when no one is watching</p><p>Unit: seconds</p><p>Value range: 15–86400. 0 indicates that this item is not configured. Only standard transcoding and TSC templates are supported. Adaptive bitrate templates do not support the transcoding stop duration.</p>
    */
    @SerializedName("IdleStopTime")
    @Expose
    private Long IdleStopTime;

    /**
    * <p>Maximum video bitrate</p><p>Value range: [101, 2000]</p><p>Unit: kbps</p>
    */
    @SerializedName("MaxVideoBitrate")
    @Expose
    private Long MaxVideoBitrate;

    /**
     * Get <p>Template name, for example, 900p. Only letters and digits are supported.<br>Length limit:<br>  Standard transcoding: 1-10 characters<br>  TSC transcoding: 3-10 characters</p> 
     * @return TemplateName <p>Template name, for example, 900p. Only letters and digits are supported.<br>Length limit:<br>  Standard transcoding: 1-10 characters<br>  TSC transcoding: 3-10 characters</p>
     */
    public String getTemplateName() {
        return this.TemplateName;
    }

    /**
     * Set <p>Template name, for example, 900p. Only letters and digits are supported.<br>Length limit:<br>  Standard transcoding: 1-10 characters<br>  TSC transcoding: 3-10 characters</p>
     * @param TemplateName <p>Template name, for example, 900p. Only letters and digits are supported.<br>Length limit:<br>  Standard transcoding: 1-10 characters<br>  TSC transcoding: 3-10 characters</p>
     */
    public void setTemplateName(String TemplateName) {
        this.TemplateName = TemplateName;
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
     * Get <p>Audio coding. Default value: Auto.</p> 
     * @return Acodec <p>Audio coding. Default value: Auto.</p>
     */
    public String getAcodec() {
        return this.Acodec;
    }

    /**
     * Set <p>Audio coding. Default value: Auto.</p>
     * @param Acodec <p>Audio coding. Default value: Auto.</p>
     */
    public void setAcodec(String Acodec) {
        this.Acodec = Acodec;
    }

    /**
     * Get <p>Audio bitrate. Default value: 0.<br>Range: 0-500.</p> 
     * @return AudioBitrate <p>Audio bitrate. Default value: 0.<br>Range: 0-500.</p>
     */
    public Long getAudioBitrate() {
        return this.AudioBitrate;
    }

    /**
     * Set <p>Audio bitrate. Default value: 0.<br>Range: 0-500.</p>
     * @param AudioBitrate <p>Audio bitrate. Default value: 0.<br>Range: 0-500.</p>
     */
    public void setAudioBitrate(Long AudioBitrate) {
        this.AudioBitrate = AudioBitrate;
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
     * Get <p>Template description.</p> 
     * @return Description <p>Template description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Template description.</p>
     * @param Description <p>Template description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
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
     * Get <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.<br>Required for TSC templates (when AiTransCode = 1).</p> 
     * @return Height <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.<br>Required for TSC templates (when AiTransCode = 1).</p>
     */
    public Long getHeight() {
        return this.Height;
    }

    /**
     * Set <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.<br>Required for TSC templates (when AiTransCode = 1).</p>
     * @param Height <p>Height. Default value: 0.<br>Value range: [0-3000].<br>The value must be a multiple of 2. 0 means the original height.<br>Required for TSC templates (when AiTransCode = 1).</p>
     */
    public void setHeight(Long Height) {
        this.Height = Height;
    }

    /**
     * Get <p>Frame rate. Default value: 0.<br>Range: 0-60fps</p> 
     * @return Fps <p>Frame rate. Default value: 0.<br>Range: 0-60fps</p>
     */
    public Long getFps() {
        return this.Fps;
    }

    /**
     * Set <p>Frame rate. Default value: 0.<br>Range: 0-60fps</p>
     * @param Fps <p>Frame rate. Default value: 0.<br>Range: 0-60fps</p>
     */
    public void setFps(Long Fps) {
        this.Fps = Fps;
    }

    /**
     * Get <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Range: 1-6.</p> 
     * @return Gop <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Range: 1-6.</p>
     */
    public Long getGop() {
        return this.Gop;
    }

    /**
     * Set <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Range: 1-6.</p>
     * @param Gop <p>Keyframe interval, in seconds.<br>Default value: original interval.<br>Range: 1-6.</p>
     */
    public void setGop(Long Gop) {
        this.Gop = Gop;
    }

    /**
     * Get <p>Rotation angle. Default value: 0.<br>Valid values: 0, 90, 180, and 270.</p> 
     * @return Rotate <p>Rotation angle. Default value: 0.<br>Valid values: 0, 90, 180, and 270.</p>
     */
    public Long getRotate() {
        return this.Rotate;
    }

    /**
     * Set <p>Rotation angle. Default value: 0.<br>Valid values: 0, 90, 180, and 270.</p>
     * @param Rotate <p>Rotation angle. Default value: 0.<br>Valid values: 0, 90, 180, and 270.</p>
     */
    public void setRotate(Long Rotate) {
        this.Rotate = Rotate;
    }

    /**
     * Get <p>Encoding quality:<br>baseline/main/high. Default value: baseline.</p> 
     * @return Profile <p>Encoding quality:<br>baseline/main/high. Default value: baseline.</p>
     */
    public String getProfile() {
        return this.Profile;
    }

    /**
     * Set <p>Encoding quality:<br>baseline/main/high. Default value: baseline.</p>
     * @param Profile <p>Encoding quality:<br>baseline/main/high. Default value: baseline.</p>
     */
    public void setProfile(String Profile) {
        this.Profile = Profile;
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
     * Get <p>Whether it is a TSC template. 0: No; 1: Yes. Default value: 0.</p> 
     * @return AiTransCode <p>Whether it is a TSC template. 0: No; 1: Yes. Default value: 0.</p>
     */
    public Long getAiTransCode() {
        return this.AiTransCode;
    }

    /**
     * Set <p>Whether it is a TSC template. 0: No; 1: Yes. Default value: 0.</p>
     * @param AiTransCode <p>Whether it is a TSC template. 0: No; 1: Yes. Default value: 0.</p>
     */
    public void setAiTransCode(Long AiTransCode) {
        this.AiTransCode = AiTransCode;
    }

    /**
     * Get <p>TSC video bitrate compression ratio.<br>TSC target bitrate = VideoBitrate * (1-AdaptBitratePercent)</p><p>Value range: 0.0 to 0.5<br>Smart bitrate reduction: 0.5 to 0.9.</p> 
     * @return AdaptBitratePercent <p>TSC video bitrate compression ratio.<br>TSC target bitrate = VideoBitrate * (1-AdaptBitratePercent)</p><p>Value range: 0.0 to 0.5<br>Smart bitrate reduction: 0.5 to 0.9.</p>
     */
    public Float getAdaptBitratePercent() {
        return this.AdaptBitratePercent;
    }

    /**
     * Set <p>TSC video bitrate compression ratio.<br>TSC target bitrate = VideoBitrate * (1-AdaptBitratePercent)</p><p>Value range: 0.0 to 0.5<br>Smart bitrate reduction: 0.5 to 0.9.</p>
     * @param AdaptBitratePercent <p>TSC video bitrate compression ratio.<br>TSC target bitrate = VideoBitrate * (1-AdaptBitratePercent)</p><p>Value range: 0.0 to 0.5<br>Smart bitrate reduction: 0.5 to 0.9.</p>
     */
    public void setAdaptBitratePercent(Float AdaptBitratePercent) {
        this.AdaptBitratePercent = AdaptBitratePercent;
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
     * Get <p>DRM encryption type. Valid values: fairplay, normalaes, and widevine.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p> 
     * @return DRMType <p>DRM encryption type. Valid values: fairplay, normalaes, and widevine.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
     */
    public String getDRMType() {
        return this.DRMType;
    }

    /**
     * Set <p>DRM encryption type. Valid values: fairplay, normalaes, and widevine.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
     * @param DRMType <p>DRM encryption type. Valid values: fairplay, normalaes, and widevine.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
     */
    public void setDRMType(String DRMType) {
        this.DRMType = DRMType;
    }

    /**
     * Get <p>DRM encryption items. Valid values: AUDIO, SD, HD, UHD1, and UHD2. The last four values form a group, and only one of them can be selected.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p> 
     * @return DRMTracks <p>DRM encryption items. Valid values: AUDIO, SD, HD, UHD1, and UHD2. The last four values form a group, and only one of them can be selected.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
     */
    public String getDRMTracks() {
        return this.DRMTracks;
    }

    /**
     * Set <p>DRM encryption items. Valid values: AUDIO, SD, HD, UHD1, and UHD2. The last four values form a group, and only one of them can be selected.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
     * @param DRMTracks <p>DRM encryption items. Valid values: AUDIO, SD, HD, UHD1, and UHD2. The last four values form a group, and only one of them can be selected.<br>If this parameter is not passed or is an empty string, the previous DRM configuration is cleared.</p>
     */
    public void setDRMTracks(String DRMTracks) {
        this.DRMTracks = DRMTracks;
    }

    /**
     * Get <p>Whether to create adaptive bitrate. Default value: 0.<br>0: No.<br>1: Yes.</p> 
     * @return IsAdaptiveBitRate <p>Whether to create adaptive bitrate. Default value: 0.<br>0: No.<br>1: Yes.</p>
     */
    public Long getIsAdaptiveBitRate() {
        return this.IsAdaptiveBitRate;
    }

    /**
     * Set <p>Whether to create adaptive bitrate. Default value: 0.<br>0: No.<br>1: Yes.</p>
     * @param IsAdaptiveBitRate <p>Whether to create adaptive bitrate. Default value: 0.<br>0: No.<br>1: Yes.</p>
     */
    public void setIsAdaptiveBitRate(Long IsAdaptiveBitRate) {
        this.IsAdaptiveBitRate = IsAdaptiveBitRate;
    }

    /**
     * Get <p>Adaptive bitrate, sub-transcoding template information. This parameter is valid only when IsAdaptiveBitRate is 1.</p> 
     * @return AdaptiveChildren <p>Adaptive bitrate, sub-transcoding template information. This parameter is valid only when IsAdaptiveBitRate is 1.</p>
     */
    public ChildTemplateInfo [] getAdaptiveChildren() {
        return this.AdaptiveChildren;
    }

    /**
     * Set <p>Adaptive bitrate, sub-transcoding template information. This parameter is valid only when IsAdaptiveBitRate is 1.</p>
     * @param AdaptiveChildren <p>Adaptive bitrate, sub-transcoding template information. This parameter is valid only when IsAdaptiveBitRate is 1.</p>
     */
    public void setAdaptiveChildren(ChildTemplateInfo [] AdaptiveChildren) {
        this.AdaptiveChildren = AdaptiveChildren;
    }

    /**
     * Get <p>HLS segment type.<br>Valid values: ts, fmp4, and empty string.<br>Note: This parameter takes effect only when the encoding method is H.265. For non-H.265 encoding, you can set this field to an empty string.</p> 
     * @return HlsContainerFormat <p>HLS segment type.<br>Valid values: ts, fmp4, and empty string.<br>Note: This parameter takes effect only when the encoding method is H.265. For non-H.265 encoding, you can set this field to an empty string.</p>
     */
    public String getHlsContainerFormat() {
        return this.HlsContainerFormat;
    }

    /**
     * Set <p>HLS segment type.<br>Valid values: ts, fmp4, and empty string.<br>Note: This parameter takes effect only when the encoding method is H.265. For non-H.265 encoding, you can set this field to an empty string.</p>
     * @param HlsContainerFormat <p>HLS segment type.<br>Valid values: ts, fmp4, and empty string.<br>Note: This parameter takes effect only when the encoding method is H.265. For non-H.265 encoding, you can set this field to an empty string.</p>
     */
    public void setHlsContainerFormat(String HlsContainerFormat) {
        this.HlsContainerFormat = HlsContainerFormat;
    }

    /**
     * Get <p>Encoding tag.<br>Valid values: hvc1, hev1, and empty string.<br>Note: This parameter takes effect only when the HLS segment type is fmp4. For non-fmp4 segment types, you can set this field to an empty string.</p> 
     * @return HlsMp4VideoCodecTag <p>Encoding tag.<br>Valid values: hvc1, hev1, and empty string.<br>Note: This parameter takes effect only when the HLS segment type is fmp4. For non-fmp4 segment types, you can set this field to an empty string.</p>
     */
    public String getHlsMp4VideoCodecTag() {
        return this.HlsMp4VideoCodecTag;
    }

    /**
     * Set <p>Encoding tag.<br>Valid values: hvc1, hev1, and empty string.<br>Note: This parameter takes effect only when the HLS segment type is fmp4. For non-fmp4 segment types, you can set this field to an empty string.</p>
     * @param HlsMp4VideoCodecTag <p>Encoding tag.<br>Valid values: hvc1, hev1, and empty string.<br>Note: This parameter takes effect only when the HLS segment type is fmp4. For non-fmp4 segment types, you can set this field to an empty string.</p>
     */
    public void setHlsMp4VideoCodecTag(String HlsMp4VideoCodecTag) {
        this.HlsMp4VideoCodecTag = HlsMp4VideoCodecTag;
    }

    /**
     * Get <p>Face blurring feature.<br>0 or not specified: Disable.<br>1: Enable.</p> 
     * @return OpenFaceBlur <p>Face blurring feature.<br>0 or not specified: Disable.<br>1: Enable.</p>
     */
    public Long getOpenFaceBlur() {
        return this.OpenFaceBlur;
    }

    /**
     * Set <p>Face blurring feature.<br>0 or not specified: Disable.<br>1: Enable.</p>
     * @param OpenFaceBlur <p>Face blurring feature.<br>0 or not specified: Disable.<br>1: Enable.</p>
     */
    public void setOpenFaceBlur(Long OpenFaceBlur) {
        this.OpenFaceBlur = OpenFaceBlur;
    }

    /**
     * Get <p>Loudness.</p> 
     * @return Loudness <p>Loudness.</p>
     */
    public Float getLoudness() {
        return this.Loudness;
    }

    /**
     * Set <p>Loudness.</p>
     * @param Loudness <p>Loudness.</p>
     */
    public void setLoudness(Float Loudness) {
        this.Loudness = Loudness;
    }

    /**
     * Get <p>Live subtitling template Id.</p> 
     * @return SubtitleTemplateId <p>Live subtitling template Id.</p>
     */
    public Long getSubtitleTemplateId() {
        return this.SubtitleTemplateId;
    }

    /**
     * Set <p>Live subtitling template Id.</p>
     * @param SubtitleTemplateId <p>Live subtitling template Id.</p>
     */
    public void setSubtitleTemplateId(Long SubtitleTemplateId) {
        this.SubtitleTemplateId = SubtitleTemplateId;
    }

    /**
     * Get <p>Whether to enable smart bitrate reduction. 1 indicates smart bitrate reduction. If smart bitrate reduction is enabled, AiTransCode = 1, Height = 0, VideoBitrate = 0, AdaptBitratePercent, and AudienceThreshold must be passed.</p> 
     * @return AudienceDrivenTranscode <p>Whether to enable smart bitrate reduction. 1 indicates smart bitrate reduction. If smart bitrate reduction is enabled, AiTransCode = 1, Height = 0, VideoBitrate = 0, AdaptBitratePercent, and AudienceThreshold must be passed.</p>
     */
    public Long getAudienceDrivenTranscode() {
        return this.AudienceDrivenTranscode;
    }

    /**
     * Set <p>Whether to enable smart bitrate reduction. 1 indicates smart bitrate reduction. If smart bitrate reduction is enabled, AiTransCode = 1, Height = 0, VideoBitrate = 0, AdaptBitratePercent, and AudienceThreshold must be passed.</p>
     * @param AudienceDrivenTranscode <p>Whether to enable smart bitrate reduction. 1 indicates smart bitrate reduction. If smart bitrate reduction is enabled, AiTransCode = 1, Height = 0, VideoBitrate = 0, AdaptBitratePercent, and AudienceThreshold must be passed.</p>
     */
    public void setAudienceDrivenTranscode(Long AudienceDrivenTranscode) {
        this.AudienceDrivenTranscode = AudienceDrivenTranscode;
    }

    /**
     * Get <p>Threshold of the number of viewers for smart bitrate reduction. This parameter is required when AudienceDrivenTranscode = 1.</p><p>Value range: [100, 1000000]</p> 
     * @return AudienceThreshold <p>Threshold of the number of viewers for smart bitrate reduction. This parameter is required when AudienceDrivenTranscode = 1.</p><p>Value range: [100, 1000000]</p>
     */
    public Long getAudienceThreshold() {
        return this.AudienceThreshold;
    }

    /**
     * Set <p>Threshold of the number of viewers for smart bitrate reduction. This parameter is required when AudienceDrivenTranscode = 1.</p><p>Value range: [100, 1000000]</p>
     * @param AudienceThreshold <p>Threshold of the number of viewers for smart bitrate reduction. This parameter is required when AudienceDrivenTranscode = 1.</p><p>Value range: [100, 1000000]</p>
     */
    public void setAudienceThreshold(Long AudienceThreshold) {
        this.AudienceThreshold = AudienceThreshold;
    }

    /**
     * Get <p>Audio sample rate, which controls the audio sampling frequency.</p><p>Unit: Hz</p><p>Only 44100 and 48000 are supported. 0 indicates that this item is not configured.</p> 
     * @return AudioSampleRate <p>Audio sample rate, which controls the audio sampling frequency.</p><p>Unit: Hz</p><p>Only 44100 and 48000 are supported. 0 indicates that this item is not configured.</p>
     */
    public Long getAudioSampleRate() {
        return this.AudioSampleRate;
    }

    /**
     * Set <p>Audio sample rate, which controls the audio sampling frequency.</p><p>Unit: Hz</p><p>Only 44100 and 48000 are supported. 0 indicates that this item is not configured.</p>
     * @param AudioSampleRate <p>Audio sample rate, which controls the audio sampling frequency.</p><p>Unit: Hz</p><p>Only 44100 and 48000 are supported. 0 indicates that this item is not configured.</p>
     */
    public void setAudioSampleRate(Long AudioSampleRate) {
        this.AudioSampleRate = AudioSampleRate;
    }

    /**
     * Get <p>Number of audio channels.</p><p>Unit: channel</p><p>1=mono, 2=stereo</p> 
     * @return AudioChannels <p>Number of audio channels.</p><p>Unit: channel</p><p>1=mono, 2=stereo</p>
     */
    public Long getAudioChannels() {
        return this.AudioChannels;
    }

    /**
     * Set <p>Number of audio channels.</p><p>Unit: channel</p><p>1=mono, 2=stereo</p>
     * @param AudioChannels <p>Number of audio channels.</p><p>Unit: channel</p><p>1=mono, 2=stereo</p>
     */
    public void setAudioChannels(Long AudioChannels) {
        this.AudioChannels = AudioChannels;
    }

    /**
     * Get <p>Whether to passthrough SEI information    </p><p>0=No, 1=Yes</p> 
     * @return PassthroughSEI <p>Whether to passthrough SEI information    </p><p>0=No, 1=Yes</p>
     */
    public Long getPassthroughSEI() {
        return this.PassthroughSEI;
    }

    /**
     * Set <p>Whether to passthrough SEI information    </p><p>0=No, 1=Yes</p>
     * @param PassthroughSEI <p>Whether to passthrough SEI information    </p><p>0=No, 1=Yes</p>
     */
    public void setPassthroughSEI(Long PassthroughSEI) {
        this.PassthroughSEI = PassthroughSEI;
    }

    /**
     * Get <p>Threshold of the duration to stop the stream when no one is watching</p><p>Unit: seconds</p><p>Value range: 15–86400. 0 indicates that this item is not configured. Only standard transcoding and TSC templates are supported. Adaptive bitrate templates do not support the transcoding stop duration.</p> 
     * @return IdleStopTime <p>Threshold of the duration to stop the stream when no one is watching</p><p>Unit: seconds</p><p>Value range: 15–86400. 0 indicates that this item is not configured. Only standard transcoding and TSC templates are supported. Adaptive bitrate templates do not support the transcoding stop duration.</p>
     */
    public Long getIdleStopTime() {
        return this.IdleStopTime;
    }

    /**
     * Set <p>Threshold of the duration to stop the stream when no one is watching</p><p>Unit: seconds</p><p>Value range: 15–86400. 0 indicates that this item is not configured. Only standard transcoding and TSC templates are supported. Adaptive bitrate templates do not support the transcoding stop duration.</p>
     * @param IdleStopTime <p>Threshold of the duration to stop the stream when no one is watching</p><p>Unit: seconds</p><p>Value range: 15–86400. 0 indicates that this item is not configured. Only standard transcoding and TSC templates are supported. Adaptive bitrate templates do not support the transcoding stop duration.</p>
     */
    public void setIdleStopTime(Long IdleStopTime) {
        this.IdleStopTime = IdleStopTime;
    }

    /**
     * Get <p>Maximum video bitrate</p><p>Value range: [101, 2000]</p><p>Unit: kbps</p> 
     * @return MaxVideoBitrate <p>Maximum video bitrate</p><p>Value range: [101, 2000]</p><p>Unit: kbps</p>
     */
    public Long getMaxVideoBitrate() {
        return this.MaxVideoBitrate;
    }

    /**
     * Set <p>Maximum video bitrate</p><p>Value range: [101, 2000]</p><p>Unit: kbps</p>
     * @param MaxVideoBitrate <p>Maximum video bitrate</p><p>Value range: [101, 2000]</p><p>Unit: kbps</p>
     */
    public void setMaxVideoBitrate(Long MaxVideoBitrate) {
        this.MaxVideoBitrate = MaxVideoBitrate;
    }

    public CreateLiveTranscodeTemplateRequest() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CreateLiveTranscodeTemplateRequest(CreateLiveTranscodeTemplateRequest source) {
        if (source.TemplateName != null) {
            this.TemplateName = new String(source.TemplateName);
        }
        if (source.VideoBitrate != null) {
            this.VideoBitrate = new Long(source.VideoBitrate);
        }
        if (source.Acodec != null) {
            this.Acodec = new String(source.Acodec);
        }
        if (source.AudioBitrate != null) {
            this.AudioBitrate = new Long(source.AudioBitrate);
        }
        if (source.Vcodec != null) {
            this.Vcodec = new String(source.Vcodec);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.NeedVideo != null) {
            this.NeedVideo = new Long(source.NeedVideo);
        }
        if (source.Width != null) {
            this.Width = new Long(source.Width);
        }
        if (source.NeedAudio != null) {
            this.NeedAudio = new Long(source.NeedAudio);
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
        if (source.Rotate != null) {
            this.Rotate = new Long(source.Rotate);
        }
        if (source.Profile != null) {
            this.Profile = new String(source.Profile);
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
        if (source.AiTransCode != null) {
            this.AiTransCode = new Long(source.AiTransCode);
        }
        if (source.AdaptBitratePercent != null) {
            this.AdaptBitratePercent = new Float(source.AdaptBitratePercent);
        }
        if (source.ShortEdgeAsHeight != null) {
            this.ShortEdgeAsHeight = new Long(source.ShortEdgeAsHeight);
        }
        if (source.DRMType != null) {
            this.DRMType = new String(source.DRMType);
        }
        if (source.DRMTracks != null) {
            this.DRMTracks = new String(source.DRMTracks);
        }
        if (source.IsAdaptiveBitRate != null) {
            this.IsAdaptiveBitRate = new Long(source.IsAdaptiveBitRate);
        }
        if (source.AdaptiveChildren != null) {
            this.AdaptiveChildren = new ChildTemplateInfo[source.AdaptiveChildren.length];
            for (int i = 0; i < source.AdaptiveChildren.length; i++) {
                this.AdaptiveChildren[i] = new ChildTemplateInfo(source.AdaptiveChildren[i]);
            }
        }
        if (source.HlsContainerFormat != null) {
            this.HlsContainerFormat = new String(source.HlsContainerFormat);
        }
        if (source.HlsMp4VideoCodecTag != null) {
            this.HlsMp4VideoCodecTag = new String(source.HlsMp4VideoCodecTag);
        }
        if (source.OpenFaceBlur != null) {
            this.OpenFaceBlur = new Long(source.OpenFaceBlur);
        }
        if (source.Loudness != null) {
            this.Loudness = new Float(source.Loudness);
        }
        if (source.SubtitleTemplateId != null) {
            this.SubtitleTemplateId = new Long(source.SubtitleTemplateId);
        }
        if (source.AudienceDrivenTranscode != null) {
            this.AudienceDrivenTranscode = new Long(source.AudienceDrivenTranscode);
        }
        if (source.AudienceThreshold != null) {
            this.AudienceThreshold = new Long(source.AudienceThreshold);
        }
        if (source.AudioSampleRate != null) {
            this.AudioSampleRate = new Long(source.AudioSampleRate);
        }
        if (source.AudioChannels != null) {
            this.AudioChannels = new Long(source.AudioChannels);
        }
        if (source.PassthroughSEI != null) {
            this.PassthroughSEI = new Long(source.PassthroughSEI);
        }
        if (source.IdleStopTime != null) {
            this.IdleStopTime = new Long(source.IdleStopTime);
        }
        if (source.MaxVideoBitrate != null) {
            this.MaxVideoBitrate = new Long(source.MaxVideoBitrate);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateName", this.TemplateName);
        this.setParamSimple(map, prefix + "VideoBitrate", this.VideoBitrate);
        this.setParamSimple(map, prefix + "Acodec", this.Acodec);
        this.setParamSimple(map, prefix + "AudioBitrate", this.AudioBitrate);
        this.setParamSimple(map, prefix + "Vcodec", this.Vcodec);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "NeedVideo", this.NeedVideo);
        this.setParamSimple(map, prefix + "Width", this.Width);
        this.setParamSimple(map, prefix + "NeedAudio", this.NeedAudio);
        this.setParamSimple(map, prefix + "Height", this.Height);
        this.setParamSimple(map, prefix + "Fps", this.Fps);
        this.setParamSimple(map, prefix + "Gop", this.Gop);
        this.setParamSimple(map, prefix + "Rotate", this.Rotate);
        this.setParamSimple(map, prefix + "Profile", this.Profile);
        this.setParamSimple(map, prefix + "BitrateToOrig", this.BitrateToOrig);
        this.setParamSimple(map, prefix + "HeightToOrig", this.HeightToOrig);
        this.setParamSimple(map, prefix + "FpsToOrig", this.FpsToOrig);
        this.setParamSimple(map, prefix + "AiTransCode", this.AiTransCode);
        this.setParamSimple(map, prefix + "AdaptBitratePercent", this.AdaptBitratePercent);
        this.setParamSimple(map, prefix + "ShortEdgeAsHeight", this.ShortEdgeAsHeight);
        this.setParamSimple(map, prefix + "DRMType", this.DRMType);
        this.setParamSimple(map, prefix + "DRMTracks", this.DRMTracks);
        this.setParamSimple(map, prefix + "IsAdaptiveBitRate", this.IsAdaptiveBitRate);
        this.setParamArrayObj(map, prefix + "AdaptiveChildren.", this.AdaptiveChildren);
        this.setParamSimple(map, prefix + "HlsContainerFormat", this.HlsContainerFormat);
        this.setParamSimple(map, prefix + "HlsMp4VideoCodecTag", this.HlsMp4VideoCodecTag);
        this.setParamSimple(map, prefix + "OpenFaceBlur", this.OpenFaceBlur);
        this.setParamSimple(map, prefix + "Loudness", this.Loudness);
        this.setParamSimple(map, prefix + "SubtitleTemplateId", this.SubtitleTemplateId);
        this.setParamSimple(map, prefix + "AudienceDrivenTranscode", this.AudienceDrivenTranscode);
        this.setParamSimple(map, prefix + "AudienceThreshold", this.AudienceThreshold);
        this.setParamSimple(map, prefix + "AudioSampleRate", this.AudioSampleRate);
        this.setParamSimple(map, prefix + "AudioChannels", this.AudioChannels);
        this.setParamSimple(map, prefix + "PassthroughSEI", this.PassthroughSEI);
        this.setParamSimple(map, prefix + "IdleStopTime", this.IdleStopTime);
        this.setParamSimple(map, prefix + "MaxVideoBitrate", this.MaxVideoBitrate);

    }
}

