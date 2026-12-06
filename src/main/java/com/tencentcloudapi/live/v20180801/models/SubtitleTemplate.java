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

public class SubtitleTemplate extends AbstractModel {

    /**
    * <p>Template ID. This parameter is not required when calling CreateSubtitleTemplate.<br>This parameter is required when calling ModifySubtitleTemplate.</p>
    */
    @SerializedName("TemplateId")
    @Expose
    private Long TemplateId;

    /**
    * <p>Template name. This parameter is required when calling CreateSubtitleTemplate. The prefix must be "subtitle", and the total name length must be 9–38 bytes.</p>
    */
    @SerializedName("TemplateName")
    @Expose
    private String TemplateName;

    /**
    * <p>Subtitle description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
    * <p>Font.</p>
    */
    @SerializedName("Font")
    @Expose
    private String Font;

    /**
    * <p>Font color.</p>
    */
    @SerializedName("FontColor")
    @Expose
    private String FontColor;

    /**
    * <p>Whether to display the background box. 0: No; 3: Yes.</p>
    */
    @SerializedName("DisplayBackgroundBox")
    @Expose
    private Long DisplayBackgroundBox;

    /**
    * <p>Horizontal distance.</p>
    */
    @SerializedName("XPositionPercent")
    @Expose
    private Long XPositionPercent;

    /**
    * <p>Vertical distance.</p>
    */
    @SerializedName("YPositionPercent")
    @Expose
    private Long YPositionPercent;

    /**
    * <p>Maximum number of display lines.</p>
    */
    @SerializedName("MaxLines")
    @Expose
    private Long MaxLines;

    /**
    * <p>Maximum number of characters per line.</p>
    */
    @SerializedName("MaxWordsPerLine")
    @Expose
    private Long MaxWordsPerLine;

    /**
    * <p>Preview content.</p>
    */
    @SerializedName("PreviewContent")
    @Expose
    private String PreviewContent;

    /**
    * <p>Preview window width.</p>
    */
    @SerializedName("PreviewWindowWidth")
    @Expose
    private Long PreviewWindowWidth;

    /**
    * <p>Preview window height.</p>
    */
    @SerializedName("PreviewWindowHeight")
    @Expose
    private Long PreviewWindowHeight;

    /**
    * <p>Background box color.</p>
    */
    @SerializedName("BackgroundBoxColor")
    @Expose
    private Long BackgroundBoxColor;

    /**
    * <p>Background box opacity. 0: Fully transparent; 100: Fully opaque.</p>
    */
    @SerializedName("BackgroundBoxAlpha")
    @Expose
    private Long BackgroundBoxAlpha;

    /**
    * <p>Language type of the audio/video source.<br>zh (Chinese), en (English), ja (Japanese), ko (Korean).</p>
    */
    @SerializedName("SourceLanguage")
    @Expose
    private String SourceLanguage;

    /**
    * <p>Target language.</p>
    */
    @SerializedName("TargetLanguage")
    @Expose
    private String [] TargetLanguage;

    /**
    * <p>int</p><p>Default value: 0</p><p>Mode. 0: Subtitles; 1: Subtitles + simultaneous interpretation.</p>
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
    * <p>Font of translated subtitles.</p>
    */
    @SerializedName("TranslateSubtitleFont")
    @Expose
    private String TranslateSubtitleFont;

    /**
    * <p>Color of the translated font.</p>
    */
    @SerializedName("TranslateSubtitleFontColor")
    @Expose
    private Long TranslateSubtitleFontColor;

    /**
    * <p>Subtitle display effect. 1: Delayed steady display; 2: Real-time dynamic display.</p>
    */
    @SerializedName("DisplayMode")
    @Expose
    private Long DisplayMode;

    /**
    * <p>Subtitle delayed display time, in milliseconds. This parameter takes effect only when display_mode is 1.</p>
    */
    @SerializedName("DelayTimeMS")
    @Expose
    private Long DelayTimeMS;

    /**
    * <p>Hot word ID.</p>
    */
    @SerializedName("HotWordsConfID")
    @Expose
    private Long HotWordsConfID;

    /**
    * <p>Terminology library id.</p>
    */
    @SerializedName("TermBaseConfID")
    @Expose
    private Long TermBaseConfID;

    /**
    * <p>Subtitle background type. 1: Preset style; 2: Custom upload.</p>
    */
    @SerializedName("BackgroundType")
    @Expose
    private Long BackgroundType;

    /**
    * <p>Width of the text box as a percentage of the total video width. Value range: 0-100.</p>
    */
    @SerializedName("TextBoxWidthPercent")
    @Expose
    private Long TextBoxWidthPercent;

    /**
    * <p>url of the background image, which is the address after the image is uploaded to cos.</p>
    */
    @SerializedName("BackgroudPicURL")
    @Expose
    private String BackgroudPicURL;

    /**
    * <p>Distance from the background image to the leftmost side of the subtitle content as a percentage of the total video width. Value range: -10000 to 10000.</p>
    */
    @SerializedName("BackgroundPicXPositionPercent")
    @Expose
    private Long BackgroundPicXPositionPercent;

