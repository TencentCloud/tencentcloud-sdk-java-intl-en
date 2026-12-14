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

public class MediaContentReviewPoliticalSegmentItem extends AbstractModel {

    /**
    * Offset time of the start of the suspect segment, in seconds.
    */
    @SerializedName("StartTimeOffset")
    @Expose
    private Float StartTimeOffset;

    /**
    * Offset time of the end of the suspect segment, in seconds.
    */
    @SerializedName("EndTimeOffset")
    @Expose
    private Float EndTimeOffset;

    /**
    * Score of the suspect segment.
    */
    @SerializedName("Confidence")
    @Expose
    private Float Confidence;

    /**
    * Suggested result for the suspect segment involving inappropriate information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
    */
    @SerializedName("Suggestion")
    @Expose
    private String Suggestion;

    /**
    * Name of the icon involving inappropriate information or violations.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Result label for the suspect segment involving inappropriate information. Mapping between the LabelSet parameter in the audio/video moderation template [task control parameters for frames involving inappropriate information](https://www.tencentcloud.com/document/api/266/31773?from_cn_redirect=1#PoliticalImgReviewTemplateInfo) and the valid values of this parameter:
violation_photo:
<li>violation_photo: Violating icon.</li>
politician:
<li>nation_politician: National leader.</li>
<li>province_politician: Provincial or ministerial leader.</li>
<li>bureau_politician: Bureau-level leader.</li>
<li>county_politician: County-level leader.</li>
<li>rural_politician: Township-level leader.</li>
<li>sensitive_politician: Person related to violations.</li>
<li>foreign_politician: Foreign leader.</li>
entertainment:
<li>sensitive_entertainment: Entertainment celebrity related to violations.</li>
sport:
<li>sensitive_sport: Sports figure related to violations.</li>
entrepreneur:
<li>sensitive_entrepreneur: Business figure related to violations.</li>
scholar:
<li>sensitive_scholar: Education scholar related to violations.</li>
celebrity:
<li>sensitive_celebrity: Celebrity related to violations.</li>
<li>historical_celebrity: Historical celebrity.</li>
military:
<li>sensitive_military: Person related to violations.</li>
    */
    @SerializedName("Label")
    @Expose
    private String Label;

    /**
    * URL of the suspicious image. (Images are not stored permanently.
 The image will be deleted after PicUrlExpireTime.)
    */
    @SerializedName("Url")
    @Expose
    private String Url;

    /**
    * Coordinates of the area where inappropriate information or violation icons appear, in pixels. [x1, y1, x2, y2] represents the coordinates of the upper-left corner and lower-right corner.
    */
    @SerializedName("AreaCoordSet")
    @Expose
    private Long [] AreaCoordSet;

    /**
    * This field is deprecated. Use PicUrlExpireTime instead.
    */
    @SerializedName("PicUrlExpireTimeStamp")
    @Expose
    private Long PicUrlExpireTimeStamp;

    /**
    * Expiration time of the suspicious image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
    */
    @SerializedName("PicUrlExpireTime")
    @Expose
    private String PicUrlExpireTime;

    /**
     * Get Offset time of the start of the suspect segment, in seconds. 
     * @return StartTimeOffset Offset time of the start of the suspect segment, in seconds.
     */
    public Float getStartTimeOffset() {
        return this.StartTimeOffset;
    }

    /**
     * Set Offset time of the start of the suspect segment, in seconds.
     * @param StartTimeOffset Offset time of the start of the suspect segment, in seconds.
     */
    public void setStartTimeOffset(Float StartTimeOffset) {
        this.StartTimeOffset = StartTimeOffset;
    }

    /**
     * Get Offset time of the end of the suspect segment, in seconds. 
     * @return EndTimeOffset Offset time of the end of the suspect segment, in seconds.
     */
    public Float getEndTimeOffset() {
        return this.EndTimeOffset;
    }

    /**
     * Set Offset time of the end of the suspect segment, in seconds.
     * @param EndTimeOffset Offset time of the end of the suspect segment, in seconds.
     */
    public void setEndTimeOffset(Float EndTimeOffset) {
        this.EndTimeOffset = EndTimeOffset;
    }

    /**
     * Get Score of the suspect segment. 
     * @return Confidence Score of the suspect segment.
     */
    public Float getConfidence() {
        return this.Confidence;
    }

    /**
     * Set Score of the suspect segment.
     * @param Confidence Score of the suspect segment.
     */
    public void setConfidence(Float Confidence) {
        this.Confidence = Confidence;
    }

    /**
     * Get Suggested result for the suspect segment involving inappropriate information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li> 
     * @return Suggestion Suggested result for the suspect segment involving inappropriate information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
     */
    public String getSuggestion() {
        return this.Suggestion;
    }

