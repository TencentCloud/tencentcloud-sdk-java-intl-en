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

public class AigcVideoTaskUsage extends AbstractModel {

    /**
    * <p>Number of input tokens.</p><p>This value is valid only when the omni version of GV is used.</p>
    */
    @SerializedName("InputTokens")
    @Expose
    private Long InputTokens;

    /**
    * <p>Number of tokens generated during thinking.</p><p>This value is valid only when the omni version of GV is used.</p>
    */
    @SerializedName("ThoughtTokens")
    @Expose
    private Long ThoughtTokens;

    /**
    * <p>Number of input images.</p><p>This value is valid only when Hailuo (H3/H3-Max) or wand-vega-video (1.0-lite) is used.</p>
    */
    @SerializedName("InputImageCount")
    @Expose
    private Long InputImageCount;

    /**
    * <p>Duration of the input video.</p><p>Unit: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
    */
    @SerializedName("InputSeconds")
    @Expose
    private Long InputSeconds;

    /**
    * <p>Duration of the output video.</p><p>Unit: seconds.</p><p>This value is valid for all model versions.</p>
    */
    @SerializedName("OutputSeconds")
    @Expose
    private Long OutputSeconds;

    /**
    * <p>Total duration of input and output, in seconds.</p><p>Default value: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
    */
    @SerializedName("TotalSeconds")
    @Expose
    private Long TotalSeconds;

    /**
     * Get <p>Number of input tokens.</p><p>This value is valid only when the omni version of GV is used.</p> 
     * @return InputTokens <p>Number of input tokens.</p><p>This value is valid only when the omni version of GV is used.</p>
     */
    public Long getInputTokens() {
        return this.InputTokens;
    }

    /**
     * Set <p>Number of input tokens.</p><p>This value is valid only when the omni version of GV is used.</p>
     * @param InputTokens <p>Number of input tokens.</p><p>This value is valid only when the omni version of GV is used.</p>
     */
    public void setInputTokens(Long InputTokens) {
        this.InputTokens = InputTokens;
    }

    /**
     * Get <p>Number of tokens generated during thinking.</p><p>This value is valid only when the omni version of GV is used.</p> 
     * @return ThoughtTokens <p>Number of tokens generated during thinking.</p><p>This value is valid only when the omni version of GV is used.</p>
     */
    public Long getThoughtTokens() {
        return this.ThoughtTokens;
    }

    /**
     * Set <p>Number of tokens generated during thinking.</p><p>This value is valid only when the omni version of GV is used.</p>
     * @param ThoughtTokens <p>Number of tokens generated during thinking.</p><p>This value is valid only when the omni version of GV is used.</p>
     */
    public void setThoughtTokens(Long ThoughtTokens) {
        this.ThoughtTokens = ThoughtTokens;
    }

    /**
     * Get <p>Number of input images.</p><p>This value is valid only when Hailuo (H3/H3-Max) or wand-vega-video (1.0-lite) is used.</p> 
     * @return InputImageCount <p>Number of input images.</p><p>This value is valid only when Hailuo (H3/H3-Max) or wand-vega-video (1.0-lite) is used.</p>
     */
    public Long getInputImageCount() {
        return this.InputImageCount;
    }

    /**
     * Set <p>Number of input images.</p><p>This value is valid only when Hailuo (H3/H3-Max) or wand-vega-video (1.0-lite) is used.</p>
     * @param InputImageCount <p>Number of input images.</p><p>This value is valid only when Hailuo (H3/H3-Max) or wand-vega-video (1.0-lite) is used.</p>
     */
    public void setInputImageCount(Long InputImageCount) {
        this.InputImageCount = InputImageCount;
    }

    /**
     * Get <p>Duration of the input video.</p><p>Unit: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p> 
     * @return InputSeconds <p>Duration of the input video.</p><p>Unit: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
     */
    public Long getInputSeconds() {
        return this.InputSeconds;
    }

    /**
     * Set <p>Duration of the input video.</p><p>Unit: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
     * @param InputSeconds <p>Duration of the input video.</p><p>Unit: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
     */
    public void setInputSeconds(Long InputSeconds) {
        this.InputSeconds = InputSeconds;
    }

    /**
     * Get <p>Duration of the output video.</p><p>Unit: seconds.</p><p>This value is valid for all model versions.</p> 
     * @return OutputSeconds <p>Duration of the output video.</p><p>Unit: seconds.</p><p>This value is valid for all model versions.</p>
     */
    public Long getOutputSeconds() {
        return this.OutputSeconds;
    }

    /**
     * Set <p>Duration of the output video.</p><p>Unit: seconds.</p><p>This value is valid for all model versions.</p>
     * @param OutputSeconds <p>Duration of the output video.</p><p>Unit: seconds.</p><p>This value is valid for all model versions.</p>
     */
    public void setOutputSeconds(Long OutputSeconds) {
        this.OutputSeconds = OutputSeconds;
    }

    /**
     * Get <p>Total duration of input and output, in seconds.</p><p>Default value: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p> 
     * @return TotalSeconds <p>Total duration of input and output, in seconds.</p><p>Default value: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
     */
    public Long getTotalSeconds() {
        return this.TotalSeconds;
    }

    /**
     * Set <p>Total duration of input and output, in seconds.</p><p>Default value: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
     * @param TotalSeconds <p>Total duration of input and output, in seconds.</p><p>Default value: seconds.</p><p>This value is valid only when Hailuo (H3/H3-Max), wand-vega-video (1.0-lite/1.0-pro/1.5-pro), or Wan (3.0/3.0-prime) is used.</p>
     */
    public void setTotalSeconds(Long TotalSeconds) {
        this.TotalSeconds = TotalSeconds;
    }

    public AigcVideoTaskUsage() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AigcVideoTaskUsage(AigcVideoTaskUsage source) {
        if (source.InputTokens != null) {
            this.InputTokens = new Long(source.InputTokens);
        }
        if (source.ThoughtTokens != null) {
            this.ThoughtTokens = new Long(source.ThoughtTokens);
        }
        if (source.InputImageCount != null) {
            this.InputImageCount = new Long(source.InputImageCount);
        }
        if (source.InputSeconds != null) {
            this.InputSeconds = new Long(source.InputSeconds);
        }
        if (source.OutputSeconds != null) {
            this.OutputSeconds = new Long(source.OutputSeconds);
        }
        if (source.TotalSeconds != null) {
            this.TotalSeconds = new Long(source.TotalSeconds);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "InputTokens", this.InputTokens);
        this.setParamSimple(map, prefix + "ThoughtTokens", this.ThoughtTokens);
        this.setParamSimple(map, prefix + "InputImageCount", this.InputImageCount);
        this.setParamSimple(map, prefix + "InputSeconds", this.InputSeconds);
        this.setParamSimple(map, prefix + "OutputSeconds", this.OutputSeconds);
        this.setParamSimple(map, prefix + "TotalSeconds", this.TotalSeconds);

    }
}

