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

public class ModelSpec extends AbstractModel {

    /**
    * Tokens processed Per Minute.
    */
    @SerializedName("TPM")
    @Expose
    private String TPM;

    /**
    * Queries Per Minute.
    */
    @SerializedName("QPM")
    @Expose
    private String QPM;

    /**
    * Maximum input Token length.
    */
    @SerializedName("MaxInputToken")
    @Expose
    private String MaxInputToken;

    /**
    * Maximum output Token length.
    */
    @SerializedName("MaxOutputToken")
    @Expose
    private String MaxOutputToken;

    /**
    * Context window length.
    */
    @SerializedName("ContextLength")
    @Expose
    private String ContextLength;

    /**
    * Number of concurrencies.
    */
    @SerializedName("Concurrency")
    @Expose
    private String Concurrency;

    /**
    * Input requirement description.
    */
    @SerializedName("InputDescription")
    @Expose
    private String InputDescription;

    /**
     * Get Tokens processed Per Minute. 
     * @return TPM Tokens processed Per Minute.
     */
    public String getTPM() {
        return this.TPM;
    }

    /**
     * Set Tokens processed Per Minute.
     * @param TPM Tokens processed Per Minute.
     */
    public void setTPM(String TPM) {
        this.TPM = TPM;
    }

    /**
     * Get Queries Per Minute. 
     * @return QPM Queries Per Minute.
     */
    public String getQPM() {
        return this.QPM;
    }

    /**
     * Set Queries Per Minute.
     * @param QPM Queries Per Minute.
     */
    public void setQPM(String QPM) {
        this.QPM = QPM;
    }

    /**
     * Get Maximum input Token length. 
     * @return MaxInputToken Maximum input Token length.
     */
    public String getMaxInputToken() {
        return this.MaxInputToken;
    }

    /**
     * Set Maximum input Token length.
     * @param MaxInputToken Maximum input Token length.
     */
    public void setMaxInputToken(String MaxInputToken) {
        this.MaxInputToken = MaxInputToken;
    }

    /**
     * Get Maximum output Token length. 
     * @return MaxOutputToken Maximum output Token length.
     */
    public String getMaxOutputToken() {
        return this.MaxOutputToken;
    }

    /**
     * Set Maximum output Token length.
     * @param MaxOutputToken Maximum output Token length.
     */
    public void setMaxOutputToken(String MaxOutputToken) {
        this.MaxOutputToken = MaxOutputToken;
    }

    /**
     * Get Context window length. 
     * @return ContextLength Context window length.
     */
    public String getContextLength() {
        return this.ContextLength;
    }

    /**
     * Set Context window length.
     * @param ContextLength Context window length.
     */
    public void setContextLength(String ContextLength) {
        this.ContextLength = ContextLength;
    }

    /**
     * Get Number of concurrencies. 
     * @return Concurrency Number of concurrencies.
     */
    public String getConcurrency() {
        return this.Concurrency;
    }

    /**
     * Set Number of concurrencies.
     * @param Concurrency Number of concurrencies.
     */
    public void setConcurrency(String Concurrency) {
        this.Concurrency = Concurrency;
    }

    /**
     * Get Input requirement description. 
     * @return InputDescription Input requirement description.
     */
    public String getInputDescription() {
        return this.InputDescription;
    }

    /**
     * Set Input requirement description.
     * @param InputDescription Input requirement description.
     */
    public void setInputDescription(String InputDescription) {
        this.InputDescription = InputDescription;
    }

    public ModelSpec() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public ModelSpec(ModelSpec source) {
        if (source.TPM != null) {
            this.TPM = new String(source.TPM);
        }
        if (source.QPM != null) {
            this.QPM = new String(source.QPM);
        }
        if (source.MaxInputToken != null) {
            this.MaxInputToken = new String(source.MaxInputToken);
        }
        if (source.MaxOutputToken != null) {
            this.MaxOutputToken = new String(source.MaxOutputToken);
        }
        if (source.ContextLength != null) {
            this.ContextLength = new String(source.ContextLength);
        }
        if (source.Concurrency != null) {
            this.Concurrency = new String(source.Concurrency);
        }
        if (source.InputDescription != null) {
            this.InputDescription = new String(source.InputDescription);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "TPM", this.TPM);
        this.setParamSimple(map, prefix + "QPM", this.QPM);
        this.setParamSimple(map, prefix + "MaxInputToken", this.MaxInputToken);
        this.setParamSimple(map, prefix + "MaxOutputToken", this.MaxOutputToken);
        this.setParamSimple(map, prefix + "ContextLength", this.ContextLength);
        this.setParamSimple(map, prefix + "Concurrency", this.Concurrency);
        this.setParamSimple(map, prefix + "InputDescription", this.InputDescription);

    }
}

