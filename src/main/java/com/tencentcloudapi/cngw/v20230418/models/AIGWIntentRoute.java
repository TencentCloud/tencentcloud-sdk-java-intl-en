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

public class AIGWIntentRoute extends AbstractModel {

    /**
    * <p>ID of the intent recognition model.</p>
    */
    @SerializedName("IntentModelServiceId")
    @Expose
    private String IntentModelServiceId;

    /**
    * <p>Confidence.</p>
    */
    @SerializedName("ConfidenceThreshold")
    @Expose
    private Float ConfidenceThreshold;

    /**
    * <p>Default service ID.</p>
    */
    @SerializedName("DefaultModelServiceId")
    @Expose
    private String DefaultModelServiceId;

    /**
    * <p>Rule.</p>
    */
    @SerializedName("Rules")
    @Expose
    private AIGWIntentRouteRule [] Rules;

    /**
    * <p>Standard model name corresponding to the default routing target DefaultModelServiceId. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
    */
    @SerializedName("DefaultStandardModelName")
    @Expose
    private String DefaultStandardModelName;

    /**
    * <p>Standard model name corresponding to IntentModelServiceId that performs intent recognition. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
    */
    @SerializedName("IntentStandardModelName")
    @Expose
    private String IntentStandardModelName;

    /**
     * Get <p>ID of the intent recognition model.</p> 
     * @return IntentModelServiceId <p>ID of the intent recognition model.</p>
     */
    public String getIntentModelServiceId() {
        return this.IntentModelServiceId;
    }

    /**
     * Set <p>ID of the intent recognition model.</p>
     * @param IntentModelServiceId <p>ID of the intent recognition model.</p>
     */
    public void setIntentModelServiceId(String IntentModelServiceId) {
        this.IntentModelServiceId = IntentModelServiceId;
    }

    /**
     * Get <p>Confidence.</p> 
     * @return ConfidenceThreshold <p>Confidence.</p>
     */
    public Float getConfidenceThreshold() {
        return this.ConfidenceThreshold;
    }

    /**
     * Set <p>Confidence.</p>
     * @param ConfidenceThreshold <p>Confidence.</p>
     */
    public void setConfidenceThreshold(Float ConfidenceThreshold) {
        this.ConfidenceThreshold = ConfidenceThreshold;
    }

    /**
     * Get <p>Default service ID.</p> 
     * @return DefaultModelServiceId <p>Default service ID.</p>
     */
    public String getDefaultModelServiceId() {
        return this.DefaultModelServiceId;
    }

    /**
     * Set <p>Default service ID.</p>
     * @param DefaultModelServiceId <p>Default service ID.</p>
     */
    public void setDefaultModelServiceId(String DefaultModelServiceId) {
        this.DefaultModelServiceId = DefaultModelServiceId;
    }

    /**
     * Get <p>Rule.</p> 
     * @return Rules <p>Rule.</p>
     */
    public AIGWIntentRouteRule [] getRules() {
        return this.Rules;
    }

    /**
     * Set <p>Rule.</p>
     * @param Rules <p>Rule.</p>
     */
    public void setRules(AIGWIntentRouteRule [] Rules) {
        this.Rules = Rules;
    }

    /**
     * Get <p>Standard model name corresponding to the default routing target DefaultModelServiceId. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p> 
     * @return DefaultStandardModelName <p>Standard model name corresponding to the default routing target DefaultModelServiceId. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public String getDefaultStandardModelName() {
        return this.DefaultStandardModelName;
    }

    /**
     * Set <p>Standard model name corresponding to the default routing target DefaultModelServiceId. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     * @param DefaultStandardModelName <p>Standard model name corresponding to the default routing target DefaultModelServiceId. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public void setDefaultStandardModelName(String DefaultStandardModelName) {
        this.DefaultStandardModelName = DefaultStandardModelName;
    }

    /**
     * Get <p>Standard model name corresponding to IntentModelServiceId that performs intent recognition. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p> 
     * @return IntentStandardModelName <p>Standard model name corresponding to IntentModelServiceId that performs intent recognition. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public String getIntentStandardModelName() {
        return this.IntentStandardModelName;
    }

    /**
     * Set <p>Standard model name corresponding to IntentModelServiceId that performs intent recognition. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     * @param IntentStandardModelName <p>Standard model name corresponding to IntentModelServiceId that performs intent recognition. An empty value indicates that it is not configured. It can be configured only for TIONE model services. A non-empty value can contain up to 256 bytes and supports Chinese characters, English letters, digits, underscores, and hyphens. It must start with a Chinese character, English letter, or digit. Different model APIs within the same gateway cannot use the same standard model name. If the same model service is configured in multiple places within the same model API, the standard model name must be consistent.</p>
     */
    public void setIntentStandardModelName(String IntentStandardModelName) {
        this.IntentStandardModelName = IntentStandardModelName;
    }

    public AIGWIntentRoute() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public AIGWIntentRoute(AIGWIntentRoute source) {
        if (source.IntentModelServiceId != null) {
            this.IntentModelServiceId = new String(source.IntentModelServiceId);
        }
        if (source.ConfidenceThreshold != null) {
            this.ConfidenceThreshold = new Float(source.ConfidenceThreshold);
        }
        if (source.DefaultModelServiceId != null) {
            this.DefaultModelServiceId = new String(source.DefaultModelServiceId);
        }
        if (source.Rules != null) {
            this.Rules = new AIGWIntentRouteRule[source.Rules.length];
            for (int i = 0; i < source.Rules.length; i++) {
                this.Rules[i] = new AIGWIntentRouteRule(source.Rules[i]);
            }
        }
        if (source.DefaultStandardModelName != null) {
            this.DefaultStandardModelName = new String(source.DefaultStandardModelName);
        }
        if (source.IntentStandardModelName != null) {
            this.IntentStandardModelName = new String(source.IntentStandardModelName);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "IntentModelServiceId", this.IntentModelServiceId);
        this.setParamSimple(map, prefix + "ConfidenceThreshold", this.ConfidenceThreshold);
        this.setParamSimple(map, prefix + "DefaultModelServiceId", this.DefaultModelServiceId);
        this.setParamArrayObj(map, prefix + "Rules.", this.Rules);
        this.setParamSimple(map, prefix + "DefaultStandardModelName", this.DefaultStandardModelName);
        this.setParamSimple(map, prefix + "IntentStandardModelName", this.IntentStandardModelName);

    }
}