    /**
    * <p>Distance from the background image to the top-left corner of the subtitle content as a percentage of the total video height. Value range: -10000 to 10000.</p>
    */
    @SerializedName("BackgroundPicYPositionPercent")
    @Expose
    private Long BackgroundPicYPositionPercent;

    /**
    * <p>Width of the background image as a percentage of the total subtitle width. Value range: 0-10000.</p>
    */
    @SerializedName("BackgroundPicWidthPercent")
    @Expose
    private Long BackgroundPicWidthPercent;

    /**
    * <p>Height of the background image as a percentage of the total subtitle height. Value range: 0-10000.</p>
    */
    @SerializedName("BackgroundPicHeightPercent")
    @Expose
    private Long BackgroundPicHeightPercent;

    /**
    * <p>Distance from the text box to the left side as a percentage of the total video width. Value range: 0-10000.</p>
    */
    @SerializedName("TextBoxXPositionPercent")
    @Expose
    private Long TextBoxXPositionPercent;

    /**
    * <p>Distance from the text box to the bottom as a percentage of the total video height. Value range: 0-10000.</p>
    */
    @SerializedName("TextBoxYPositionPercent")
    @Expose
    private Long TextBoxYPositionPercent;

    /**
    * <p>Real-time voice translation voice id. For specific values, refer to the list of voice ids supported by Tencent Cloud TTS. 1 represents the same voice.</p>
    */
    @SerializedName("AudioTranslationVoiceType")
    @Expose
    private Long AudioTranslationVoiceType;

    /**
    * <p>id of the bound moderation template</p><p>Default value: 0</p><p>The default value is 0, indicating that no moderation template is bound.</p>
    */
    @SerializedName("AuditConfId")
    @Expose
    private Long AuditConfId;

    /**
    * <p>biztype of the bound moderation template</p>
    */
    @SerializedName("AudioTextBizType")
    @Expose
    private String AudioTextBizType;

    /**
    * <p>Subtitle mode</p><p>Valid values:</p><ul><li>hardsub: embedded subtitles (hard subtitles, default)</li><li>softsub: sidecar subtitles (HLS + WebVTT)</li></ul><p>Default value: hardsub</p>
    */
    @SerializedName("Mode")
    @Expose
    private String Mode;

    /**
    * <p>Monolingual or bilingual option</p><p>Valid values:</p><ul><li>mono: monolingual subtitles</li><li>dual: bilingual subtitles</li></ul><p>Default value: mono</p>
    */
    @SerializedName("SubtitleLangType")
    @Expose
    private String SubtitleLangType;

    /**
     * Get <p>Template ID. This parameter is not required when calling CreateSubtitleTemplate.<br>This parameter is required when calling ModifySubtitleTemplate.</p> 
     * @return TemplateId <p>Template ID. This parameter is not required when calling CreateSubtitleTemplate.<br>This parameter is required when calling ModifySubtitleTemplate.</p>
     */
    public Long getTemplateId() {
        return this.TemplateId;
    }

    /**
     * Set <p>Template ID. This parameter is not required when calling CreateSubtitleTemplate.<br>This parameter is required when calling ModifySubtitleTemplate.</p>
     * @param TemplateId <p>Template ID. This parameter is not required when calling CreateSubtitleTemplate.<br>This parameter is required when calling ModifySubtitleTemplate.</p>
     */
    public void setTemplateId(Long TemplateId) {
        this.TemplateId = TemplateId;
    }

    /**
     * Get <p>Template name. This parameter is required when calling CreateSubtitleTemplate. The prefix must be "subtitle", and the total name length must be 9–38 bytes.</p> 
     * @return TemplateName <p>Template name. This parameter is required when calling CreateSubtitleTemplate. The prefix must be "subtitle", and the total name length must be 9–38 bytes.</p>
     */
    public String getTemplateName() {
        return this.TemplateName;
    }

    /**
     * Set <p>Template name. This parameter is required when calling CreateSubtitleTemplate. The prefix must be "subtitle", and the total name length must be 9–38 bytes.</p>
     * @param TemplateName <p>Template name. This parameter is required when calling CreateSubtitleTemplate. The prefix must be "subtitle", and the total name length must be 9–38 bytes.</p>
     */
    public void setTemplateName(String TemplateName) {
        this.TemplateName = TemplateName;
    }

    /**
     * Get <p>Subtitle description.</p> 
     * @return Description <p>Subtitle description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Subtitle description.</p>
     * @param Description <p>Subtitle description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    /**
     * Get <p>Font.</p> 
     * @return Font <p>Font.</p>
     */
    public String getFont() {
        return this.Font;
    }

    /**
     * Set <p>Font.</p>
     * @param Font <p>Font.</p>
     */
    public void setFont(String Font) {
        this.Font = Font;
    }

    /**
     * Get <p>Font color.</p> 
     * @return FontColor <p>Font color.</p>
     */
    public String getFontColor() {
        return this.FontColor;
    }

    /**
     * Set <p>Font color.</p>
     * @param FontColor <p>Font color.</p>
     */
    public void setFontColor(String FontColor) {
        this.FontColor = FontColor;
    }

