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

public class AigcImageTaskSvgUsage extends AbstractModel {

    /**
    * <p>Number of input tokens for this task.</p>
    */
    @SerializedName("InputTokens")
    @Expose
    private Long InputTokens;

    /**
    * <p>Name of the model used for this task.</p>
    */
    @SerializedName("Model")
    @Expose
    private String Model;

    /**
    * <p>Number of output tokens for this task.</p>
    */
    @SerializedName("OutputTokens")
    @Expose
    private Long OutputTokens;

    /**
    * <p>Number of reasoning tokens for this task.</p>
    */
    @SerializedName("ReasoningTokens")
    @Expose
    private Long ReasoningTokens;

    /**
    * <p>Total number of tokens for this task.</p>
    */
    @SerializedName("TotalTokens")
    @Expose
    private Long TotalTokens;

    /**
     * Get <p>Number of input tokens for this task.</p> 
     * @return InputTokens <p>Number of input tokens for this task.</p>
     */
    public Long getInputTokens() {
        return this.InputTokens;
    }

    /**
     * Set <p>Number of input tokens for this task.</p>
     * @param InputTokens <p>Number of input tokens for this task.</p>
     */
    public void setInputTokens(Long InputTokens) {
        this.InputTokens = InputTokens;
    }

    /**
     * Get <p>Name of the model used for this task.</p> 
     * @return Model <p>Name of the model used for this task.</p>
     */
    public String getModel() {
        return this.Model;
    }

    /**
     * Set <p>Name of the model used for this task.</p>
     * @param Model <p>Name of the model used for this task.</p>
     */
    public void setModel(String Model) {
        this.Model = Model;
    }

    /**
     * Get <p>Number of output tokens for this task.</p> 
     * @return OutputTokens <p>Number of output tokens for this task.</p>
     */
    public Long getOutputTokens() {
        return this.OutputTokens;
    }

    /**
     * Set <p>Number of output tokens for this task.</p>
     * @param OutputTokens <p>Number of output tokens for this task.</p>
     */
    public void setOutputTokens(Long OutputTokens) {
        this.OutputTokens = OutputTokens;
    }

    /**
     * Get <p>Number of reasoning tokens for this task.</p> 
     * @return ReasoningTokens <p>Number of reasoning tokens for this task.</p>
     */
    public Long getReasoningTokens() {
        return this.ReasoningTokens;
    }

    /**
     * Set <p>Number of reasoning tokens for this task.</p>
     * @param ReasoningTokens <p>Number of reasoning tokens for this task.</p>
     */
    public void setReasoningTokens(Long ReasoningTokens) {
        this.ReasoningTokens = ReasoningTokens;
    }

    /**
     * Get <p>Total number of tokens for this task.</p> 
     * @return TotalTokens <p>Total number of tokens for this task.</p>
     */
    public Long getTotalTokens() {
        return this.TotalTokens;
    }

    /**
     * Set <p>Total number of tokens for this task.</p>
     * @param TotalTokens <p>Total number of tokens for this task.</p>
     */
    public void setTotalTokens(Long TotalTokens) {
        this.TotalTokens = TotalTokens;
    }

    public AigcImageTaskSvgUsage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcImageTaskSvgUsage(AigcImageTaskSvgUsage source) {
        if (source.InputTokens != null) {
            this.InputTokens = new Long(source.InputTokens);
        }
        if (source.Model != null) {
            this.Model = new String(source.Model);
        }
        if (source.OutputTokens != null) {
            this.OutputTokens = new Long(source.OutputTokens);
        }
        if (source.ReasoningTokens != null) {
            this.ReasoningTokens = new Long(source.ReasoningTokens);
        }
        if (source.TotalTokens != null) {
            this.TotalTokens = new Long(source.TotalTokens);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InputTokens", this.InputTokens);
        this.setParamSimple(map, prefix + "Model", this.Model);
        this.setParamSimple(map, prefix + "OutputTokens", this.OutputTokens);
        this.setParamSimple(map, prefix + "ReasoningTokens", this.ReasoningTokens);
        this.setParamSimple(map, prefix + "TotalTokens", this.TotalTokens);

    }
}

