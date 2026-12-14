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

public class LocationUpdate extends AbstractModel {

    /**
    * Update type. Valid values: modify_location_name, modify_location_comment, and modify_location_properties.
    */
    @SerializedName("UpdateType")
    @Expose
    private String UpdateType;

    /**
    * New note. This parameter is optional and is used when UpdateType is modify_location_comment.
    */
    @SerializedName("NewComment")
    @Expose
    private String NewComment;

    /**
    * List of property key-value pairs to add or modify. This parameter is optional and is used when UpdateType is modify_location_properties.
    */
    @SerializedName("SetProperties")
    @Expose
    private KVPair [] SetProperties;

    /**
    * List of property keys to remove. This parameter is optional and is used when UpdateType is modify_location_properties.
    */
    @SerializedName("RemoveProperties")
    @Expose
    private String [] RemoveProperties;

    /**
    * New name. This parameter is optional and is used when UpdateType is modify_location_name.
    */
    @SerializedName("NewName")
    @Expose
    private String NewName;

    /**
     * Get Update type. Valid values: modify_location_name, modify_location_comment, and modify_location_properties. 
     * @return UpdateType Update type. Valid values: modify_location_name, modify_location_comment, and modify_location_properties.
     */
    public String getUpdateType() {
        return this.UpdateType;
    }

    /**
     * Set Update type. Valid values: modify_location_name, modify_location_comment, and modify_location_properties.
     * @param UpdateType Update type. Valid values: modify_location_name, modify_location_comment, and modify_location_properties.
     */
    public void setUpdateType(String UpdateType) {
        this.UpdateType = UpdateType;
    }

    /**
     * Get New note. This parameter is optional and is used when UpdateType is modify_location_comment. 
     * @return NewComment New note. This parameter is optional and is used when UpdateType is modify_location_comment.
     */
    public String getNewComment() {
        return this.NewComment;
    }

    /**
     * Set New note. This parameter is optional and is used when UpdateType is modify_location_comment.
     * @param NewComment New note. This parameter is optional and is used when UpdateType is modify_location_comment.
     */
    public void setNewComment(String NewComment) {
        this.NewComment = NewComment;
    }

    /**
     * Get List of property key-value pairs to add or modify. This parameter is optional and is used when UpdateType is modify_location_properties. 
     * @return SetProperties List of property key-value pairs to add or modify. This parameter is optional and is used when UpdateType is modify_location_properties.
     */
    public KVPair [] getSetProperties() {
        return this.SetProperties;
    }

    /**
     * Set List of property key-value pairs to add or modify. This parameter is optional and is used when UpdateType is modify_location_properties.
     * @param SetProperties List of property key-value pairs to add or modify. This parameter is optional and is used when UpdateType is modify_location_properties.
     */
    public void setSetProperties(KVPair [] SetProperties) {
        this.SetProperties = SetProperties;
    }

    /**
     * Get List of property keys to remove. This parameter is optional and is used when UpdateType is modify_location_properties. 
     * @return RemoveProperties List of property keys to remove. This parameter is optional and is used when UpdateType is modify_location_properties.
     */
    public String [] getRemoveProperties() {
        return this.RemoveProperties;
    }

    /**
     * Set List of property keys to remove. This parameter is optional and is used when UpdateType is modify_location_properties.
     * @param RemoveProperties List of property keys to remove. This parameter is optional and is used when UpdateType is modify_location_properties.
     */
    public void setRemoveProperties(String [] RemoveProperties) {
        this.RemoveProperties = RemoveProperties;
    }

    /**
     * Get New name. This parameter is optional and is used when UpdateType is modify_location_name. 
     * @return NewName New name. This parameter is optional and is used when UpdateType is modify_location_name.
     */
    public String getNewName() {
        return this.NewName;
    }

    /**
     * Set New name. This parameter is optional and is used when UpdateType is modify_location_name.
     * @param NewName New name. This parameter is optional and is used when UpdateType is modify_location_name.
     */
    public void setNewName(String NewName) {
        this.NewName = NewName;
    }

    public LocationUpdate() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public LocationUpdate(LocationUpdate source) {
        if (source.UpdateType != null) {
            this.UpdateType = new String(source.UpdateType);
        }
        if (source.NewComment != null) {
            this.NewComment = new String(source.NewComment);
        }
        if (source.SetProperties != null) {
            this.SetProperties = new KVPair[source.SetProperties.length];
            for (int i = 0; i < source.SetProperties.length; i++) {
                this.SetProperties[i] = new KVPair(source.SetProperties[i]);
            }
        }
        if (source.RemoveProperties != null) {
            this.RemoveProperties = new String[source.RemoveProperties.length];
            for (int i = 0; i < source.RemoveProperties.length; i++) {
                this.RemoveProperties[i] = new String(source.RemoveProperties[i]);
            }
        }
        if (source.NewName != null) {
            this.NewName = new String(source.NewName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "UpdateType", this.UpdateType);
        this.setParamSimple(map, prefix + "NewComment", this.NewComment);
        this.setParamArrayObj(map, prefix + "SetProperties.", this.SetProperties);
        this.setParamArraySimple(map, prefix + "RemoveProperties.", this.RemoveProperties);
        this.setParamSimple(map, prefix + "NewName", this.NewName);

    }
}

