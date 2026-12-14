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

public class MediaContentReviewSegmentItem extends AbstractModel {

    /**
    * Offset time of the start of the suspected segment, in seconds.
    */
    @SerializedName("StartTimeOffset")
    @Expose
    private Float StartTimeOffset;

    /**
    * Offset time of the end of the suspected segment, in seconds.
    */
    @SerializedName("EndTimeOffset")
    @Expose
    private Float EndTimeOffset;

    /**
    * Score of the suspected segment involving objectionable information.
    */
    @SerializedName("Confidence")
    @Expose
    private Float Confidence;

    /**
    * Result label of the suspected segment involving objectionable information.
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * Suggestion for the suspected segment identified as involving objectionable information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
    */
    @SerializedName("Suggestion")
    @Expose
    private String Suggestion;

    /**
    * URL of the suspected image (the image will not be stored permanently. It will be deleted at
 The image will be deleted after PicUrlExpireTime).
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * This field is deprecated. Use PicUrlExpireTime instead.
    */
    @SerializedName("PicUrlExpireTimeStamp")
    @Expose
    private Long PicUrlExpireTimeStamp;

    /**
    * Expiration time of the suspected image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
    */
    @SerializedName("PicUrlExpireTime")
    @Expose
    private String PicUrlExpireTime;

    /**
     * Get Offset time of the start of the suspected segment, in seconds. 
     * @return StartTimeOffset Offset time of the start of the suspected segment, in seconds.
     */
    public Float getStartTimeOffset() {
        return this.StartTimeOffset;
    }

    /**
     * Set Offset time of the start of the suspected segment, in seconds.
     * @param StartTimeOffset Offset time of the start of the suspected segment, in seconds.
     */
    public void setStartTimeOffset(Float StartTimeOffset) {
        this.StartTimeOffset = StartTimeOffset;
    }

    /**
     * Get Offset time of the end of the suspected segment, in seconds. 
     * @return EndTimeOffset Offset time of the end of the suspected segment, in seconds.
     */
    public Float getEndTimeOffset() {
        return this.EndTimeOffset;
    }

    /**
     * Set Offset time of the end of the suspected segment, in seconds.
     * @param EndTimeOffset Offset time of the end of the suspected segment, in seconds.
     */
    public void setEndTimeOffset(Float EndTimeOffset) {
        this.EndTimeOffset = EndTimeOffset;
    }

    /**
     * Get Score of the suspected segment involving objectionable information. 
     * @return Confidence Score of the suspected segment involving objectionable information.
     */
    public Float getConfidence() {
        return this.Confidence;
    }

    /**
     * Set Score of the suspected segment involving objectionable information.
     * @param Confidence Score of the suspected segment involving objectionable information.
     */
    public void setConfidence(Float Confidence) {
        this.Confidence = Confidence;
    }

    /**
     * Get Result label of the suspected segment involving objectionable information. 
     * @return Label Result label of the suspected segment involving objectionable information.
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set Result label of the suspected segment involving objectionable information.
     * @param Label Result label of the suspected segment involving objectionable information.
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get Suggestion for the suspected segment identified as involving objectionable information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li> 
     * @return Suggestion Suggestion for the suspected segment identified as involving objectionable information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
     */
    public String getSuggestion() {
        return this.Suggestion;
    }

    /**
     * Set Suggestion for the suspected segment identified as involving objectionable information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
     * @param Suggestion Suggestion for the suspected segment identified as involving objectionable information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
     */
    public void setSuggestion(String Suggestion) {
        this.Suggestion = Suggestion;
    }

    /**
     * Get URL of the suspected image (the image will not be stored permanently. It will be deleted at
 The image will be deleted after PicUrlExpireTime). 
     * @return Url URL of the suspected image (the image will not be stored permanently. It will be deleted at
 The image will be deleted after PicUrlExpireTime).
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set URL of the suspected image (the image will not be stored permanently. It will be deleted at
 The image will be deleted after PicUrlExpireTime).
     * @param Url URL of the suspected image (the image will not be stored permanently. It will be deleted at
 The image will be deleted after PicUrlExpireTime).
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    /**
     * Get This field is deprecated. Use PicUrlExpireTime instead. 
     * @return PicUrlExpireTimeStamp This field is deprecated. Use PicUrlExpireTime instead.
     * @deprecated
     */
    @Deprecated
    public Long getPicUrlExpireTimeStamp() {
        return this.PicUrlExpireTimeStamp;
    }

    /**
     * Set This field is deprecated. Use PicUrlExpireTime instead.
     * @param PicUrlExpireTimeStamp This field is deprecated. Use PicUrlExpireTime instead.
     * @deprecated
     */
    @Deprecated
    public void setPicUrlExpireTimeStamp(Long PicUrlExpireTimeStamp) {
        this.PicUrlExpireTimeStamp = PicUrlExpireTimeStamp;
    }

    /**
     * Get Expiration time of the suspected image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I). 
     * @return PicUrlExpireTime Expiration time of the suspected image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public String getPicUrlExpireTime() {
        return this.PicUrlExpireTime;
    }

    /**
     * Set Expiration time of the suspected image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     * @param PicUrlExpireTime Expiration time of the suspected image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public void setPicUrlExpireTime(String PicUrlExpireTime) {
        this.PicUrlExpireTime = PicUrlExpireTime;
    }

    public MediaContentReviewSegmentItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MediaContentReviewSegmentItem(MediaContentReviewSegmentItem source) {
        if (source.StartTimeOffset != null) {
            this.StartTimeOffset = new Float(source.StartTimeOffset);
        }
        if (source.EndTimeOffset != null) {
            this.EndTimeOffset = new Float(source.EndTimeOffset);
        }
        if (source.Confidence != null) {
            this.Confidence = new Float(source.Confidence);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Suggestion != null) {
            this.Suggestion = new String(source.Suggestion);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.PicUrlExpireTimeStamp != null) {
            this.PicUrlExpireTimeStamp = new Long(source.PicUrlExpireTimeStamp);
        }
        if (source.PicUrlExpireTime != null) {
            this.PicUrlExpireTime = new String(source.PicUrlExpireTime);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "StartTimeOffset", this.StartTimeOffset);
        this.setParamSimple(map, prefix + "EndTimeOffset", this.EndTimeOffset);
        this.setParamSimple(map, prefix + "Confidence", this.Confidence);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Suggestion", this.Suggestion);
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamSimple(map, prefix + "PicUrlExpireTimeStamp", this.PicUrlExpireTimeStamp);
        this.setParamSimple(map, prefix + "PicUrlExpireTime", this.PicUrlExpireTime);

    }
}