    /**
     * Get <p>Whether to display the background box. 0: No; 3: Yes.</p> 
     * @return DisplayBackgroundBox <p>Whether to display the background box. 0: No; 3: Yes.</p>
     */
    public Long getDisplayBackgroundBox() {
        return this.DisplayBackgroundBox;
    }

    /**
     * Set <p>Whether to display the background box. 0: No; 3: Yes.</p>
     * @param DisplayBackgroundBox <p>Whether to display the background box. 0: No; 3: Yes.</p>
     */
    public void setDisplayBackgroundBox(Long DisplayBackgroundBox) {
        this.DisplayBackgroundBox = DisplayBackgroundBox;
    }

    /**
     * Get <p>Horizontal distance.</p> 
     * @return XPositionPercent <p>Horizontal distance.</p>
     */
    public Long getXPositionPercent() {
        return this.XPositionPercent;
    }

    /**
     * Set <p>Horizontal distance.</p>
     * @param XPositionPercent <p>Horizontal distance.</p>
     */
    public void setXPositionPercent(Long XPositionPercent) {
        this.XPositionPercent = XPositionPercent;
    }

    /**
     * Get <p>Vertical distance.</p> 
     * @return YPositionPercent <p>Vertical distance.</p>
     */
    public Long getYPositionPercent() {
        return this.YPositionPercent;
    }

    /**
     * Set <p>Vertical distance.</p>
     * @param YPositionPercent <p>Vertical distance.</p>
     */
    public void setYPositionPercent(Long YPositionPercent) {
        this.YPositionPercent = YPositionPercent;
    }

    /**
     * Get <p>Maximum number of display lines.</p> 
     * @return MaxLines <p>Maximum number of display lines.</p>
     */
    public Long getMaxLines() {
        return this.MaxLines;
    }

    /**
     * Set <p>Maximum number of display lines.</p>
     * @param MaxLines <p>Maximum number of display lines.</p>
     */
    public void setMaxLines(Long MaxLines) {
        this.MaxLines = MaxLines;
    }

    /**
     * Get <p>Maximum number of characters per line.</p> 
     * @return MaxWordsPerLine <p>Maximum number of characters per line.</p>
     */
    public Long getMaxWordsPerLine() {
        return this.MaxWordsPerLine;
    }

    /**
     * Set <p>Maximum number of characters per line.</p>
     * @param MaxWordsPerLine <p>Maximum number of characters per line.</p>
     */
    public void setMaxWordsPerLine(Long MaxWordsPerLine) {
        this.MaxWordsPerLine = MaxWordsPerLine;
    }

    /**
     * Get <p>Preview content.</p> 
     * @return PreviewContent <p>Preview content.</p>
     */
    public String getPreviewContent() {
        return this.PreviewContent;
    }

    /**
     * Set <p>Preview content.</p>
     * @param PreviewContent <p>Preview content.</p>
     */
    public void setPreviewContent(String PreviewContent) {
        this.PreviewContent = PreviewContent;
    }

    /**
     * Get <p>Preview window width.</p> 
     * @return PreviewWindowWidth <p>Preview window width.</p>
     */
    public Long getPreviewWindowWidth() {
        return this.PreviewWindowWidth;
    }

    /**
     * Set <p>Preview window width.</p>
     * @param PreviewWindowWidth <p>Preview window width.</p>
     */
    public void setPreviewWindowWidth(Long PreviewWindowWidth) {
        this.PreviewWindowWidth = PreviewWindowWidth;
    }

    /**
     * Get <p>Preview window height.</p> 
     * @return PreviewWindowHeight <p>Preview window height.</p>
     */
    public Long getPreviewWindowHeight() {
        return this.PreviewWindowHeight;
    }

    /**
     * Set <p>Preview window height.</p>
     * @param PreviewWindowHeight <p>Preview window height.</p>
     */
    public void setPreviewWindowHeight(Long PreviewWindowHeight) {
        this.PreviewWindowHeight = PreviewWindowHeight;
    }

    /**
     * Get <p>Background box color.</p> 
     * @return BackgroundBoxColor <p>Background box color.</p>
     */
    public Long getBackgroundBoxColor() {
        return this.BackgroundBoxColor;
    }

    /**
     * Set <p>Background box color.</p>
     * @param BackgroundBoxColor <p>Background box color.</p>
     */
    public void setBackgroundBoxColor(Long BackgroundBoxColor) {
        this.BackgroundBoxColor = BackgroundBoxColor;
    }

    /**
     * Get <p>Background box opacity. 0: Fully transparent; 100: Fully opaque.</p> 
     * @return BackgroundBoxAlpha <p>Background box opacity. 0: Fully transparent; 100: Fully opaque.</p>
     */
    public Long getBackgroundBoxAlpha() {
        return this.BackgroundBoxAlpha;
    }

    /**
     * Set <p>Background box opacity. 0: Fully transparent; 100: Fully opaque.</p>
     * @param BackgroundBoxAlpha <p>Background box opacity. 0: Fully transparent; 100: Fully opaque.</p>
     */
    public void setBackgroundBoxAlpha(Long BackgroundBoxAlpha) {
        this.BackgroundBoxAlpha = BackgroundBoxAlpha;
    }

