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
package com.tencentcloudapi.databuddy.v20260715.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EdgeRelationVO extends AbstractModel {

    /**
    * Source field name.
    */
    @SerializedName("SourceNodeColName")
    @Expose
    private String SourceNodeColName;

    /**
    * Target field name.
    */
    @SerializedName("TargetNodeColName")
    @Expose
    private String TargetNodeColName;

    /**
    * Relationship type.
    */
    @SerializedName("RelationType")
    @Expose
    private String RelationType;

    /**
     * Get Source field name. 
     * @return SourceNodeColName Source field name.
     */
    public String getSourceNodeColName() {
        return this.SourceNodeColName;
    }

    /**
     * Set Source field name.
     * @param SourceNodeColName Source field name.
     */
    public void setSourceNodeColName(String SourceNodeColName) {
        this.SourceNodeColName = SourceNodeColName;
    }

    /**
     * Get Target field name. 
     * @return TargetNodeColName Target field name.
     */
    public String getTargetNodeColName() {
        return this.TargetNodeColName;
    }

    /**
     * Set Target field name.
     * @param TargetNodeColName Target field name.
     */
    public void setTargetNodeColName(String TargetNodeColName) {
        this.TargetNodeColName = TargetNodeColName;
    }

    /**
     * Get Relationship type. 
     * @return RelationType Relationship type.
     */
    public String getRelationType() {
        return this.RelationType;
    }

    /**
     * Set Relationship type.
     * @param RelationType Relationship type.
     */
    public void setRelationType(String RelationType) {
        this.RelationType = RelationType;
    }

    public EdgeRelationVO() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EdgeRelationVO(EdgeRelationVO source) {
        if (source.SourceNodeColName != null) {
            this.SourceNodeColName = new String(source.SourceNodeColName);
        }
        if (source.TargetNodeColName != null) {
            this.TargetNodeColName = new String(source.TargetNodeColName);
        }
        if (source.RelationType != null) {
            this.RelationType = new String(source.RelationType);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SourceNodeColName", this.SourceNodeColName);
        this.setParamSimple(map, prefix + "TargetNodeColName", this.TargetNodeColName);
        this.setParamSimple(map, prefix + "RelationType", this.RelationType);

    }
}