    /**
     * Set Suggested result for the suspect segment involving inappropriate information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
     * @param Suggestion Suggested result for the suspect segment involving inappropriate information. Valid values:
<li>pass.</li>
<li>review.</li>
<li>block.</li>
     */
    public void setSuggestion(String Suggestion) {
        this.Suggestion = Suggestion;
    }

    /**
     * Get Name of the icon involving inappropriate information or violations. 
     * @return Name Name of the icon involving inappropriate information or violations.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Name of the icon involving inappropriate information or violations.
     * @param Name Name of the icon involving inappropriate information or violations.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Result label for the suspect segment involving inappropriate information. Mapping between the LabelSet parameter in the audio/video moderation template [task control parameters for frames involving inappropriate information](https://www.tencentcloud.com/document/api/266/31773?from_cn_redirect=1#PoliticalImgReviewTemplateInfo) and the valid values of this parameter:
violation_photo:
<li>violation_photo: Violating icon.</li>
politician:
<li>nation_politician: National leader.</li>
<li>province_politician: Provincial or ministerial leader.</li>
<li>bureau_politician: Bureau-level leader.</li>
<li>county_politician: County-level leader.</li>
<li>rural_politician: Township-level leader.</li>
<li>sensitive_politician: Person related to violations.</li>
<li>foreign_politician: Foreign leader.</li>
entertainment:
<li>sensitive_entertainment: Entertainment celebrity related to violations.</li>
sport:
<li>sensitive_sport: Sports figure related to violations.</li>
entrepreneur:
<li>sensitive_entrepreneur: Business figure related to violations.</li>
scholar:
<li>sensitive_scholar: Education scholar related to violations.</li>
celebrity:
<li>sensitive_celebrity: Celebrity related to violations.</li>
<li>historical_celebrity: Historical celebrity.</li>
military:
<li>sensitive_military: Person related to violations.</li> 
     * @return Label Result label for the suspect segment involving inappropriate information. Mapping between the LabelSet parameter in the audio/video moderation template [task control parameters for frames involving inappropriate information](https://www.tencentcloud.com/document/api/266/31773?from_cn_redirect=1#PoliticalImgReviewTemplateInfo) and the valid values of this parameter:
violation_photo:
<li>violation_photo: Violating icon.</li>
politician:
<li>nation_politician: National leader.</li>
<li>province_politician: Provincial or ministerial leader.</li>
<li>bureau_politician: Bureau-level leader.</li>
<li>county_politician: County-level leader.</li>
<li>rural_politician: Township-level leader.</li>
<li>sensitive_politician: Person related to violations.</li>
<li>foreign_politician: Foreign leader.</li>
entertainment:
<li>sensitive_entertainment: Entertainment celebrity related to violations.</li>
sport:
<li>sensitive_sport: Sports figure related to violations.</li>
entrepreneur:
<li>sensitive_entrepreneur: Business figure related to violations.</li>
scholar:
<li>sensitive_scholar: Education scholar related to violations.</li>
celebrity:
<li>sensitive_celebrity: Celebrity related to violations.</li>
<li>historical_celebrity: Historical celebrity.</li>
military:
<li>sensitive_military: Person related to violations.</li>
     */
    public String getLabel() {
        return this.Label;
    }

    /**
     * Set Result label for the suspect segment involving inappropriate information. Mapping between the LabelSet parameter in the audio/video moderation template [task control parameters for frames involving inappropriate information](https://www.tencentcloud.com/document/api/266/31773?from_cn_redirect=1#PoliticalImgReviewTemplateInfo) and the valid values of this parameter:
violation_photo:
<li>violation_photo: Violating icon.</li>
politician:
<li>nation_politician: National leader.</li>
<li>province_politician: Provincial or ministerial leader.</li>
<li>bureau_politician: Bureau-level leader.</li>
<li>county_politician: County-level leader.</li>
<li>rural_politician: Township-level leader.</li>
<li>sensitive_politician: Person related to violations.</li>
<li>foreign_politician: Foreign leader.</li>
entertainment:
<li>sensitive_entertainment: Entertainment celebrity related to violations.</li>
sport:
<li>sensitive_sport: Sports figure related to violations.</li>
entrepreneur:
<li>sensitive_entrepreneur: Business figure related to violations.</li>
scholar:
<li>sensitive_scholar: Education scholar related to violations.</li>
celebrity:
<li>sensitive_celebrity: Celebrity related to violations.</li>
<li>historical_celebrity: Historical celebrity.</li>
military:
<li>sensitive_military: Person related to violations.</li>
     * @param Label Result label for the suspect segment involving inappropriate information. Mapping between the LabelSet parameter in the audio/video moderation template [task control parameters for frames involving inappropriate information](https://www.tencentcloud.com/document/api/266/31773?from_cn_redirect=1#PoliticalImgReviewTemplateInfo) and the valid values of this parameter:
violation_photo:
<li>violation_photo: Violating icon.</li>
politician:
<li>nation_politician: National leader.</li>
<li>province_politician: Provincial or ministerial leader.</li>
<li>bureau_politician: Bureau-level leader.</li>
<li>county_politician: County-level leader.</li>
<li>rural_politician: Township-level leader.</li>
<li>sensitive_politician: Person related to violations.</li>
<li>foreign_politician: Foreign leader.</li>
entertainment:
<li>sensitive_entertainment: Entertainment celebrity related to violations.</li>
sport:
<li>sensitive_sport: Sports figure related to violations.</li>
entrepreneur:
<li>sensitive_entrepreneur: Business figure related to violations.</li>
scholar:
<li>sensitive_scholar: Education scholar related to violations.</li>
celebrity:
<li>sensitive_celebrity: Celebrity related to violations.</li>
<li>historical_celebrity: Historical celebrity.</li>
military:
<li>sensitive_military: Person related to violations.</li>
     */
    public void setLabel(String Label) {
        this.Label = Label;
    }