    /**
     * Get <p>Language type of the audio/video source.<br>zh (Chinese), en (English), ja (Japanese), ko (Korean).</p> 
     * @return SourceLanguage <p>Language type of the audio/video source.<br>zh (Chinese), en (English), ja (Japanese), ko (Korean).</p>
     */
    public String getSourceLanguage() {
        return this.SourceLanguage;
    }

    /**
     * Set <p>Language type of the audio/video source.<br>zh (Chinese), en (English), ja (Japanese), ko (Korean).</p>
     * @param SourceLanguage <p>Language type of the audio/video source.<br>zh (Chinese), en (English), ja (Japanese), ko (Korean).</p>
     */
    public void setSourceLanguage(String SourceLanguage) {
        this.SourceLanguage = SourceLanguage;
    }

    /**
     * Get <p>Target language.</p> 
     * @return TargetLanguage <p>Target language.</p>
     */
    public String [] getTargetLanguage() {
        return this.TargetLanguage;
    }

    /**
     * Set <p>Target language.</p>
     * @param TargetLanguage <p>Target language.</p>
     */
    public void setTargetLanguage(String [] TargetLanguage) {
        this.TargetLanguage = TargetLanguage;
    }

    /**
     * Get <p>int</p><p>Default value: 0</p><p>Mode. 0: Subtitles; 1: Subtitles + simultaneous interpretation.</p> 
     * @return Type <p>int</p><p>Default value: 0</p><p>Mode. 0: Subtitles; 1: Subtitles + simultaneous interpretation.</p>
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set <p>int</p><p>Default value: 0</p><p>Mode. 0: Subtitles; 1: Subtitles + simultaneous interpretation.</p>
     * @param Type <p>int</p><p>Default value: 0</p><p>Mode. 0: Subtitles; 1: Subtitles + simultaneous interpretation.</p>
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Font of translated subtitles.</p> 
     * @return TranslateSubtitleFont <p>Font of translated subtitles.</p>
     */
    public String getTranslateSubtitleFont() {
        return this.TranslateSubtitleFont;
    }

    /**
     * Set <p>Font of translated subtitles.</p>
     * @param TranslateSubtitleFont <p>Font of translated subtitles.</p>
     */
    public void setTranslateSubtitleFont(String TranslateSubtitleFont) {
        this.TranslateSubtitleFont = TranslateSubtitleFont;
    }

    /**
     * Get <p>Color of the translated font.</p> 
     * @return TranslateSubtitleFontColor <p>Color of the translated font.</p>
     */
    public Long getTranslateSubtitleFontColor() {
        return this.TranslateSubtitleFontColor;
    }

    /**
     * Set <p>Color of the translated font.</p>
     * @param TranslateSubtitleFontColor <p>Color of the translated font.</p>
     */
    public void setTranslateSubtitleFontColor(Long TranslateSubtitleFontColor) {
        this.TranslateSubtitleFontColor = TranslateSubtitleFontColor;
    }

    /**
     * Get <p>Subtitle display effect. 1: Delayed steady display; 2: Real-time dynamic display.</p> 
     * @return DisplayMode <p>Subtitle display effect. 1: Delayed steady display; 2: Real-time dynamic display.</p>
     */
    public Long getDisplayMode() {
        return this.DisplayMode;
    }

    /**
     * Set <p>Subtitle display effect. 1: Delayed steady display; 2: Real-time dynamic display.</p>
     * @param DisplayMode <p>Subtitle display effect. 1: Delayed steady display; 2: Real-time dynamic display.</p>
     */
    public void setDisplayMode(Long DisplayMode) {
        this.DisplayMode = DisplayMode;
    }

    /**
     * Get <p>Subtitle delayed display time, in milliseconds. This parameter takes effect only when display_mode is 1.</p> 
     * @return DelayTimeMS <p>Subtitle delayed display time, in milliseconds. This parameter takes effect only when display_mode is 1.</p>
     */
    public Long getDelayTimeMS() {
        return this.DelayTimeMS;
    }

    /**
     * Set <p>Subtitle delayed display time, in milliseconds. This parameter takes effect only when display_mode is 1.</p>
     * @param DelayTimeMS <p>Subtitle delayed display time, in milliseconds. This parameter takes effect only when display_mode is 1.</p>
     */
    public void setDelayTimeMS(Long DelayTimeMS) {
        this.DelayTimeMS = DelayTimeMS;
    }

    /**
     * Get <p>Hot word ID.</p> 
     * @return HotWordsConfID <p>Hot word ID.</p>
     */
    public Long getHotWordsConfID() {
        return this.HotWordsConfID;
    }

    /**
     * Set <p>Hot word ID.</p>
     * @param HotWordsConfID <p>Hot word ID.</p>
     */
    public void setHotWordsConfID(Long HotWordsConfID) {
        this.HotWordsConfID = HotWordsConfID;
    }

    /**
     * Get <p>Terminology library id.</p> 
     * @return TermBaseConfID <p>Terminology library id.</p>
     */
    public Long getTermBaseConfID() {
        return this.TermBaseConfID;
    }

