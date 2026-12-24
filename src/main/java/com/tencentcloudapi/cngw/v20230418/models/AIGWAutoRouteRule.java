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
package com.tencentcloudapi.cngw.v20230418.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class AIGWAutoRouteRule extends AbstractModel {

    /**
    * <p>Target model service ID. It must belong to ListModelServiceId of this model API.</p>
    */
    @SerializedName("ModelServiceId")
    @Expose
    private String ModelServiceId;

    /**
    * <p>Built-in intent code. Use either this parameter or IntentId.</p><p>Enumeration values:</p><ul><li>Coder: Code writing</li><li>Math: Mathematical calculation</li><li>Translation: Translation</li><li>Flash: Quick Q&A</li><li>Complex: Complex reasoning</li></ul>
    */
    @SerializedName("IntentCode")
    @Expose
    private String IntentCode;

    /**
    * <p>Custom intent ID. Use either this parameter or IntentCode.</p>
    */
    @SerializedName("IntentId")
    @Expose
    private String IntentId;

    /**
    * <p>Display name of the intent. Returned only in query responses and ignored during saving.</p>
    */
    @SerializedName("IntentName")
    @Expose
    private String IntentName;

    /**
    * <p>Name of the target model service. Returned only in query responses and ignored during saving.</p>
    */
    @SerializedName("ModelServiceName")
    @Expose
    private String ModelServiceName;

    /**
    * <p>Current specified model name of the target service. Returned only in query responses and ignored during saving.</p>
    */
    @SerializedName("ModelName")
    @Expose
    private String ModelName;

    /**
    * <p>Rule source. If not specified, Manual is saved. Valid values: Recommend (intelligent recommendation) and Manual (manually added).</p>
    */
    @SerializedName("Source")
    @Expose
    private String Source;

    /**
     * Get <p>Target model service ID. It must belong to ListModelServiceId of this model API.</p> 
     * @return ModelServiceId <p>Target model service ID. It must belong to ListModelServiceId of this model API.</p>
     */
    public String getModelServiceId() {
        return this.ModelServiceId;
    }

    /**
     * Set <p>Target model service ID. It must belong to ListModelServiceId of this model API.</p>
     * @param ModelServiceId <p>Target model service ID. It must belong to ListModelServiceId of this model API.</p>
     */
    public void setModelServiceId(String ModelServiceId) {
        this.ModelServiceId = ModelServiceId;
    }

    /**
     * Get <p>Built-in intent code. Use either this parameter or IntentId.</p><p>Enumeration values:</p><ul><li>Coder: Code writing</li><li>Math: Mathematical calculation</li><li>Translation: Translation</li><li>Flash: Quick Q&A</li><li>Complex: Complex reasoning</li></ul> 
     * @return IntentCode <p>Built-in intent code. Use either this parameter or IntentId.</p><p>Enumeration values:</p><ul><li>Coder: Code writing</li><li>Math: Mathematical calculation</li><li>Translation: Translation</li><li>Flash: Quick Q&A</li><li>Complex: Complex reasoning</li></ul>
     */
    public String getIntentCode() {
        return this.IntentCode;
    }

    /**
     * Set <p>Built-in intent code. Use either this parameter or IntentId.</p><p>Enumeration values:</p><ul><li>Coder: Code writing</li><li>Math: Mathematical calculation</li><li>Translation: Translation</li><li>Flash: Quick Q&A</li><li>Complex: Complex reasoning</li></ul>
     * @param IntentCode <p>Built-in intent code. Use either this parameter or IntentId.</p><p>Enumeration values:</p><ul><li>Coder: Code writing</li><li>Math: Mathematical calculation</li><li>Translation: Translation</li><li>Flash: Quick Q&A</li><li>Complex: Complex reasoning</li></ul>
     */
    public void setIntentCode(String IntentCode) {
        this.IntentCode = IntentCode;
    }

    /**
     * Get <p>Custom intent ID. Use either this parameter or IntentCode.</p> 
     * @return IntentId <p>Custom intent ID. Use either this parameter or IntentCode.</p>
     */
    public String getIntentId() {
        return this.IntentId;
    }

    /**
     * Set <p>Custom intent ID. Use either this parameter or IntentCode.</p>
     * @param IntentId <p>Custom intent ID. Use either this parameter or IntentCode.</p>
     */
    public void setIntentId(String IntentId) {
        this.IntentId = IntentId;
    }

    /**
     * Get <p>Display name of the intent. Returned only in query responses and ignored during saving.</p> 
     * @return IntentName <p>Display name of the intent. Returned only in query responses and ignored during saving.</p>
     */
    public String getIntentName() {
        return this.IntentName;
    }

    /**
     * Set <p>Display name of the intent. Returned only in query responses and ignored during saving.</p>
     * @param IntentName <p>Display name of the intent. Returned only in query responses and ignored during saving.</p>
     */
    public void setIntentName(String IntentName) {
        this.IntentName = IntentName;
    }

    /**
     * Get <p>Name of the target model service. Returned only in query responses and ignored during saving.</p> 
     * @return ModelServiceName <p>Name of the target model service. Returned only in query responses and ignored during saving.</p>
     */
    public String getModelServiceName() {
        return this.ModelServiceName;
    }

    /**
     * Set <p>Name of the target model service. Returned only in query responses and ignored during saving.</p>
     * @param ModelServiceName <p>Name of the target model service. Returned only in query responses and ignored during saving.</p>
     */
    public void setModelServiceName(String ModelServiceName) {
        this.ModelServiceName = ModelServiceName;
    }

    /**
     * Get <p>Current specified model name of the target service. Returned only in query responses and ignored during saving.</p> 
     * @return ModelName <p>Current specified model name of the target service. Returned only in query responses and ignored during saving.</p>
     */
    public String getModelName() {
        return this.ModelName;
    }

    /**
     * Set <p>Current specified model name of the target service. Returned only in query responses and ignored during saving.</p>
     * @param ModelName <p>Current specified model name of the target service. Returned only in query responses and ignored during saving.</p>
     */
    public void setModelName(String ModelName) {
        this.ModelName = ModelName;
    }

    /**
     * Get <p>Rule source. If not specified, Manual is saved. Valid values: Recommend (intelligent recommendation) and Manual (manually added).</p> 
     * @return Source <p>Rule source. If not specified, Manual is saved. Valid values: Recommend (intelligent recommendation) and Manual (manually added).</p>
     */
    public String getSource() {
        return this.Source;
    }

    /**
     * Set <p>Rule source. If not specified, Manual is saved. Valid values: Recommend (intelligent recommendation) and Manual (manually added).</p>
     * @param Source <p>Rule source. If not specified, Manual is saved. Valid values: Recommend (intelligent recommendation) and Manual (manually added).</p>
     */
    public void setSource(String Source) {
        this.Source = Source;
    }

    public AIGWAutoRouteRule() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWAutoRouteRule(AIGWAutoRouteRule source) {
        if (source.ModelServiceId != null) {
            this.ModelServiceId = new String(source.ModelServiceId);
        }
        if (source.IntentCode != null) {
            this.IntentCode = new String(source.IntentCode);
        }
        if (source.IntentId != null) {
            this.IntentId = new String(source.IntentId);
        }
        if (source.IntentName != null) {
            this.IntentName = new String(source.IntentName);
        }
        if (source.ModelServiceName != null) {
            this.ModelServiceName = new String(source.ModelServiceName);
        }
        if (source.ModelName != null) {
            this.ModelName = new String(source.ModelName);
        }
        if (source.Source != null) {
            this.Source = new String(source.Source);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "ModelServiceId", this.ModelServiceId);
        this.setParamSimple(map, prefix + "IntentCode", this.IntentCode);
        this.setParamSimple(map, prefix + "IntentId", this.IntentId);
        this.setParamSimple(map, prefix + "IntentName", this.IntentName);
        this.setParamSimple(map, prefix + "ModelServiceName", this.ModelServiceName);
        this.setParamSimple(map, prefix + "ModelName", this.ModelName);
        this.setParamSimple(map, prefix + "Source", this.Source);

    }
}

