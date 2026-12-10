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

public class Tag extends AbstractModel {

    /**
    * Name.
    */
    @SerializedName("Name")
    @Expose
    private String Name;

    /**
    * Value.
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * Tag type. Refer to the LabelType enum: 0=Unknown, 1=Governance tag, 2=Custom tag, 3=Attribute tag, 4=Desensitization tag.
    */
    @SerializedName("Type")
    @Expose
    private Long Type;

    /**
     * Get Name. 
     * @return Name Name.
     */
    public String getName() {
        return this.Name;
    }

    /**
     * Set Name.
     * @param Name Name.
     */
    public void setName(String Name) {
        this.Name = Name;
    }

    /**
     * Get Value. 
     * @return Value Value.
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set Value.
     * @param Value Value.
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get Tag type. Refer to the LabelType enum: 0=Unknown, 1=Governance tag, 2=Custom tag, 3=Attribute tag, 4=Desensitization tag. 
     * @return Type Tag type. Refer to the LabelType enum: 0=Unknown, 1=Governance tag, 2=Custom tag, 3=Attribute tag, 4=Desensitization tag.
     */
    public Long getType() {
        return this.Type;
    }

    /**
     * Set Tag type. Refer to the LabelType enum: 0=Unknown, 1=Governance tag, 2=Custom tag, 3=Attribute tag, 4=Desensitization tag.
     * @param Type Tag type. Refer to the LabelType enum: 0=Unknown, 1=Governance tag, 2=Custom tag, 3=Attribute tag, 4=Desensitization tag.
     */
    public void setType(Long Type) {
        this.Type = Type;
    }

    public Tag() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public Tag(Tag source) {
        if (source.Name != null) {
            this.Name = new String(source.Name);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.Type != null) {
            this.Type = new Long(source.Type);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Name", this.Name);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Type", this.Type);

    }
}

