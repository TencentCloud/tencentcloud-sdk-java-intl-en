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
package com.tencentcloudapi.makers.v20261113.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class EnvironmentVariableInput extends AbstractModel {

    /**
    * <p>Environment variable ID. Only used by ModifyEnvironment: Passing the ID of an existing variable modifies the variable by ID (the Key can be changed). CreateEnvironment ignores this field</p>
    */
    @SerializedName("Id")
    @Expose
    private Long Id;

    /**
    * <p>Variable name, up to 255 characters, and must be unique within the same request</p>
    */
    @SerializedName("Key")
    @Expose
    private String Key;

    /**
    * <p>Variable value, up to 1,000 characters</p>
    */
    @SerializedName("Value")
    @Expose
    private String Value;

    /**
    * <p>Remarks, up to 255 characters</p>
    */
    @SerializedName("Comment")
    @Expose
    private String Comment;

    /**
     * Get <p>Environment variable ID. Only used by ModifyEnvironment: Passing the ID of an existing variable modifies the variable by ID (the Key can be changed). CreateEnvironment ignores this field</p> 
     * @return Id <p>Environment variable ID. Only used by ModifyEnvironment: Passing the ID of an existing variable modifies the variable by ID (the Key can be changed). CreateEnvironment ignores this field</p>
     */
    public Long getId() {
        return this.Id;
    }

    /**
     * Set <p>Environment variable ID. Only used by ModifyEnvironment: Passing the ID of an existing variable modifies the variable by ID (the Key can be changed). CreateEnvironment ignores this field</p>
     * @param Id <p>Environment variable ID. Only used by ModifyEnvironment: Passing the ID of an existing variable modifies the variable by ID (the Key can be changed). CreateEnvironment ignores this field</p>
     */
    public void setId(Long Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Variable name, up to 255 characters, and must be unique within the same request</p> 
     * @return Key <p>Variable name, up to 255 characters, and must be unique within the same request</p>
     */
    public String getKey() {
        return this.Key;
    }

    /**
     * Set <p>Variable name, up to 255 characters, and must be unique within the same request</p>
     * @param Key <p>Variable name, up to 255 characters, and must be unique within the same request</p>
     */
    public void setKey(String Key) {
        this.Key = Key;
    }

    /**
     * Get <p>Variable value, up to 1,000 characters</p> 
     * @return Value <p>Variable value, up to 1,000 characters</p>
     */
    public String getValue() {
        return this.Value;
    }

    /**
     * Set <p>Variable value, up to 1,000 characters</p>
     * @param Value <p>Variable value, up to 1,000 characters</p>
     */
    public void setValue(String Value) {
        this.Value = Value;
    }

    /**
     * Get <p>Remarks, up to 255 characters</p> 
     * @return Comment <p>Remarks, up to 255 characters</p>
     */
    public String getComment() {
        return this.Comment;
    }

    /**
     * Set <p>Remarks, up to 255 characters</p>
     * @param Comment <p>Remarks, up to 255 characters</p>
     */
    public void setComment(String Comment) {
        this.Comment = Comment;
    }

    public EnvironmentVariableInput() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public EnvironmentVariableInput(EnvironmentVariableInput source) {
        if (source.Id != null) {
            this.Id = new Long(source.Id);
        }
        if (source.Key != null) {
            this.Key = new String(source.Key);
        }
        if (source.Value != null) {
            this.Value = new String(source.Value);
        }
        if (source.Comment != null) {
            this.Comment = new String(source.Comment);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Key", this.Key);
        this.setParamSimple(map, prefix + "Value", this.Value);
        this.setParamSimple(map, prefix + "Comment", this.Comment);

    }
}

