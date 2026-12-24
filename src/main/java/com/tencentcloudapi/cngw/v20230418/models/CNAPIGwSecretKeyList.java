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

public class CNAPIGwSecretKeyList extends AbstractModel {

    /**
    * <p>List of secret keys.</p>
    */
    @SerializedName("SecretKeys")
    @Expose
    private CNAPIGwSecretKey [] SecretKeys;

    /**
    * <p>Total.</p>
    */
    @SerializedName("TotalCount")
    @Expose
    private Long TotalCount;

    /**
    * <p>Number of currently visible and enabled consumer private API keys that expire within 7 days. This count is based on basic filters and is not affected by pagination or the ExpirationStatus filter. It is 0 when not applicable.</p>
    */
    @SerializedName("ExpiringSoonCount")
    @Expose
    private Long ExpiringSoonCount;

    /**
     * Get <p>List of secret keys.</p> 
     * @return SecretKeys <p>List of secret keys.</p>
     */
    public CNAPIGwSecretKey [] getSecretKeys() {
        return this.SecretKeys;
    }

    /**
     * Set <p>List of secret keys.</p>
     * @param SecretKeys <p>List of secret keys.</p>
     */
    public void setSecretKeys(CNAPIGwSecretKey [] SecretKeys) {
        this.SecretKeys = SecretKeys;
    }

    /**
     * Get <p>Total.</p> 
     * @return TotalCount <p>Total.</p>
     */
    public Long getTotalCount() {
        return this.TotalCount;
    }

    /**
     * Set <p>Total.</p>
     * @param TotalCount <p>Total.</p>
     */
    public void setTotalCount(Long TotalCount) {
        this.TotalCount = TotalCount;
    }

    /**
     * Get <p>Number of currently visible and enabled consumer private API keys that expire within 7 days. This count is based on basic filters and is not affected by pagination or the ExpirationStatus filter. It is 0 when not applicable.</p> 
     * @return ExpiringSoonCount <p>Number of currently visible and enabled consumer private API keys that expire within 7 days. This count is based on basic filters and is not affected by pagination or the ExpirationStatus filter. It is 0 when not applicable.</p>
     */
    public Long getExpiringSoonCount() {
        return this.ExpiringSoonCount;
    }

    /**
     * Set <p>Number of currently visible and enabled consumer private API keys that expire within 7 days. This count is based on basic filters and is not affected by pagination or the ExpirationStatus filter. It is 0 when not applicable.</p>
     * @param ExpiringSoonCount <p>Number of currently visible and enabled consumer private API keys that expire within 7 days. This count is based on basic filters and is not affected by pagination or the ExpirationStatus filter. It is 0 when not applicable.</p>
     */
    public void setExpiringSoonCount(Long ExpiringSoonCount) {
        this.ExpiringSoonCount = ExpiringSoonCount;
    }

    public CNAPIGwSecretKeyList() {
    }

    /**
     * NOTE: Any ambiguous key set via .set("AnyKey", "value") will be a shallow copy,
     *       and any explicit key, i.e Foo, set via .setFoo("value") will be a deep copy.
     */
    public CNAPIGwSecretKeyList(CNAPIGwSecretKeyList source) {
        if (source.SecretKeys != null) {
            this.SecretKeys = new CNAPIGwSecretKey[source.SecretKeys.length];
            for (int i = 0; i < source.SecretKeys.length; i++) {
                this.SecretKeys[i] = new CNAPIGwSecretKey(source.SecretKeys[i]);
            }
        }
        if (source.TotalCount != null) {
            this.TotalCount = new Long(source.TotalCount);
        }
        if (source.ExpiringSoonCount != null) {
            this.ExpiringSoonCount = new Long(source.ExpiringSoonCount);
        }
    }


    /**
     * Internal implementation, normal users should not use it.
     */
    public void toMap(HashMap<String, String> map, String prefix) {
        this.setParamArrayObj(map, prefix + "SecretKeys.", this.SecretKeys);
        this.setParamSimple(map, prefix + "TotalCount", this.TotalCount);
        this.setParamSimple(map, prefix + "ExpiringSoonCount", this.ExpiringSoonCount);

    }
}