    /**
     * Set <p>Terminology library id.</p>
     * @param TermBaseConfID <p>Terminology library id.</p>
     */
    public void setTermBaseConfID(Long TermBaseConfID) {
        this.TermBaseConfID = TermBaseConfID;
    }

    /**
     * Get <p>Subtitle background type. 1: Preset style; 2: Custom upload.</p> 
     * @return BackgroundType <p>Subtitle background type. 1: Preset style; 2: Custom upload.</p>
     */
    public Long getBackgroundType() {
        return this.BackgroundType;
    }

    /**
     * Set <p>Subtitle background type. 1: Preset style; 2: Custom upload.</p>
     * @param BackgroundType <p>Subtitle background type. 1: Preset style; 2: Custom upload.</p>
     */
    public void setBackgroundType(Long BackgroundType) {
        this.BackgroundType = BackgroundType;
    }

    /**
     * Get <p>Width of the text box as a percentage of the total video width. Value range: 0-100.</p> 
     * @return TextBoxWidthPercent <p>Width of the text box as a percentage of the total video width. Value range: 0-100.</p>
     */
    public Long getTextBoxWidthPercent() {
        return this.TextBoxWidthPercent;
    }

    /**
     * Set <p>Width of the text box as a percentage of the total video width. Value range: 0-100.</p>
     * @param TextBoxWidthPercent <p>Width of the text box as a percentage of the total video width. Value range: 0-100.</p>
     */
    public void setTextBoxWidthPercent(Long TextBoxWidthPercent) {
        this.TextBoxWidthPercent = TextBoxWidthPercent;
    }

    /**
     * Get <p>url of the background image, which is the address after the image is uploaded to cos.</p> 
     * @return BackgroudPicURL <p>url of the background image, which is the address after the image is uploaded to cos.</p>
     */
    public String getBackgroudPicURL() {
        return this.BackgroudPicURL;
    }

    /**
     * Set <p>url of the background image, which is the address after the image is uploaded to cos.</p>
     * @param BackgroudPicURL <p>url of the background image, which is the address after the image is uploaded to cos.</p>
     */
    public void setBackgroudPicURL(String BackgroudPicURL) {
        this.BackgroudPicURL = BackgroudPicURL;
    }

    /**
     * Get <p>Distance from the background image to the leftmost side of the subtitle content as a percentage of the total video width. Value range: -10000 to 10000.</p> 
     * @return BackgroundPicXPositionPercent <p>Distance from the background image to the leftmost side of the subtitle content as a percentage of the total video width. Value range: -10000 to 10000.</p>
     */
    public Long getBackgroundPicXPositionPercent() {
        return this.BackgroundPicXPositionPercent;
    }

    /**
     * Set <p>Distance from the background image to the leftmost side of the subtitle content as a percentage of the total video width. Value range: -10000 to 10000.</p>
     * @param BackgroundPicXPositionPercent <p>Distance from the background image to the leftmost side of the subtitle content as a percentage of the total video width. Value range: -10000 to 10000.</p>
     */
    public void setBackgroundPicXPositionPercent(Long BackgroundPicXPositionPercent) {
        this.BackgroundPicXPositionPercent = BackgroundPicXPositionPercent;
    }

    /**
     * Get <p>Distance from the background image to the top-left corner of the subtitle content as a percentage of the total video height. Value range: -10000 to 10000.</p> 
     * @return BackgroundPicYPositionPercent <p>Distance from the background image to the top-left corner of the subtitle content as a percentage of the total video height. Value range: -10000 to 10000.</p>
     */
    public Long getBackgroundPicYPositionPercent() {
        return this.BackgroundPicYPositionPercent;
    }

    /**
     * Set <p>Distance from the background image to the top-left corner of the subtitle content as a percentage of the total video height. Value range: -10000 to 10000.</p>
     * @param BackgroundPicYPositionPercent <p>Distance from the background image to the top-left corner of the subtitle content as a percentage of the total video height. Value range: -10000 to 10000.</p>
     */
    public void setBackgroundPicYPositionPercent(Long BackgroundPicYPositionPercent) {
        this.BackgroundPicYPositionPercent = BackgroundPicYPositionPercent;
    }

    /**
     * Get <p>Width of the background image as a percentage of the total subtitle width. Value range: 0-10000.</p> 
     * @return BackgroundPicWidthPercent <p>Width of the background image as a percentage of the total subtitle width. Value range: 0-10000.</p>
     */
    public Long getBackgroundPicWidthPercent() {
        return this.BackgroundPicWidthPercent;
    }

    /**
     * Set <p>Width of the background image as a percentage of the total subtitle width. Value range: 0-10000.</p>
     * @param BackgroundPicWidthPercent <p>Width of the background image as a percentage of the total subtitle width. Value range: 0-10000.</p>
     */
    public void setBackgroundPicWidthPercent(Long BackgroundPicWidthPercent) {
        this.BackgroundPicWidthPercent = BackgroundPicWidthPercent;
    }

