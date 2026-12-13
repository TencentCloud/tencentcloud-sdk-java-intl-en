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

public class AigcImageTaskUsage extends AbstractModel {

    /**
    * <p>Number of tokens in the input text.</p>
    */
    @SerializedName("InputTextTokens")
    @Expose
    private Long InputTextTokens;

    /**
    * <p>Number of tokens in the input image.</p>
    */
    @SerializedName("InputImageTokens")
    @Expose
    private Long InputImageTokens;

    /**
    * <p>Number of tokens in the output image.</p>
    */
    @SerializedName("OutputImageTokens")
    @Expose
    private Long OutputImageTokens;

    /**
     * Get <p>Number of tokens in the input text.</p> 
     * @return InputTextTokens <p>Number of tokens in the input text.</p>
     */
    public Long getInputTextTokens() {
        return this.InputTextTokens;
    }

    /**
     * Set <p>Number of tokens in the input text.</p>
     * @param InputTextTokens <p>Number of tokens in the input text.</p>
     */
    public void setInputTextTokens(Long InputTextTokens) {
        this.InputTextTokens = InputTextTokens;
    }

    /**
     * Get <p>Number of tokens in the input image.</p> 
     * @return InputImageTokens <p>Number of tokens in the input image.</p>
     */
    public Long getInputImageTokens() {
        return this.InputImageTokens;
    }

    /**
     * Set <p>Number of tokens in the input image.</p>
     * @param InputImageTokens <p>Number of tokens in the input image.</p>
     */
    public void setInputImageTokens(Long InputImageTokens) {
        this.InputImageTokens = InputImageTokens;
    }

    /**
     * Get <p>Number of tokens in the output image.</p> 
     * @return OutputImageTokens <p>Number of tokens in the output image.</p>
     */
    public Long getOutputImageTokens() {
        return this.OutputImageTokens;
    }

    /**
     * Set <p>Number of tokens in the output image.</p>
     * @param OutputImageTokens <p>Number of tokens in the output image.</p>
     */
    public void setOutputImageTokens(Long OutputImageTokens) {
        this.OutputImageTokens = OutputImageTokens;
    }

    public AigcImageTaskUsage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcImageTaskUsage(AigcImageTaskUsage source) {
        if (source.InputTextTokens != null) {
            this.InputTextTokens = new Long(source.InputTextTokens);
        }
        if (source.InputImageTokens != null) {
            this.InputImageTokens = new Long(source.InputImageTokens);
        }
        if (source.OutputImageTokens != null) {
            this.OutputImageTokens = new Long(source.OutputImageTokens);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InputTextTokens", this.InputTextTokens);
        this.setParamSimple(map, prefix + "InputImageTokens", this.InputImageTokens);
        this.setParamSimple(map, prefix + "OutputImageTokens", this.OutputImageTokens);

    }
}