    /**
     * Get URL of the suspicious image. (Images are not stored permanently.
 The image will be deleted after PicUrlExpireTime.) 
     * @return Url URL of the suspicious image. (Images are not stored permanently.
 The image will be deleted after PicUrlExpireTime.)
     */
    public String getUrl() {
        return this.Url;
    }

    /**
     * Set URL of the suspicious image. (Images are not stored permanently.
 The image will be deleted after PicUrlExpireTime.)
     * @param Url URL of the suspicious image. (Images are not stored permanently.
 The image will be deleted after PicUrlExpireTime.)
     */
    public void setUrl(String Url) {
        this.Url = Url;
    }

    /**
     * Get Coordinates of the area where inappropriate information or violation icons appear, in pixels. [x1, y1, x2, y2] represents the coordinates of the upper-left corner and lower-right corner. 
     * @return AreaCoordSet Coordinates of the area where inappropriate information or violation icons appear, in pixels. [x1, y1, x2, y2] represents the coordinates of the upper-left corner and lower-right corner.
     */
    public Long [] getAreaCoordSet() {
        return this.AreaCoordSet;
    }

    /**
     * Set Coordinates of the area where inappropriate information or violation icons appear, in pixels. [x1, y1, x2, y2] represents the coordinates of the upper-left corner and lower-right corner.
     * @param AreaCoordSet Coordinates of the area where inappropriate information or violation icons appear, in pixels. [x1, y1, x2, y2] represents the coordinates of the upper-left corner and lower-right corner.
     */
    public void setAreaCoordSet(Long [] AreaCoordSet) {
        this.AreaCoordSet = AreaCoordSet;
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
     * Get Expiration time of the suspicious image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I). 
     * @return PicUrlExpireTime Expiration time of the suspicious image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public String getPicUrlExpireTime() {
        return this.PicUrlExpireTime;
    }

    /**
     * Set Expiration time of the suspicious image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     * @param PicUrlExpireTime Expiration time of the suspicious image URL, in [ISO date format](https://www.tencentcloud.com/document/product/266/11732?from_cn_redirect=1#I).
     */
    public void setPicUrlExpireTime(String PicUrlExpireTime) {
        this.PicUrlExpireTime = PicUrlExpireTime;
    }

    public MediaContentReviewPoliticalSegmentItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MediaContentReviewPoliticalSegmentItem(MediaContentReviewPoliticalSegmentItem source) {
        if (source.StartTimeOffset != null) {
            this.StartTimeOffset = new Float(source.StartTimeOffset);
        }
        if (source.EndTimeOffset != null) {
            this.EndTimeOffset = new Float(source.EndTimeOffset);
        }
        if (source.Confidence != null) {
            this.Confidence = new Float(source.Confidence);
        }
        if (source.Suggestion != null) {
            this.Suggestion = new String(source.Suggestion);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Label != null) {
            this.Label = new String(source.Label);
        }
        if (source.Url != null) {
            this.Url = new String(source.Url);
        }
        if (source.AreaCoordSet != null) {
            this.AreaCoordSet = new Long[source.AreaCoordSet.length];
            for (int i = 0; i < source.AreaCoordSet.length; i++) {
                this.AreaCoordSet[i] = new Long(source.AreaCoordSet[i]);
            }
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
        this.setParamSimple(map, prefix + "Suggestion", this.Suggestion);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Label", this.Label);
        this.setParamSimple(map, prefix + "Url", this.Url);
        this.setParamArraySimple(map, prefix + "AreaCoordSet.", this.AreaCoordSet);
        this.setParamSimple(map, prefix + "PicUrlExpireTimeStamp", this.PicUrlExpireTimeStamp);
        this.setParamSimple(map, prefix + "PicUrlExpireTime", this.PicUrlExpireTime);

    }
}

