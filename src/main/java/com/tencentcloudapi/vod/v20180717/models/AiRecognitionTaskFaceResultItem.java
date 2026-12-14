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

public class AiRecognitionTaskFaceResultItem extends AbstractModel {

    /**
    * Unique ID of the person.
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * Type of the person library, indicating which person library the recognized person comes from:
<li>Default: default person library;</li>
<li>UserDefine: user-defined character library.</li>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * Character name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Result set of segments where the character appears.
    */
    @SerializedName("SegmentSet")
    @Expose
    private AiRecognitionTaskFaceSegmentItem [] SegmentSet;

    /**
     * Get Unique ID of the person. 
     * @return Id Unique ID of the person.
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set Unique ID of the person.
     * @param Id Unique ID of the person.
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get Type of the person library, indicating which person library the recognized person comes from:
<li>Default: default person library;</li>
<li>UserDefine: user-defined character library.</li> 
     * @return Type Type of the person library, indicating which person library the recognized person comes from:
<li>Default: default person library;</li>
<li>UserDefine: user-defined character library.</li>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set Type of the person library, indicating which person library the recognized person comes from:
<li>Default: default person library;</li>
<li>UserDefine: user-defined character library.</li>
     * @param Type Type of the person library, indicating which person library the recognized person comes from:
<li>Default: default person library;</li>
<li>UserDefine: user-defined character library.</li>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get Character name. 
     * @return Name Character name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Character name.
     * @param Name Character name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Result set of segments where the character appears. 
     * @return SegmentSet Result set of segments where the character appears.
     */
    public AiRecognitionTaskFaceSegmentItem [] getSegmentSet() {
        return this.SegmentSet;
    }

    /**
     * Set Result set of segments where the character appears.
     * @param SegmentSet Result set of segments where the character appears.
     */
    public void setSegmentSet(AiRecognitionTaskFaceSegmentItem [] SegmentSet) {
        this.SegmentSet = SegmentSet;
    }

    public AiRecognitionTaskFaceResultItem() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AiRecognitionTaskFaceResultItem(AiRecognitionTaskFaceResultItem source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.SegmentSet != null) {
            this.SegmentSet = new AiRecognitionTaskFaceSegmentItem[source.SegmentSet.length];
            for (int i = 0; i < source.SegmentSet.length; i++) {
                this.SegmentSet[i] = new AiRecognitionTaskFaceSegmentItem(source.SegmentSet[i]);
            }
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamArrayObj(map, prefix + "SegmentSet.", this.SegmentSet);

    }
}