    /**
     * Get <p>Height of the background image as a percentage of the total subtitle height. Value range: 0-10000.</p> 
     * @return BackgroundPicHeightPercent <p>Height of the background image as a percentage of the total subtitle height. Value range: 0-10000.</p>
     */
    public Long getBackgroundPicHeightPercent() {
        return this.BackgroundPicHeightPercent;
    }

    /**
     * Set <p>Height of the background image as a percentage of the total subtitle height. Value range: 0-10000.</p>
     * @param BackgroundPicHeightPercent <p>Height of the background image as a percentage of the total subtitle height. Value range: 0-10000.</p>
     */
    public void setBackgroundPicHeightPercent(Long BackgroundPicHeightPercent) {
        this.BackgroundPicHeightPercent = BackgroundPicHeightPercent;
    }

    /**
     * Get <p>Distance from the text box to the left side as a percentage of the total video width. Value range: 0-10000.</p> 
     * @return TextBoxXPositionPercent <p>Distance from the text box to the left side as a percentage of the total video width. Value range: 0-10000.</p>
     */
    public Long getTextBoxXPositionPercent() {
        return this.TextBoxXPositionPercent;
    }

    /**
     * Set <p>Distance from the text box to the left side as a percentage of the total video width. Value range: 0-10000.</p>
     * @param TextBoxXPositionPercent <p>Distance from the text box to the left side as a percentage of the total video width. Value range: 0-10000.</p>
     */
    public void setTextBoxXPositionPercent(Long TextBoxXPositionPercent) {
        this.TextBoxXPositionPercent = TextBoxXPositionPercent;
    }

    /**
     * Get <p>Distance from the text box to the bottom as a percentage of the total video height. Value range: 0-10000.</p> 
     * @return TextBoxYPositionPercent <p>Distance from the text box to the bottom as a percentage of the total video height. Value range: 0-10000.</p>
     */
    public Long getTextBoxYPositionPercent() {
        return this.TextBoxYPositionPercent;
    }

    /**
     * Set <p>Distance from the text box to the bottom as a percentage of the total video height. Value range: 0-10000.</p>
     * @param TextBoxYPositionPercent <p>Distance from the text box to the bottom as a percentage of the total video height. Value range: 0-10000.</p>
     */
    public void setTextBoxYPositionPercent(Long TextBoxYPositionPercent) {
        this.TextBoxYPositionPercent = TextBoxYPositionPercent;
    }

    /**
     * Get <p>Real-time voice translation voice id. For specific values, refer to the list of voice ids supported by Tencent Cloud TTS. 1 represents the same voice.</p> 
     * @return AudioTranslationVoiceType <p>Real-time voice translation voice id. For specific values, refer to the list of voice ids supported by Tencent Cloud TTS. 1 represents the same voice.</p>
     */
    public Long getAudioTranslationVoiceType() {
        return this.AudioTranslationVoiceType;
    }

    /**
     * Set <p>Real-time voice translation voice id. For specific values, refer to the list of voice ids supported by Tencent Cloud TTS. 1 represents the same voice.</p>
     * @param AudioTranslationVoiceType <p>Real-time voice translation voice id. For specific values, refer to the list of voice ids supported by Tencent Cloud TTS. 1 represents the same voice.</p>
     */
    public void setAudioTranslationVoiceType(Long AudioTranslationVoiceType) {
        this.AudioTranslationVoiceType = AudioTranslationVoiceType;
    }

    /**
     * Get <p>id of the bound moderation template</p><p>Default value: 0</p><p>The default value is 0, indicating that no moderation template is bound.</p> 
     * @return AuditConfId <p>id of the bound moderation template</p><p>Default value: 0</p><p>The default value is 0, indicating that no moderation template is bound.</p>
     */
    public Long getAuditConfId() {
        return this.AuditConfId;
    }

    /**
     * Set <p>id of the bound moderation template</p><p>Default value: 0</p><p>The default value is 0, indicating that no moderation template is bound.</p>
     * @param AuditConfId <p>id of the bound moderation template</p><p>Default value: 0</p><p>The default value is 0, indicating that no moderation template is bound.</p>
     */
    public void setAuditConfId(Long AuditConfId) {
        this.AuditConfId = AuditConfId;
    }

    /**
     * Get <p>biztype of the bound moderation template</p> 
     * @return AudioTextBizType <p>biztype of the bound moderation template</p>
     */
    public String getAudioTextBizType() {
        return this.AudioTextBizType;
    }

    /**
     * Set <p>biztype of the bound moderation template</p>
     * @param AudioTextBizType <p>biztype of the bound moderation template</p>
     */
    public void setAudioTextBizType(String AudioTextBizType) {
        this.AudioTextBizType = AudioTextBizType;
    }

    /**
     * Get <p>Subtitle mode</p><p>Valid values:</p><ul><li>hardsub: embedded subtitles (hard subtitles, default)</li><li>softsub: sidecar subtitles (HLS + WebVTT)</li></ul><p>Default value: hardsub</p> 
     * @return Mode <p>Subtitle mode</p><p>Valid values:</p><ul><li>hardsub: embedded subtitles (hard subtitles, default)</li><li>softsub: sidecar subtitles (HLS + WebVTT)</li></ul><p>Default value: hardsub</p>
     */
    public String getMode() {
        return this.Mode;
    }

