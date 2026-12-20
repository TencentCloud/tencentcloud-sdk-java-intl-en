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
package com.tencentcloudapi.tokenhub.v20260322.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class ModelCapability extends AbstractModel {

    /**
    * <p>Capability flag.</p><p>Enumeration values:</p><ul><li>DeepThink: Deep thinking</li><li>StructOutput: Structured output</li><li>WebSearch: Online search</li><li>FunctionCall: Function Calling</li><li>InputText: Text input</li><li>InputImage: Image input</li><li>InputVideo: Video input</li><li>InputAudio: Audio input</li><li>Input3DModelFile: 3D model file input</li><li>InputFile: File input</li><li>OutputText: Text output</li><li>OutputImage: Image output</li><li>OutputVideo: Video output</li><li>OutputAudio: Audio output</li><li>Output3DModelFile: 3D model file output</li><li>CompletionsAPI: Completions API</li><li>AnthropicAPI: Anthropic API</li><li>ResponsesAPI: Response API</li></ul>
    */
    @SerializedName("CapabilityName")
    @Expose
    private String CapabilityName;

    /**
    * <p>Capacity value.</p><p>Enumeration values:</p><ul><li>true: support</li></ul>
    */
    @SerializedName("CapabilityValue")
    @Expose
    private String CapabilityValue;

    /**
    * <p>Capacity display name.</p>
    */
    @SerializedName("DisplayName")
    @Expose
    private String DisplayName;

    /**
    * <p>Capability description.</p>
    */
    @SerializedName("Description")
    @Expose
    private String Description;

    /**
     * Get <p>Capability flag.</p><p>Enumeration values:</p><ul><li>DeepThink: Deep thinking</li><li>StructOutput: Structured output</li><li>WebSearch: Online search</li><li>FunctionCall: Function Calling</li><li>InputText: Text input</li><li>InputImage: Image input</li><li>InputVideo: Video input</li><li>InputAudio: Audio input</li><li>Input3DModelFile: 3D model file input</li><li>InputFile: File input</li><li>OutputText: Text output</li><li>OutputImage: Image output</li><li>OutputVideo: Video output</li><li>OutputAudio: Audio output</li><li>Output3DModelFile: 3D model file output</li><li>CompletionsAPI: Completions API</li><li>AnthropicAPI: Anthropic API</li><li>ResponsesAPI: Response API</li></ul> 
     * @return CapabilityName <p>Capability flag.</p><p>Enumeration values:</p><ul><li>DeepThink: Deep thinking</li><li>StructOutput: Structured output</li><li>WebSearch: Online search</li><li>FunctionCall: Function Calling</li><li>InputText: Text input</li><li>InputImage: Image input</li><li>InputVideo: Video input</li><li>InputAudio: Audio input</li><li>Input3DModelFile: 3D model file input</li><li>InputFile: File input</li><li>OutputText: Text output</li><li>OutputImage: Image output</li><li>OutputVideo: Video output</li><li>OutputAudio: Audio output</li><li>Output3DModelFile: 3D model file output</li><li>CompletionsAPI: Completions API</li><li>AnthropicAPI: Anthropic API</li><li>ResponsesAPI: Response API</li></ul>
     */
    public String getCapabilityName() {
        return this.CapabilityName;
    }

    /**
     * Set <p>Capability flag.</p><p>Enumeration values:</p><ul><li>DeepThink: Deep thinking</li><li>StructOutput: Structured output</li><li>WebSearch: Online search</li><li>FunctionCall: Function Calling</li><li>InputText: Text input</li><li>InputImage: Image input</li><li>InputVideo: Video input</li><li>InputAudio: Audio input</li><li>Input3DModelFile: 3D model file input</li><li>InputFile: File input</li><li>OutputText: Text output</li><li>OutputImage: Image output</li><li>OutputVideo: Video output</li><li>OutputAudio: Audio output</li><li>Output3DModelFile: 3D model file output</li><li>CompletionsAPI: Completions API</li><li>AnthropicAPI: Anthropic API</li><li>ResponsesAPI: Response API</li></ul>
     * @param CapabilityName <p>Capability flag.</p><p>Enumeration values:</p><ul><li>DeepThink: Deep thinking</li><li>StructOutput: Structured output</li><li>WebSearch: Online search</li><li>FunctionCall: Function Calling</li><li>InputText: Text input</li><li>InputImage: Image input</li><li>InputVideo: Video input</li><li>InputAudio: Audio input</li><li>Input3DModelFile: 3D model file input</li><li>InputFile: File input</li><li>OutputText: Text output</li><li>OutputImage: Image output</li><li>OutputVideo: Video output</li><li>OutputAudio: Audio output</li><li>Output3DModelFile: 3D model file output</li><li>CompletionsAPI: Completions API</li><li>AnthropicAPI: Anthropic API</li><li>ResponsesAPI: Response API</li></ul>
     */
    public void setCapabilityName(String CapabilityName) {
        this.CapabilityName = CapabilityName;
    }

    /**
     * Get <p>Capacity value.</p><p>Enumeration values:</p><ul><li>true: support</li></ul> 
     * @return CapabilityValue <p>Capacity value.</p><p>Enumeration values:</p><ul><li>true: support</li></ul>
     */
    public String getCapabilityValue() {
        return this.CapabilityValue;
    }

    /**
     * Set <p>Capacity value.</p><p>Enumeration values:</p><ul><li>true: support</li></ul>
     * @param CapabilityValue <p>Capacity value.</p><p>Enumeration values:</p><ul><li>true: support</li></ul>
     */
    public void setCapabilityValue(String CapabilityValue) {
        this.CapabilityValue = CapabilityValue;
    }

    /**
     * Get <p>Capacity display name.</p> 
     * @return DisplayName <p>Capacity display name.</p>
     */
    public String getDisplayName() {
        return this.DisplayName;
    }

    /**
     * Set <p>Capacity display name.</p>
     * @param DisplayName <p>Capacity display name.</p>
     */
    public void setDisplayName(String DisplayName) {
        this.DisplayName = DisplayName;
    }

    /**
     * Get <p>Capability description.</p> 
     * @return Description <p>Capability description.</p>
     */
    public String getDescription() {
        return this.Description;
    }

    /**
     * Set <p>Capability description.</p>
     * @param Description <p>Capability description.</p>
     */
    public void setDescription(String Description) {
        this.Description = Description;
    }

    public ModelCapability() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelCapability(ModelCapability source) {
        if (source.CapabilityName != null) {
            this.CapabilityName = new String(source.CapabilityName);
        }
        if (source.CapabilityValue != null) {
            this.CapabilityValue = new String(source.CapabilityValue);
        }
        if (source.DisplayName != null) {
            this.DisplayName = new String(source.DisplayName);
        }
        if (source.Description != null) {
            this.Description = new String(source.Description);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "CapabilityName", this.CapabilityName);
        this.setParamSimple(map, prefix + "CapabilityValue", this.CapabilityValue);
        this.setParamSimple(map, prefix + "DisplayName", this.DisplayName);
        this.setParamSimple(map, prefix + "Description", this.Description);

    }
}

