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

public class MediaAiAnalysisFrameTagItem extends AbstractModel {

    /**
    * Frame-by-frame label name.
    */
    @SerializedName("Tag")
    @Expose
    private String Tag;

    /**
    * List of categories for the frame-by-frame label name. CategorySet.N represents the (N+1)th level category.
For example, if Tag is "tower", CategorySet contains two elements: CategorySet.0 is "scene", and CategorySet.1 is "building", indicating that the frame-by-frame label is "tower", with the level-1 category being "scene" and the level-2 category being "building".
    */
    @SerializedName("CategorySet")
    @Expose
    private String [] CategorySet;

    /**
    * Confidence score of the frame-by-frame label. Valid values: 0–100.
    */
    @SerializedName("Confidence")
    @Expose
    private Float Confidence;

    /**
     * Get Frame-by-frame label name. 
     * @return Tag Frame-by-frame label name.
     */
    public String getTag() {
        return this.Tag;
    }

    /**
     * Set Frame-by-frame label name.
     * @param Tag Frame-by-frame label name.
     */
    public void setTag(String Tag) {
        this.Tag = Tag;
    }

    /**
     * Get List of categories for the frame-by-frame label name. CategorySet.N represents the (N+1)th level category.
For example, if Tag is "tower", CategorySet contains two elements: CategorySet.0 is "scene", and CategorySet.1 is "building", indicating that the frame-by-frame label is "tower", with the level-1 category being "scene" and the level-2 category being "building". 
     * @return CategorySet List of categories for the frame-by-frame label name. CategorySet.N represents the (N+1)th level category.
For example, if Tag is "tower", CategorySet contains two elements: CategorySet.0 is "scene", and CategorySet.1 is "building", indicating that the frame-by-frame label is "tower", with the level-1 category being "scene" and the level-2 category being "building".
     */
    public String [] getCategorySet() {
        return this.CategorySet;
    }

    /**
     * Set List of categories for the frame-by-frame label name. CategorySet.N represents the (N+1)th level category.
For example, if Tag is "tower", CategorySet contains two elements: CategorySet.0 is "scene", and CategorySet.1 is "building", indicating that the frame-by-frame label is "tower", with the level-1 category being "scene" and the level-2 category being "building".
     * @param CategorySet List of categories for the frame-by-frame label name. CategorySet.N represents the (N+1)th level category.
For example, if Tag is "tower", CategorySet contains two elements: CategorySet.0 is "scene", and CategorySet.1 is "building", indicating that the frame-by-frame label is "tower", with the level-1 category being "scene" and the level-2 category being "building".
     */
    public void setCategorySet(String [] CategorySet) {
        this.CategorySet = CategorySet;
    }

    /**
     * Get Confidence score of the frame-by-frame label. Valid values: 0–100. 
     * @return Confidence Confidence score of the frame-by-frame label. Valid values: 0–100.
     */
    public Float getConfidence() {
        return this.Confidence;
    }

    /**
     * Set Confidence score of the frame-by-frame label. Valid values: 0–100.
     * @param Confidence Confidence score of the frame-by-frame label. Valid values: 0–100.
     */
    public void setConfidence(Float Confidence) {
        this.Confidence = Confidence;
    }

    public MediaAiAnalysisFrameTagItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public MediaAiAnalysisFrameTagItem(MediaAiAnalysisFrameTagItem source) {
        if (source.Tag != null) {
            this.Tag = new String(source.Tag);
        }
        if (source.CategorySet != null) {
            this.CategorySet = new String[source.CategorySet.length];
            for (int i = 0; i < source.CategorySet.length; i++) {
                this.CategorySet[i] = new String(source.CategorySet[i]);
            }
        }
        if (source.Confidence != null) {
            this.Confidence = new Float(source.Confidence);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Tag", this.Tag);
        this.setParamArraySimple(map, prefix + "CategorySet.", this.CategorySet);
        this.setParamSimple(map, prefix + "Confidence", this.Confidence);

    }
}