    /**
     * Set <p>Subtitle mode</p><p>Valid values:</p><ul><li>hardsub: embedded subtitles (hard subtitles, default)</li><li>softsub: sidecar subtitles (HLS + WebVTT)</li></ul><p>Default value: hardsub</p>
     * @param Mode <p>Subtitle mode</p><p>Valid values:</p><ul><li>hardsub: embedded subtitles (hard subtitles, default)</li><li>softsub: sidecar subtitles (HLS + WebVTT)</li></ul><p>Default value: hardsub</p>
     */
    public void setMode(String Mode) {
        this.Mode = Mode;
    }

    /**
     * Get <p>Monolingual or bilingual option</p><p>Valid values:</p><ul><li>mono: monolingual subtitles</li><li>dual: bilingual subtitles</li></ul><p>Default value: mono</p> 
     * @return SubtitleLangType <p>Monolingual or bilingual option</p><p>Valid values:</p><ul><li>mono: monolingual subtitles</li><li>dual: bilingual subtitles</li></ul><p>Default value: mono</p>
     */
    public String getSubtitleLangType() {
        return this.SubtitleLangType;
    }

    /**
     * Set <p>Monolingual or bilingual option</p><p>Valid values:</p><ul><li>mono: monolingual subtitles</li><li>dual: bilingual subtitles</li></ul><p>Default value: mono</p>
     * @param SubtitleLangType <p>Monolingual or bilingual option</p><p>Valid values:</p><ul><li>mono: monolingual subtitles</li><li>dual: bilingual subtitles</li></ul><p>Default value: mono</p>
     */
    public void setSubtitleLangType(String SubtitleLangType) {
        this.SubtitleLangType = SubtitleLangType;
    }

