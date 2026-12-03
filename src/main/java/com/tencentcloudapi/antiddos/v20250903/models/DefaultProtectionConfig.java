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
package com.tencentcloudapi.antiddos.v20250903.models;

import com.tencentcloudapi.common.AbstractModel;
import com.tencentcloudapi.common.SSEResponseModel;
import com.google.gson.annotations.SerializedName;
import com.google.gson.annotations.Expose;
import java.util.HashMap;

public class DefaultProtectionConfig extends AbstractModel {

    /**
    * <p>DDoS protection sensitivity level configuration, which determines the sensitivity of the cleansing policy.</p><p>Valid values:</p><ul><li>high: High sensitivity. The cleansing policy is relatively strict. It is recommended when attack traffic passes through in normal mode.</li><li>medium: Medium sensitivity (default). The cleansing policy is suitable for most services and can effectively protect against common attacks.</li><li>low: Low sensitivity. The cleansing policy is relatively loose and only protects against attack packets with clear attack characteristics.</li></ul><p>For details, see <a href="https://www.tencentcloud.com/document/product/297/139103?from_cn_redirect=1">Protection Policies for Each Protection Sensitivity Level</a>.</p>
    */
    @SerializedName("SensitivityLevel")
    @Expose
    private String SensitivityLevel;

    /**
     * Get <p>DDoS protection sensitivity level configuration, which determines the sensitivity of the cleansing policy.</p><p>Valid values:</p><ul><li>high: High sensitivity. The cleansing policy is relatively strict. It is recommended when attack traffic passes through in normal mode.</li><li>medium: Medium sensitivity (default). The cleansing policy is suitable for most services and can effectively protect against common attacks.</li><li>low: Low sensitivity. The cleansing policy is relatively loose and only protects against attack packets with clear attack characteristics.</li></ul><p>For details, see <a href="https://www.tencentcloud.com/document/product/297/139103?from_cn_redirect=1">Protection Policies for Each Protection Sensitivity Level</a>.</p> 
     * @return SensitivityLevel <p>DDoS protection sensitivity level configuration, which determines the sensitivity of the cleansing policy.</p><p>Valid values:</p><ul><li>high: High sensitivity. The cleansing policy is relatively strict. It is recommended when attack traffic passes through in normal mode.</li><li>medium: Medium sensitivity (default). The cleansing policy is suitable for most services and can effectively protect against common attacks.</li><li>low: Low sensitivity. The cleansing policy is relatively loose and only protects against attack packets with clear attack characteristics.</li></ul><p>For details, see <a href="https://www.tencentcloud.com/document/product/297/139103?from_cn_redirect=1">Protection Policies for Each Protection Sensitivity Level</a>.</p>
     */
    public String getSensitivityLevel() {
        return this.SensitivityLevel;
    }

    /**
     * Set <p>DDoS protection sensitivity level configuration, which determines the sensitivity of the cleansing policy.</p><p>Valid values:</p><ul><li>high: High sensitivity. The cleansing policy is relatively strict. It is recommended when attack traffic passes through in normal mode.</li><li>medium: Medium sensitivity (default). The cleansing policy is suitable for most services and can effectively protect against common attacks.</li><li>low: Low sensitivity. The cleansing policy is relatively loose and only protects against attack packets with clear attack characteristics.</li></ul><p>For details, see <a href="https://www.tencentcloud.com/document/product/297/139103?from_cn_redirect=1">Protection Policies for Each Protection Sensitivity Level</a>.</p>
     * @param SensitivityLevel <p>DDoS protection sensitivity level configuration, which determines the sensitivity of the cleansing policy.</p><p>Valid values:</p><ul><li>high: High sensitivity. The cleansing policy is relatively strict. It is recommended when attack traffic passes through in normal mode.</li><li>medium: Medium sensitivity (default). The cleansing policy is suitable for most services and can effectively protect against common attacks.</li><li>low: Low sensitivity. The cleansing policy is relatively loose and only protects against attack packets with clear attack characteristics.</li></ul><p>For details, see <a href="https://www.tencentcloud.com/document/product/297/139103?from_cn_redirect=1">Protection Policies for Each Protection Sensitivity Level</a>.</p>
     */
    public void setSensitivityLevel(String SensitivityLevel) {
        this.SensitivityLevel = SensitivityLevel;
    }

    public DefaultProtectionConfig() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public DefaultProtectionConfig(DefaultProtectionConfig source) {
        if (source.SensitivityLevel != null) {
            this.SensitivityLevel = new String(source.SensitivityLevel);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamSimple(map, prefix + "SensitivityLevel", this.SensitivityLevel);

    }
}

