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
package com.tencentcloudapi.cls.v20201016.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ToolCall extends AbstractModel {

    /**
    * <p>Tool call id</p>
    */
    @SerializedName("Id")
    @Expose
    private String Id;

    /**
    * <p>Tool call type. Currently, only function is supported.</p>
    */
    @SerializedName("Type")
    @Expose
    private String Type;

    /**
    * <p>Specific function call</p>
    */
    @SerializedName("Function")
    @Expose
    private ToolCallFunction Function;

    /**
    * <p>Index value</p>
    */
    @SerializedName("Index")
    @Expose
    private Long Index;

    /**
    * <p>Thinking signature returned by the model. After executing the tool, it needs to be passed back unchanged in subsequent requests.</p>
    */
    @SerializedName("ThoughtSignature")
    @Expose
    private String ThoughtSignature;

    /**
     * Get <p>Tool call id</p> 
     * @return Id <p>Tool call id</p>
     */
    public String getId() {
        return this.Id;
    }

    /**
     * Set <p>Tool call id</p>
     * @param Id <p>Tool call id</p>
     */
    public void setId(String Id) {
        this.Id = Id;
    }

    /**
     * Get <p>Tool call type. Currently, only function is supported.</p> 
     * @return Type <p>Tool call type. Currently, only function is supported.</p>
     */
    public String getType() {
        return this.Type;
    }

    /**
     * Set <p>Tool call type. Currently, only function is supported.</p>
     * @param Type <p>Tool call type. Currently, only function is supported.</p>
     */
    public void setType(String Type) {
        this.Type = Type;
    }

    /**
     * Get <p>Specific function call</p> 
     * @return Function <p>Specific function call</p>
     */
    public ToolCallFunction getFunction() {
        return this.Function;
    }

    /**
     * Set <p>Specific function call</p>
     * @param Function <p>Specific function call</p>
     */
    public void setFunction(ToolCallFunction Function) {
        this.Function = Function;
    }

    /**
     * Get <p>Index value</p> 
     * @return Index <p>Index value</p>
     */
    public Long getIndex() {
        return this.Index;
    }

    /**
     * Set <p>Index value</p>
     * @param Index <p>Index value</p>
     */
    public void setIndex(Long Index) {
        this.Index = Index;
    }

    /**
     * Get <p>Thinking signature returned by the model. After executing the tool, it needs to be passed back unchanged in subsequent requests.</p> 
     * @return ThoughtSignature <p>Thinking signature returned by the model. After executing the tool, it needs to be passed back unchanged in subsequent requests.</p>
     */
    public String getThoughtSignature() {
        return this.ThoughtSignature;
    }

    /**
     * Set <p>Thinking signature returned by the model. After executing the tool, it needs to be passed back unchanged in subsequent requests.</p>
     * @param ThoughtSignature <p>Thinking signature returned by the model. After executing the tool, it needs to be passed back unchanged in subsequent requests.</p>
     */
    public void setThoughtSignature(String ThoughtSignature) {
        this.ThoughtSignature = ThoughtSignature;
    }

    public ToolCall() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ToolCall(ToolCall source) {
        if (source.Id != null) {
            this.Id = new String(source.Id);
        }
        if (source.Type != null) {
            this.Type = new String(source.Type);
        }
        if (source.Function != null) {
            this.Function = new ToolCallFunction(source.Function);
        }
        if (source.Index != null) {
            this.Index = new Long(source.Index);
        }
        if (source.ThoughtSignature != null) {
            this.ThoughtSignature = new String(source.ThoughtSignature);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "Id", this.Id);
        this.setParamSimple(map, prefix + "Type", this.Type);
        this.setParamObj(map, prefix + "Function.", this.Function);
        this.setParamSimple(map, prefix + "Index", this.Index);
        this.setParamSimple(map, prefix + "ThoughtSignature", this.ThoughtSignature);

    }
}