    public SubtitleTemplate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public SubtitleTemplate(SubtitleTemplate source) {
        if (source.TemplateId != null) {
            this.TemplateId = new Long(source.TemplateId);
        }
        if (source.TemplateName != null) {
            this.TemplateName = new String(source.TemplateName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
        if (source.Font != null) {
            this.Font = new String(source.Font);
        }
        if (source.FontColor != null) {
            this.FontColor = new String(source.FontColor);
        }
        if (source.DisplayBackgroundBox != null) {
            this.DisplayBackgroundBox = new Long(source.DisplayBackgroundBox);
        }
        if (source.XPositionPercent != null) {
            this.XPositionPercent = new Long(source.XPositionPercent);
        }
        if (source.YPositionPercent != null) {
            this.YPositionPercent = new Long(source.YPositionPercent);
        }
        if (source.MaxLines != null) {
            this.MaxLines = new Long(source.MaxLines);
        }
        if (source.MaxWordsPerLine != null) {
            this.MaxWordsPerLine = new Long(source.MaxWordsPerLine);
        }
        if (source.PreviewContent != null) {
            this.PreviewContent = new String(source.PreviewContent);
        }
        if (source.PreviewWindowWidth != null) {
            this.PreviewWindowWidth = new Long(source.PreviewWindowWidth);
        }
        if (source.PreviewWindowHeight != null) {
            this.PreviewWindowHeight = new Long(source.PreviewWindowHeight);
        }
        if (source.BackgroundBoxColor != null) {
            this.BackgroundBoxColor = new Long(source.BackgroundBoxColor);
        }
        if (source.BackgroundBoxAlpha != null) {
            this.BackgroundBoxAlpha = new Long(source.BackgroundBoxAlpha);
        }
        if (source.SourceLanguage != null) {
            this.SourceLanguage = new String(source.SourceLanguage);
        }
        if (source.TargetLanguage != null) {
            this.TargetLanguage = new String[source.TargetLanguage.length];
            for (int i = 0; i < source.TargetLanguage.length; i++) {
                this.TargetLanguage[i] = new String(source.TargetLanguage[i]);
            }
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
        if (source.TranslateSubtitleFont != null) {
            this.TranslateSubtitleFont = new String(source.TranslateSubtitleFont);
        }
        if (source.TranslateSubtitleFontColor != null) {
            this.TranslateSubtitleFontColor = new Long(source.TranslateSubtitleFontColor);
        }
        if (source.DisplayMode != null) {
            this.DisplayMode = new Long(source.DisplayMode);
        }
        if (source.DelayTimeMS != null) {
            this.DelayTimeMS = new Long(source.DelayTimeMS);
        }
        if (source.HotWordsConfID != null) {
            this.HotWordsConfID = new Long(source.HotWordsConfID);
        }
        if (source.TermBaseConfID != null) {
            this.TermBaseConfID = new Long(source.TermBaseConfID);
        }
        if (source.BackgroundType != null) {
            this.BackgroundType = new Long(source.BackgroundType);
        }
        if (source.TextBoxWidthPercent != null) {
            this.TextBoxWidthPercent = new Long(source.TextBoxWidthPercent);
        }
        if (source.BackgroudPicURL != null) {
            this.BackgroudPicURL = new String(source.BackgroudPicURL);
        }
        if (source.BackgroundPicXPositionPercent != null) {
            this.BackgroundPicXPositionPercent = new Long(source.BackgroundPicXPositionPercent);
        }
        if (source.BackgroundPicYPositionPercent != null) {
            this.BackgroundPicYPositionPercent = new Long(source.BackgroundPicYPositionPercent);
        }
        if (source.BackgroundPicWidthPercent != null) {
            this.BackgroundPicWidthPercent = new Long(source.BackgroundPicWidthPercent);
        }
        if (source.BackgroundPicHeightPercent != null) {
            this.BackgroundPicHeightPercent = new Long(source.BackgroundPicHeightPercent);
        }
        if (source.TextBoxXPositionPercent != null) {
            this.TextBoxXPositionPercent = new Long(source.TextBoxXPositionPercent);
        }
        if (source.TextBoxYPositionPercent != null) {
            this.TextBoxYPositionPercent = new Long(source.TextBoxYPositionPercent);
        }
        if (source.AudioTranslationVoiceType != null) {
            this.AudioTranslationVoiceType = new Long(source.AudioTranslationVoiceType);
        }
        if (source.AuditConfId != null) {
            this.AuditConfId = new Long(source.AuditConfId);
        }
        if (source.AudioTextBizType != null) {
            this.AudioTextBizType = new String(source.AudioTextBizType);
        }
        if (source.Mode != null) {
            this.Mode = new String(source.Mode);
        }
        if (source.SubtitleLangType != null) {
            this.SubtitleLangType = new String(source.SubtitleLangType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TemplateId", this.TemplateId);
        this.setParamSimple(map, prefix + "TemplateName", this.TemplateName);
        this.setParamSimple(map, prefix + "Description", this.Description);
        this.setParamSimple(map, prefix + "Font", this.Font);
        this.setParamSimple(map, prefix + "FontColor", this.FontColor);
        this.setParamSimple(map, prefix + "DisplayBackgroundBox", this.DisplayBackgroundBox);
        this.setParamSimple(map, prefix + "XPositionPercent", this.XPositionPercent);
        this.setParamSimple(map, prefix + "YPositionPercent", this.YPositionPercent);
        this.setParamSimple(map, prefix + "MaxLines", this.MaxLines);
        this.setParamSimple(map, prefix + "MaxWordsPerLine", this.MaxWordsPerLine);
        this.setParamSimple(map, prefix + "PreviewContent", this.PreviewContent);
        this.setParamSimple(map, prefix + "PreviewWindowWidth", this.PreviewWindowWidth);
        this.setParamSimple(map, prefix + "PreviewWindowHeight", this.PreviewWindowHeight);
        this.setParamSimple(map, prefix + "BackgroundBoxColor", this.BackgroundBoxColor);
        this.setParamSimple(map, prefix + "BackgroundBoxAlpha", this.BackgroundBoxAlpha);
        this.setParamSimple(map, prefix + "SourceLanguage", this.SourceLanguage);
        this.setParamArraySimple(map, prefix + "TargetLanguage.", this.TargetLanguage);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "TranslateSubtitleFont", this.TranslateSubtitleFont);
        this.setParamSimple(map, prefix + "TranslateSubtitleFontColor", this.TranslateSubtitleFontColor);
        this.setParamSimple(map, prefix + "DisplayMode", this.DisplayMode);
        this.setParamSimple(map, prefix + "DelayTimeMS", this.DelayTimeMS);
        this.setParamSimple(map, prefix + "HotWordsConfID", this.HotWordsConfID);
        this.setParamSimple(map, prefix + "TermBaseConfID", this.TermBaseConfID);
        this.setParamSimple(map, prefix + "BackgroundType", this.BackgroundType);
        this.setParamSimple(map, prefix + "TextBoxWidthPercent", this.TextBoxWidthPercent);
        this.setParamSimple(map, prefix + "BackgroudPicURL", this.BackgroudPicURL);
        this.setParamSimple(map, prefix + "BackgroundPicXPositionPercent", this.BackgroundPicXPositionPercent);
        this.setParamSimple(map, prefix + "BackgroundPicYPositionPercent", this.BackgroundPicYPositionPercent);
        this.setParamSimple(map, prefix + "BackgroundPicWidthPercent", this.BackgroundPicWidthPercent);
        this.setParamSimple(map, prefix + "BackgroundPicHeightPercent", this.BackgroundPicHeightPercent);
        this.setParamSimple(map, prefix + "TextBoxXPositionPercent", this.TextBoxXPositionPercent);
        this.setParamSimple(map, prefix + "TextBoxYPositionPercent", this.TextBoxYPositionPercent);
        this.setParamSimple(map, prefix + "AudioTranslationVoiceType", this.AudioTranslationVoiceType);
        this.setParamSimple(map, prefix + "AuditConfId", this.AuditConfId);
        this.setParamSimple(map, prefix + "AudioTextBizType", this.AudioTextBizType);
        this.setParamSimple(map, prefix + "Mode", this.Mode);
        this.setParamSimple(map, prefix + "SubtitleLangType", this.SubtitleLangType);

    }
}

